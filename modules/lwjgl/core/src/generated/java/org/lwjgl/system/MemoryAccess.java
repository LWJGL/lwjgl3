/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.system;

import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.ffm.FFM.*;

final class MemoryAccess {

    public static final Binding $ = ffmGenerate(Binding.class, CoreNative.LIBRARY_CONFIG);

    @FFMPrefix("lwjgl_MemoryAccess_")
    public interface Binding {
        @FFMConstant @FFMPointer long aligned_alloc();
        @FFMConstant @FFMPointer long aligned_free();
        @FFMAddress int getPageSize();
        @FFMAddress int getCacheLineSize();
        @FFMAddress long getFunctionMissingAbort();
    }

    private MemoryAccess() {
        throw new UnsupportedOperationException();
    }

    // --- [ aligned_alloc ] ---

    /** {@code void * (*) (size_t, size_t) aligned_alloc(void)} */
    static final long aligned_alloc = $.aligned_alloc();

    // --- [ aligned_free ] ---

    /** {@code void (*) (void *) aligned_free(void)} */
    static final long aligned_free = $.aligned_free();

    // --- [ getPageSize ] ---

    /** {@code int getPageSize(void)} */
    static int getPageSize() {
        return $.getPageSize();
    }

    // --- [ getCacheLineSize ] ---

    /** {@code int getCacheLineSize(void)} */
    static int getCacheLineSize() {
        return $.getCacheLineSize();
    }

    // --- [ getFunctionMissingAbort ] ---

    /** {@code uintptr_t getFunctionMissingAbort(void)} */
    static @NativeType("uintptr_t") long getFunctionMissingAbort() {
        return $.getFunctionMissingAbort();
    }

}