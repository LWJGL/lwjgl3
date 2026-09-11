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

public class LLVMObject {

    public static final Binding $ = ffmGenerate(Binding.class, LLVMCore.LIBRARY_CONFIG);

    @FFMPrefix("LLVM")
    public interface Binding {
        @FFMPointer long CreateBinary(@FFMPointer long MemBuf, @FFMNullable @FFMPointer long Context, @FFMPointer long ErrorMessage);
        void DisposeBinary(@FFMPointer long BR);
        @FFMPointer long BinaryCopyMemoryBuffer(@FFMPointer long BR);
        int BinaryGetType(@FFMPointer long BR);
        @FFMPointer long MachOUniversalBinaryCopyObjectForArch(@FFMPointer long BR, @FFMPointer long Arch, long ArchLen, @FFMPointer long ErrorMessage);
        @FFMPointer long ObjectFileCopySectionIterator(@FFMPointer long BR);
        @FFMBooleanInt boolean ObjectFileIsSectionIteratorAtEnd(@FFMPointer long BR, @FFMPointer long SI);
        @FFMPointer long ObjectFileCopySymbolIterator(@FFMPointer long BR);
        @FFMBooleanInt boolean ObjectFileIsSymbolIteratorAtEnd(@FFMPointer long BR, @FFMPointer long SI);
        void DisposeSectionIterator(@FFMPointer long SI);
        void MoveToNextSection(@FFMPointer long SI);
        void MoveToContainingSection(@FFMPointer long Sect, @FFMPointer long Sym);
        void DisposeSymbolIterator(@FFMPointer long SI);
        void MoveToNextSymbol(@FFMPointer long SI);
        @FFMPointer long GetSectionName(@FFMPointer long SI);
        long GetSectionSize(@FFMPointer long SI);
        @FFMPointer long GetSectionContents(@FFMPointer long SI);
        long GetSectionAddress(@FFMPointer long SI);
        @FFMBooleanInt boolean GetSectionContainsSymbol(@FFMPointer long SI, @FFMPointer long Sym);
        @FFMPointer long GetRelocations(@FFMPointer long Section);
        void DisposeRelocationIterator(@FFMPointer long RI);
        @FFMBooleanInt boolean IsRelocationIteratorAtEnd(@FFMPointer long Section, @FFMPointer long RI);
        void MoveToNextRelocation(@FFMPointer long RI);
        @FFMPointer long GetSymbolName(@FFMPointer long SI);
        long GetSymbolAddress(@FFMPointer long SI);
        long GetSymbolSize(@FFMPointer long SI);
        long GetRelocationOffset(@FFMPointer long RI);
        @FFMPointer long GetRelocationSymbol(@FFMPointer long RI);
        long GetRelocationType(@FFMPointer long RI);
        @FFMPointer long GetRelocationTypeName(@FFMPointer long RI);
        @FFMPointer long GetRelocationValueString(@FFMPointer long RI);
        @FFMPointer long CreateObjectFile(@FFMPointer long MemBuf);
        void DisposeObjectFile(@FFMPointer long ObjectFile);
        @FFMPointer long GetSections(@FFMPointer long ObjectFile);
        @FFMBooleanInt boolean IsSectionIteratorAtEnd(@FFMPointer long ObjectFile, @FFMPointer long SI);
        @FFMPointer long GetSymbols(@FFMPointer long ObjectFile);
        @FFMBooleanInt boolean IsSymbolIteratorAtEnd(@FFMPointer long ObjectFile, @FFMPointer long SI);
    }

    public static final int
        LLVMBinaryTypeArchive              = 0,
        LLVMBinaryTypeMachOUniversalBinary = 1,
        LLVMBinaryTypeCOFFImportFile       = 2,
        LLVMBinaryTypeIR                   = 3,
        LLVMBinaryTypeWinRes               = 4,
        LLVMBinaryTypeCOFF                 = 5,
        LLVMBinaryTypeELF32L               = 6,
        LLVMBinaryTypeELF32B               = 7,
        LLVMBinaryTypeELF64L               = 8,
        LLVMBinaryTypeELF64B               = 9,
        LLVMBinaryTypeMachO32L             = 10,
        LLVMBinaryTypeMachO32B             = 11,
        LLVMBinaryTypeMachO64L             = 12,
        LLVMBinaryTypeMachO64B             = 13,
        LLVMBinaryTypeWasm                 = 14,
        LLVMBinaryTypeOffload              = 15,
        LLVMBinaryTypeDXcontainer          = 16;

    protected LLVMObject() {
        throw new UnsupportedOperationException();
    }

    // --- [ LLVMCreateBinary ] ---

    /** {@code LLVMBinaryRef LLVMCreateBinary(LLVMMemoryBufferRef MemBuf, LLVMContextRef Context, char ** ErrorMessage)} */
    public static @NativeType("LLVMBinaryRef") long LLVMCreateBinary(@NativeType("LLVMMemoryBufferRef") long MemBuf, @NativeType("LLVMContextRef") long Context, @NativeType("char **") PointerBuffer ErrorMessage) {
        if (CHECKS) {
            check(ErrorMessage, 1);
        }
        return $.CreateBinary(MemBuf, Context, memAddress(ErrorMessage));
    }

    // --- [ LLVMDisposeBinary ] ---

    /** {@code void LLVMDisposeBinary(LLVMBinaryRef BR)} */
    public static void LLVMDisposeBinary(@NativeType("LLVMBinaryRef") long BR) {
        $.DisposeBinary(BR);
    }

    // --- [ LLVMBinaryCopyMemoryBuffer ] ---

    /** {@code LLVMMemoryBufferRef LLVMBinaryCopyMemoryBuffer(LLVMBinaryRef BR)} */
    public static @NativeType("LLVMMemoryBufferRef") long LLVMBinaryCopyMemoryBuffer(@NativeType("LLVMBinaryRef") long BR) {
        return $.BinaryCopyMemoryBuffer(BR);
    }

    // --- [ LLVMBinaryGetType ] ---

    /** {@code LLVMBinaryType LLVMBinaryGetType(LLVMBinaryRef BR)} */
    public static @NativeType("LLVMBinaryType") int LLVMBinaryGetType(@NativeType("LLVMBinaryRef") long BR) {
        return $.BinaryGetType(BR);
    }

    // --- [ LLVMMachOUniversalBinaryCopyObjectForArch ] ---

    /** {@code LLVMBinaryRef LLVMMachOUniversalBinaryCopyObjectForArch(LLVMBinaryRef BR, char const * Arch, size_t ArchLen, char ** ErrorMessage)} */
    public static @NativeType("LLVMBinaryRef") long LLVMMachOUniversalBinaryCopyObjectForArch(@NativeType("LLVMBinaryRef") long BR, @NativeType("char const *") ByteBuffer Arch, @NativeType("char **") PointerBuffer ErrorMessage) {
        if (CHECKS) {
            check(ErrorMessage, 1);
        }
        return $.MachOUniversalBinaryCopyObjectForArch(BR, memAddress(Arch), (long)Arch.remaining(), memAddress(ErrorMessage));
    }

    /** {@code LLVMBinaryRef LLVMMachOUniversalBinaryCopyObjectForArch(LLVMBinaryRef BR, char const * Arch, size_t ArchLen, char ** ErrorMessage)} */
    public static @NativeType("LLVMBinaryRef") long LLVMMachOUniversalBinaryCopyObjectForArch(@NativeType("LLVMBinaryRef") long BR, @NativeType("char const *") CharSequence Arch, @NativeType("char **") PointerBuffer ErrorMessage) {
        if (CHECKS) {
            check(ErrorMessage, 1);
        }
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            var ArchEncodedLength = stack.nUTF8(Arch, false);
            var ArchEncoded = stack.getPointerAddress();
            return $.MachOUniversalBinaryCopyObjectForArch(BR, ArchEncoded, ArchEncodedLength, memAddress(ErrorMessage));
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMObjectFileCopySectionIterator ] ---

    /** {@code LLVMSectionIteratorRef LLVMObjectFileCopySectionIterator(LLVMBinaryRef BR)} */
    public static @NativeType("LLVMSectionIteratorRef") long LLVMObjectFileCopySectionIterator(@NativeType("LLVMBinaryRef") long BR) {
        return $.ObjectFileCopySectionIterator(BR);
    }

    // --- [ LLVMObjectFileIsSectionIteratorAtEnd ] ---

    /** {@code LLVMBool LLVMObjectFileIsSectionIteratorAtEnd(LLVMBinaryRef BR, LLVMSectionIteratorRef SI)} */
    public static @NativeType("LLVMBool") boolean LLVMObjectFileIsSectionIteratorAtEnd(@NativeType("LLVMBinaryRef") long BR, @NativeType("LLVMSectionIteratorRef") long SI) {
        return $.ObjectFileIsSectionIteratorAtEnd(BR, SI);
    }

    // --- [ LLVMObjectFileCopySymbolIterator ] ---

    /** {@code LLVMSymbolIteratorRef LLVMObjectFileCopySymbolIterator(LLVMBinaryRef BR)} */
    public static @NativeType("LLVMSymbolIteratorRef") long LLVMObjectFileCopySymbolIterator(@NativeType("LLVMBinaryRef") long BR) {
        return $.ObjectFileCopySymbolIterator(BR);
    }

    // --- [ LLVMObjectFileIsSymbolIteratorAtEnd ] ---

    /** {@code LLVMBool LLVMObjectFileIsSymbolIteratorAtEnd(LLVMBinaryRef BR, LLVMSymbolIteratorRef SI)} */
    public static @NativeType("LLVMBool") boolean LLVMObjectFileIsSymbolIteratorAtEnd(@NativeType("LLVMBinaryRef") long BR, @NativeType("LLVMSymbolIteratorRef") long SI) {
        return $.ObjectFileIsSymbolIteratorAtEnd(BR, SI);
    }

    // --- [ LLVMDisposeSectionIterator ] ---

    /** {@code void LLVMDisposeSectionIterator(LLVMSectionIteratorRef SI)} */
    public static void LLVMDisposeSectionIterator(@NativeType("LLVMSectionIteratorRef") long SI) {
        $.DisposeSectionIterator(SI);
    }

    // --- [ LLVMMoveToNextSection ] ---

    /** {@code void LLVMMoveToNextSection(LLVMSectionIteratorRef SI)} */
    public static void LLVMMoveToNextSection(@NativeType("LLVMSectionIteratorRef") long SI) {
        $.MoveToNextSection(SI);
    }

    // --- [ LLVMMoveToContainingSection ] ---

    /** {@code void LLVMMoveToContainingSection(LLVMSectionIteratorRef Sect, LLVMSymbolIteratorRef Sym)} */
    public static void LLVMMoveToContainingSection(@NativeType("LLVMSectionIteratorRef") long Sect, @NativeType("LLVMSymbolIteratorRef") long Sym) {
        $.MoveToContainingSection(Sect, Sym);
    }

    // --- [ LLVMDisposeSymbolIterator ] ---

    /** {@code void LLVMDisposeSymbolIterator(LLVMSymbolIteratorRef SI)} */
    public static void LLVMDisposeSymbolIterator(@NativeType("LLVMSymbolIteratorRef") long SI) {
        $.DisposeSymbolIterator(SI);
    }

    // --- [ LLVMMoveToNextSymbol ] ---

    /** {@code void LLVMMoveToNextSymbol(LLVMSymbolIteratorRef SI)} */
    public static void LLVMMoveToNextSymbol(@NativeType("LLVMSymbolIteratorRef") long SI) {
        $.MoveToNextSymbol(SI);
    }

    // --- [ LLVMGetSectionName ] ---

    /** {@code char const * LLVMGetSectionName(LLVMSectionIteratorRef SI)} */
    public static @Nullable @NativeType("char const *") String LLVMGetSectionName(@NativeType("LLVMSectionIteratorRef") long SI) {
        var __result = $.GetSectionName(SI);
        return memUTF8Safe(__result);
    }

    // --- [ LLVMGetSectionSize ] ---

    /** {@code uint64_t LLVMGetSectionSize(LLVMSectionIteratorRef SI)} */
    public static @NativeType("uint64_t") long LLVMGetSectionSize(@NativeType("LLVMSectionIteratorRef") long SI) {
        return $.GetSectionSize(SI);
    }

    // --- [ LLVMGetSectionContents ] ---

    /** {@code char const * LLVMGetSectionContents(LLVMSectionIteratorRef SI)} */
    public static @Nullable @NativeType("char const *") String LLVMGetSectionContents(@NativeType("LLVMSectionIteratorRef") long SI) {
        var __result = $.GetSectionContents(SI);
        return memUTF8Safe(__result);
    }

    // --- [ LLVMGetSectionAddress ] ---

    /** {@code uint64_t LLVMGetSectionAddress(LLVMSectionIteratorRef SI)} */
    public static @NativeType("uint64_t") long LLVMGetSectionAddress(@NativeType("LLVMSectionIteratorRef") long SI) {
        return $.GetSectionAddress(SI);
    }

    // --- [ LLVMGetSectionContainsSymbol ] ---

    /** {@code LLVMBool LLVMGetSectionContainsSymbol(LLVMSectionIteratorRef SI, LLVMSymbolIteratorRef Sym)} */
    public static @NativeType("LLVMBool") boolean LLVMGetSectionContainsSymbol(@NativeType("LLVMSectionIteratorRef") long SI, @NativeType("LLVMSymbolIteratorRef") long Sym) {
        return $.GetSectionContainsSymbol(SI, Sym);
    }

    // --- [ LLVMGetRelocations ] ---

    /** {@code LLVMRelocationIteratorRef LLVMGetRelocations(LLVMSectionIteratorRef Section)} */
    public static @NativeType("LLVMRelocationIteratorRef") long LLVMGetRelocations(@NativeType("LLVMSectionIteratorRef") long Section) {
        return $.GetRelocations(Section);
    }

    // --- [ LLVMDisposeRelocationIterator ] ---

    /** {@code void LLVMDisposeRelocationIterator(LLVMRelocationIteratorRef RI)} */
    public static void LLVMDisposeRelocationIterator(@NativeType("LLVMRelocationIteratorRef") long RI) {
        $.DisposeRelocationIterator(RI);
    }

    // --- [ LLVMIsRelocationIteratorAtEnd ] ---

    /** {@code LLVMBool LLVMIsRelocationIteratorAtEnd(LLVMSectionIteratorRef Section, LLVMRelocationIteratorRef RI)} */
    public static @NativeType("LLVMBool") boolean LLVMIsRelocationIteratorAtEnd(@NativeType("LLVMSectionIteratorRef") long Section, @NativeType("LLVMRelocationIteratorRef") long RI) {
        return $.IsRelocationIteratorAtEnd(Section, RI);
    }

    // --- [ LLVMMoveToNextRelocation ] ---

    /** {@code void LLVMMoveToNextRelocation(LLVMRelocationIteratorRef RI)} */
    public static void LLVMMoveToNextRelocation(@NativeType("LLVMRelocationIteratorRef") long RI) {
        $.MoveToNextRelocation(RI);
    }

    // --- [ LLVMGetSymbolName ] ---

    /** {@code char const * LLVMGetSymbolName(LLVMSymbolIteratorRef SI)} */
    public static @Nullable @NativeType("char const *") String LLVMGetSymbolName(@NativeType("LLVMSymbolIteratorRef") long SI) {
        var __result = $.GetSymbolName(SI);
        return memUTF8Safe(__result);
    }

    // --- [ LLVMGetSymbolAddress ] ---

    /** {@code uint64_t LLVMGetSymbolAddress(LLVMSymbolIteratorRef SI)} */
    public static @NativeType("uint64_t") long LLVMGetSymbolAddress(@NativeType("LLVMSymbolIteratorRef") long SI) {
        return $.GetSymbolAddress(SI);
    }

    // --- [ LLVMGetSymbolSize ] ---

    /** {@code uint64_t LLVMGetSymbolSize(LLVMSymbolIteratorRef SI)} */
    public static @NativeType("uint64_t") long LLVMGetSymbolSize(@NativeType("LLVMSymbolIteratorRef") long SI) {
        return $.GetSymbolSize(SI);
    }

    // --- [ LLVMGetRelocationOffset ] ---

    /** {@code uint64_t LLVMGetRelocationOffset(LLVMRelocationIteratorRef RI)} */
    public static @NativeType("uint64_t") long LLVMGetRelocationOffset(@NativeType("LLVMRelocationIteratorRef") long RI) {
        return $.GetRelocationOffset(RI);
    }

    // --- [ LLVMGetRelocationSymbol ] ---

    /** {@code LLVMSymbolIteratorRef LLVMGetRelocationSymbol(LLVMRelocationIteratorRef RI)} */
    public static @NativeType("LLVMSymbolIteratorRef") long LLVMGetRelocationSymbol(@NativeType("LLVMRelocationIteratorRef") long RI) {
        return $.GetRelocationSymbol(RI);
    }

    // --- [ LLVMGetRelocationType ] ---

    /** {@code uint64_t LLVMGetRelocationType(LLVMRelocationIteratorRef RI)} */
    public static @NativeType("uint64_t") long LLVMGetRelocationType(@NativeType("LLVMRelocationIteratorRef") long RI) {
        return $.GetRelocationType(RI);
    }

    // --- [ LLVMGetRelocationTypeName ] ---

    /** {@code char const * LLVMGetRelocationTypeName(LLVMRelocationIteratorRef RI)} */
    public static @Nullable @NativeType("char const *") String LLVMGetRelocationTypeName(@NativeType("LLVMRelocationIteratorRef") long RI) {
        var __result = $.GetRelocationTypeName(RI);
        return memUTF8Safe(__result);
    }

    // --- [ LLVMGetRelocationValueString ] ---

    /** {@code char const * LLVMGetRelocationValueString(LLVMRelocationIteratorRef RI)} */
    public static @Nullable @NativeType("char const *") String LLVMGetRelocationValueString(@NativeType("LLVMRelocationIteratorRef") long RI) {
        var __result = $.GetRelocationValueString(RI);
        return memUTF8Safe(__result);
    }

    // --- [ LLVMCreateObjectFile ] ---

    /** {@code LLVMObjectFileRef LLVMCreateObjectFile(LLVMMemoryBufferRef MemBuf)} */
    public static @NativeType("LLVMObjectFileRef") long LLVMCreateObjectFile(@NativeType("LLVMMemoryBufferRef") long MemBuf) {
        return $.CreateObjectFile(MemBuf);
    }

    // --- [ LLVMDisposeObjectFile ] ---

    /** {@code void LLVMDisposeObjectFile(LLVMObjectFileRef ObjectFile)} */
    public static void LLVMDisposeObjectFile(@NativeType("LLVMObjectFileRef") long ObjectFile) {
        $.DisposeObjectFile(ObjectFile);
    }

    // --- [ LLVMGetSections ] ---

    /** {@code LLVMSectionIteratorRef LLVMGetSections(LLVMObjectFileRef ObjectFile)} */
    public static @NativeType("LLVMSectionIteratorRef") long LLVMGetSections(@NativeType("LLVMObjectFileRef") long ObjectFile) {
        return $.GetSections(ObjectFile);
    }

    // --- [ LLVMIsSectionIteratorAtEnd ] ---

    /** {@code LLVMBool LLVMIsSectionIteratorAtEnd(LLVMObjectFileRef ObjectFile, LLVMSectionIteratorRef SI)} */
    public static @NativeType("LLVMBool") boolean LLVMIsSectionIteratorAtEnd(@NativeType("LLVMObjectFileRef") long ObjectFile, @NativeType("LLVMSectionIteratorRef") long SI) {
        return $.IsSectionIteratorAtEnd(ObjectFile, SI);
    }

    // --- [ LLVMGetSymbols ] ---

    /** {@code LLVMSymbolIteratorRef LLVMGetSymbols(LLVMObjectFileRef ObjectFile)} */
    public static @NativeType("LLVMSymbolIteratorRef") long LLVMGetSymbols(@NativeType("LLVMObjectFileRef") long ObjectFile) {
        return $.GetSymbols(ObjectFile);
    }

    // --- [ LLVMIsSymbolIteratorAtEnd ] ---

    /** {@code LLVMBool LLVMIsSymbolIteratorAtEnd(LLVMObjectFileRef ObjectFile, LLVMSymbolIteratorRef SI)} */
    public static @NativeType("LLVMBool") boolean LLVMIsSymbolIteratorAtEnd(@NativeType("LLVMObjectFileRef") long ObjectFile, @NativeType("LLVMSymbolIteratorRef") long SI) {
        return $.IsSymbolIteratorAtEnd(ObjectFile, SI);
    }

}