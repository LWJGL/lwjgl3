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

public class LLVMSupport {

    public static final Binding $ = ffmGenerate(Binding.class, LLVMCore.LIBRARY_CONFIG);

    @FFMPrefix("LLVM")
    public interface Binding {
        @FFMBooleanInt boolean LoadLibraryPermanently(@FFMPointer long Filename);
        void ParseCommandLineOptions(int argc, @FFMPointer long argv, @FFMPointer long Overview);
        @FFMPointer long SearchForAddressOfSymbol(@FFMPointer long symbolName);
        void AddSymbol(@FFMPointer long symbolName, @FFMPointer long symbolValue);
    }

    protected LLVMSupport() {
        throw new UnsupportedOperationException();
    }

    // --- [ LLVMLoadLibraryPermanently ] ---

    /** {@code LLVMBool LLVMLoadLibraryPermanently(char const * Filename)} */
    public static @NativeType("LLVMBool") boolean LLVMLoadLibraryPermanently(@NativeType("char const *") ByteBuffer Filename) {
        if (CHECKS) {
            checkNT1(Filename);
        }
        return $.LoadLibraryPermanently(memAddress(Filename));
    }

    /** {@code LLVMBool LLVMLoadLibraryPermanently(char const * Filename)} */
    public static @NativeType("LLVMBool") boolean LLVMLoadLibraryPermanently(@NativeType("char const *") CharSequence Filename) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(Filename, true);
            var FilenameEncoded = stack.getPointerAddress();
            return $.LoadLibraryPermanently(FilenameEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMParseCommandLineOptions ] ---

    /** {@code void LLVMParseCommandLineOptions(int argc, char const * const * argv, char const * Overview)} */
    public static void LLVMParseCommandLineOptions(@NativeType("char const * const *") PointerBuffer argv, @NativeType("char const *") ByteBuffer Overview) {
        if (CHECKS) {
            checkNT1(Overview);
        }
        $.ParseCommandLineOptions(argv.remaining(), memAddress(argv), memAddress(Overview));
    }

    /** {@code void LLVMParseCommandLineOptions(int argc, char const * const * argv, char const * Overview)} */
    public static void LLVMParseCommandLineOptions(@NativeType("char const * const *") PointerBuffer argv, @NativeType("char const *") CharSequence Overview) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(Overview, true);
            var OverviewEncoded = stack.getPointerAddress();
            $.ParseCommandLineOptions(argv.remaining(), memAddress(argv), OverviewEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMSearchForAddressOfSymbol ] ---

    /** {@code void * LLVMSearchForAddressOfSymbol(char const * symbolName)} */
    public static @NativeType("void *") long LLVMSearchForAddressOfSymbol(@NativeType("char const *") ByteBuffer symbolName) {
        if (CHECKS) {
            checkNT1(symbolName);
        }
        return $.SearchForAddressOfSymbol(memAddress(symbolName));
    }

    /** {@code void * LLVMSearchForAddressOfSymbol(char const * symbolName)} */
    public static @NativeType("void *") long LLVMSearchForAddressOfSymbol(@NativeType("char const *") CharSequence symbolName) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(symbolName, true);
            var symbolNameEncoded = stack.getPointerAddress();
            return $.SearchForAddressOfSymbol(symbolNameEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LLVMAddSymbol ] ---

    /** {@code void LLVMAddSymbol(char const * symbolName, void * symbolValue)} */
    public static void LLVMAddSymbol(@NativeType("char const *") ByteBuffer symbolName, @NativeType("void *") long symbolValue) {
        if (CHECKS) {
            checkNT1(symbolName);
        }
        $.AddSymbol(memAddress(symbolName), symbolValue);
    }

    /** {@code void LLVMAddSymbol(char const * symbolName, void * symbolValue)} */
    public static void LLVMAddSymbol(@NativeType("char const *") CharSequence symbolName, @NativeType("void *") long symbolValue) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(symbolName, true);
            var symbolNameEncoded = stack.getPointerAddress();
            $.AddSymbol(symbolNameEncoded, symbolValue);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

}