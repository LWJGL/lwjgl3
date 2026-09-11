/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.llvm;

import java.nio.*;

import org.lwjgl.*;
import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.Checks.*;
import static org.lwjgl.system.MemoryStack.*;
import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

public class ClangBuildSystem {

    public static final Binding $ = ffmGenerate(Binding.class, ClangIndex.LIBRARY_CONFIG);

    @FFMPrefix("clang_")
    public interface Binding {
        long getBuildSessionTimestamp();
        @FFMPointer long VirtualFileOverlay_create(@FFMUnsigned int options);
        int VirtualFileOverlay_addFileMapping(@FFMPointer long overlay, @FFMPointer long virtualPath, @FFMPointer long realPath);
        int VirtualFileOverlay_setCaseSensitivity(@FFMPointer long overlay, int caseSensitive);
        int VirtualFileOverlay_writeToBuffer(@FFMPointer long overlay, @FFMUnsigned int options, @FFMPointer long out_buffer_ptr, @FFMPointer long out_buffer_size);
        void free(@FFMPointer long buffer);
        void VirtualFileOverlay_dispose(@FFMPointer long overlay);
        @FFMPointer long ModuleMapDescriptor_create(@FFMUnsigned int options);
        int ModuleMapDescriptor_setFrameworkModuleName(@FFMPointer long descriptor, @FFMPointer long name);
        int ModuleMapDescriptor_setUmbrellaHeader(@FFMPointer long descriptor, @FFMPointer long name);
        int ModuleMapDescriptor_writeToBuffer(@FFMPointer long descriptor, @FFMUnsigned int options, @FFMPointer long out_buffer_ptr, @FFMPointer long out_buffer_size);
        void ModuleMapDescriptor_dispose(@FFMPointer long descriptor);
    }

    protected ClangBuildSystem() {
        throw new UnsupportedOperationException();
    }

    // --- [ clang_getBuildSessionTimestamp ] ---

    /** {@code unsigned long long clang_getBuildSessionTimestamp(void)} */
    public static @NativeType("unsigned long long") long clang_getBuildSessionTimestamp() {
        return $.getBuildSessionTimestamp();
    }

    // --- [ clang_VirtualFileOverlay_create ] ---

    /** {@code CXVirtualFileOverlay clang_VirtualFileOverlay_create(unsigned int options)} */
    public static @NativeType("CXVirtualFileOverlay") long clang_VirtualFileOverlay_create(@NativeType("unsigned int") int options) {
        return $.VirtualFileOverlay_create(options);
    }

    // --- [ clang_VirtualFileOverlay_addFileMapping ] ---

    /** {@code enum CXErrorCode clang_VirtualFileOverlay_addFileMapping(CXVirtualFileOverlay overlay, char const * virtualPath, char const * realPath)} */
    public static @NativeType("enum CXErrorCode") int clang_VirtualFileOverlay_addFileMapping(@NativeType("CXVirtualFileOverlay") long overlay, @NativeType("char const *") ByteBuffer virtualPath, @NativeType("char const *") ByteBuffer realPath) {
        if (CHECKS) {
            checkNT1(virtualPath);
            checkNT1(realPath);
        }
        return $.VirtualFileOverlay_addFileMapping(overlay, memAddress(virtualPath), memAddress(realPath));
    }

    /** {@code enum CXErrorCode clang_VirtualFileOverlay_addFileMapping(CXVirtualFileOverlay overlay, char const * virtualPath, char const * realPath)} */
    public static @NativeType("enum CXErrorCode") int clang_VirtualFileOverlay_addFileMapping(@NativeType("CXVirtualFileOverlay") long overlay, @NativeType("char const *") CharSequence virtualPath, @NativeType("char const *") CharSequence realPath) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nASCII(virtualPath, true);
            var virtualPathEncoded = stack.getPointerAddress();
            stack.nASCII(realPath, true);
            var realPathEncoded = stack.getPointerAddress();
            return $.VirtualFileOverlay_addFileMapping(overlay, virtualPathEncoded, realPathEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ clang_VirtualFileOverlay_setCaseSensitivity ] ---

    /** {@code enum CXErrorCode clang_VirtualFileOverlay_setCaseSensitivity(CXVirtualFileOverlay overlay, int caseSensitive)} */
    public static @NativeType("enum CXErrorCode") int clang_VirtualFileOverlay_setCaseSensitivity(@NativeType("CXVirtualFileOverlay") long overlay, int caseSensitive) {
        return $.VirtualFileOverlay_setCaseSensitivity(overlay, caseSensitive);
    }

    // --- [ clang_VirtualFileOverlay_writeToBuffer ] ---

    /** {@code enum CXErrorCode clang_VirtualFileOverlay_writeToBuffer(CXVirtualFileOverlay overlay, unsigned int options, char ** out_buffer_ptr, unsigned int * out_buffer_size)} */
    public static @NativeType("enum CXErrorCode") int clang_VirtualFileOverlay_writeToBuffer(@NativeType("CXVirtualFileOverlay") long overlay, @NativeType("unsigned int") int options, @NativeType("char **") PointerBuffer out_buffer_ptr, @NativeType("unsigned int *") IntBuffer out_buffer_size) {
        if (CHECKS) {
            check(out_buffer_ptr, 1);
            check(out_buffer_size, 1);
        }
        return $.VirtualFileOverlay_writeToBuffer(overlay, options, memAddress(out_buffer_ptr), memAddress(out_buffer_size));
    }

    // --- [ clang_free ] ---

    /** {@code void clang_free(void * buffer)} */
    public static void clang_free(@NativeType("void *") ByteBuffer buffer) {
        $.free(memAddress(buffer));
    }

    // --- [ clang_VirtualFileOverlay_dispose ] ---

    /** {@code void clang_VirtualFileOverlay_dispose(CXVirtualFileOverlay overlay)} */
    public static void clang_VirtualFileOverlay_dispose(@NativeType("CXVirtualFileOverlay") long overlay) {
        $.VirtualFileOverlay_dispose(overlay);
    }

    // --- [ clang_ModuleMapDescriptor_create ] ---

    /** {@code CXModuleMapDescriptor clang_ModuleMapDescriptor_create(unsigned int options)} */
    public static @NativeType("CXModuleMapDescriptor") long clang_ModuleMapDescriptor_create(@NativeType("unsigned int") int options) {
        return $.ModuleMapDescriptor_create(options);
    }

    // --- [ clang_ModuleMapDescriptor_setFrameworkModuleName ] ---

    /** {@code enum CXErrorCode clang_ModuleMapDescriptor_setFrameworkModuleName(CXModuleMapDescriptor descriptor, char const * name)} */
    public static @NativeType("enum CXErrorCode") int clang_ModuleMapDescriptor_setFrameworkModuleName(@NativeType("CXModuleMapDescriptor") long descriptor, @NativeType("char const *") ByteBuffer name) {
        if (CHECKS) {
            checkNT1(name);
        }
        return $.ModuleMapDescriptor_setFrameworkModuleName(descriptor, memAddress(name));
    }

    /** {@code enum CXErrorCode clang_ModuleMapDescriptor_setFrameworkModuleName(CXModuleMapDescriptor descriptor, char const * name)} */
    public static @NativeType("enum CXErrorCode") int clang_ModuleMapDescriptor_setFrameworkModuleName(@NativeType("CXModuleMapDescriptor") long descriptor, @NativeType("char const *") CharSequence name) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(name, true);
            var nameEncoded = stack.getPointerAddress();
            return $.ModuleMapDescriptor_setFrameworkModuleName(descriptor, nameEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ clang_ModuleMapDescriptor_setUmbrellaHeader ] ---

    /** {@code enum CXErrorCode clang_ModuleMapDescriptor_setUmbrellaHeader(CXModuleMapDescriptor descriptor, char const * name)} */
    public static @NativeType("enum CXErrorCode") int clang_ModuleMapDescriptor_setUmbrellaHeader(@NativeType("CXModuleMapDescriptor") long descriptor, @NativeType("char const *") ByteBuffer name) {
        if (CHECKS) {
            checkNT1(name);
        }
        return $.ModuleMapDescriptor_setUmbrellaHeader(descriptor, memAddress(name));
    }

    /** {@code enum CXErrorCode clang_ModuleMapDescriptor_setUmbrellaHeader(CXModuleMapDescriptor descriptor, char const * name)} */
    public static @NativeType("enum CXErrorCode") int clang_ModuleMapDescriptor_setUmbrellaHeader(@NativeType("CXModuleMapDescriptor") long descriptor, @NativeType("char const *") CharSequence name) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(name, true);
            var nameEncoded = stack.getPointerAddress();
            return $.ModuleMapDescriptor_setUmbrellaHeader(descriptor, nameEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ clang_ModuleMapDescriptor_writeToBuffer ] ---

    /** {@code enum CXErrorCode clang_ModuleMapDescriptor_writeToBuffer(CXModuleMapDescriptor descriptor, unsigned int options, char ** out_buffer_ptr, unsigned int * out_buffer_size)} */
    public static @NativeType("enum CXErrorCode") int clang_ModuleMapDescriptor_writeToBuffer(@NativeType("CXModuleMapDescriptor") long descriptor, @NativeType("unsigned int") int options, @NativeType("char **") PointerBuffer out_buffer_ptr, @NativeType("unsigned int *") IntBuffer out_buffer_size) {
        if (CHECKS) {
            check(out_buffer_ptr, 1);
            check(out_buffer_size, 1);
        }
        return $.ModuleMapDescriptor_writeToBuffer(descriptor, options, memAddress(out_buffer_ptr), memAddress(out_buffer_size));
    }

    // --- [ clang_ModuleMapDescriptor_dispose ] ---

    /** {@code void clang_ModuleMapDescriptor_dispose(CXModuleMapDescriptor descriptor)} */
    public static void clang_ModuleMapDescriptor_dispose(@NativeType("CXModuleMapDescriptor") long descriptor) {
        $.ModuleMapDescriptor_dispose(descriptor);
    }

}