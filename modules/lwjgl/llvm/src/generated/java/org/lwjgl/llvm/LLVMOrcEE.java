/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.llvm;

import org.lwjgl.*;
import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.Checks.*;
import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

public class LLVMOrcEE {

    public static final Binding $ = ffmGenerate(Binding.class, LLVMCore.LIBRARY_CONFIG);

    @FFMPrefix("LLVM")
    public interface Binding {
        @FFMPointer long OrcCreateObjectLinkingLayerWithInProcessMemoryManager(@FFMPointer long Result, @FFMPointer long ES);
        @FFMPointer long OrcCreateRTDyldObjectLinkingLayerWithSectionMemoryManager(@FFMPointer long ES);
        @FFMPointer long OrcCreateRTDyldObjectLinkingLayerWithSectionMemoryManagerReserveAlloc(@FFMPointer long ES, @FFMBooleanInt boolean ReserveAlloc);
        @FFMPointer long OrcCreateRTDyldObjectLinkingLayerWithMCJITMemoryManagerLikeCallbacks(@FFMPointer long ES, @FFMNullable @FFMPointer long CreateContextCtx, @FFMPointer long CreateContext, @FFMPointer long NotifyTerminating, @FFMPointer long AllocateCodeSection, @FFMPointer long AllocateDataSection, @FFMPointer long FinalizeMemory, @FFMPointer long Destroy);
        void OrcRTDyldObjectLinkingLayerRegisterJITEventListener(@FFMPointer long RTDyldObjLinkingLayer, @FFMPointer long Listener);
    }

    protected LLVMOrcEE() {
        throw new UnsupportedOperationException();
    }

    // --- [ LLVMOrcCreateObjectLinkingLayerWithInProcessMemoryManager ] ---

    /** {@code LLVMErrorRef LLVMOrcCreateObjectLinkingLayerWithInProcessMemoryManager(LLVMOrcObjectLayerRef * Result, LLVMOrcExecutionSessionRef ES)} */
    public static @NativeType("LLVMErrorRef") long LLVMOrcCreateObjectLinkingLayerWithInProcessMemoryManager(@NativeType("LLVMOrcObjectLayerRef *") PointerBuffer Result, @NativeType("LLVMOrcExecutionSessionRef") long ES) {
        if (CHECKS) {
            check(Result, 1);
        }
        return $.OrcCreateObjectLinkingLayerWithInProcessMemoryManager(memAddress(Result), ES);
    }

    // --- [ LLVMOrcCreateRTDyldObjectLinkingLayerWithSectionMemoryManager ] ---

    /** {@code LLVMOrcObjectLayerRef LLVMOrcCreateRTDyldObjectLinkingLayerWithSectionMemoryManager(LLVMOrcExecutionSessionRef ES)} */
    public static @NativeType("LLVMOrcObjectLayerRef") long LLVMOrcCreateRTDyldObjectLinkingLayerWithSectionMemoryManager(@NativeType("LLVMOrcExecutionSessionRef") long ES) {
        return $.OrcCreateRTDyldObjectLinkingLayerWithSectionMemoryManager(ES);
    }

    // --- [ LLVMOrcCreateRTDyldObjectLinkingLayerWithSectionMemoryManagerReserveAlloc ] ---

    /** {@code LLVMOrcObjectLayerRef LLVMOrcCreateRTDyldObjectLinkingLayerWithSectionMemoryManagerReserveAlloc(LLVMOrcExecutionSessionRef ES, LLVMBool ReserveAlloc)} */
    public static @NativeType("LLVMOrcObjectLayerRef") long LLVMOrcCreateRTDyldObjectLinkingLayerWithSectionMemoryManagerReserveAlloc(@NativeType("LLVMOrcExecutionSessionRef") long ES, @NativeType("LLVMBool") boolean ReserveAlloc) {
        return $.OrcCreateRTDyldObjectLinkingLayerWithSectionMemoryManagerReserveAlloc(ES, ReserveAlloc);
    }

    // --- [ LLVMOrcCreateRTDyldObjectLinkingLayerWithMCJITMemoryManagerLikeCallbacks ] ---

    /** {@code LLVMOrcObjectLayerRef LLVMOrcCreateRTDyldObjectLinkingLayerWithMCJITMemoryManagerLikeCallbacks(LLVMOrcExecutionSessionRef ES, void * CreateContextCtx, LLVMMemoryManagerCreateContextCallback CreateContext, LLVMMemoryManagerNotifyTerminatingCallback NotifyTerminating, uint8_t * (*) (void *, uintptr_t, unsigned int, unsigned int, char const *) AllocateCodeSection, uint8_t * (*) (void *, uintptr_t, unsigned int, unsigned int, char const *, LLVMBool) AllocateDataSection, LLVMBool (*) (void *, char **) FinalizeMemory, void (*) (void *) Destroy)} */
    public static @NativeType("LLVMOrcObjectLayerRef") long LLVMOrcCreateRTDyldObjectLinkingLayerWithMCJITMemoryManagerLikeCallbacks(@NativeType("LLVMOrcExecutionSessionRef") long ES, @NativeType("void *") long CreateContextCtx, LLVMMemoryManagerCreateContextCallback CreateContext, LLVMMemoryManagerNotifyTerminatingCallback NotifyTerminating, @NativeType("uint8_t * (*) (void *, uintptr_t, unsigned int, unsigned int, char const *)") LLVMMemoryManagerAllocateCodeSectionCallback AllocateCodeSection, @NativeType("uint8_t * (*) (void *, uintptr_t, unsigned int, unsigned int, char const *, LLVMBool)") LLVMMemoryManagerAllocateDataSectionCallback AllocateDataSection, @NativeType("LLVMBool (*) (void *, char **)") LLVMMemoryManagerFinalizeMemoryCallback FinalizeMemory, @NativeType("void (*) (void *)") LLVMMemoryManagerDestroyCallback Destroy) {
        return $.OrcCreateRTDyldObjectLinkingLayerWithMCJITMemoryManagerLikeCallbacks(ES, CreateContextCtx, CreateContext.address(), NotifyTerminating.address(), AllocateCodeSection.address(), AllocateDataSection.address(), FinalizeMemory.address(), Destroy.address());
    }

    // --- [ LLVMOrcRTDyldObjectLinkingLayerRegisterJITEventListener ] ---

    /** {@code void LLVMOrcRTDyldObjectLinkingLayerRegisterJITEventListener(LLVMOrcObjectLayerRef RTDyldObjLinkingLayer, LLVMJITEventListenerRef Listener)} */
    public static void LLVMOrcRTDyldObjectLinkingLayerRegisterJITEventListener(@NativeType("LLVMOrcObjectLayerRef") long RTDyldObjLinkingLayer, @NativeType("LLVMJITEventListenerRef") long Listener) {
        $.OrcRTDyldObjectLinkingLayerRegisterJITEventListener(RTDyldObjLinkingLayer, Listener);
    }

}