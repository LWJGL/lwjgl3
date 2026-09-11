/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.llvm;

import java.lang.foreign.*;
import java.nio.*;

import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.Checks.*;
import static org.lwjgl.system.MemoryStack.*;
import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

public class ClangCompilationDatabase {

    public static final Binding $ = ffmGenerate(Binding.class, ClangIndex.LIBRARY_CONFIG);

    @FFMPrefix("clang_")
    public interface Binding {
        @FFMPointer long CompilationDatabase_fromDirectory(@FFMPointer long BuildDir, @FFMPointer long ErrorCode);
        void CompilationDatabase_dispose(@FFMPointer long database);
        @FFMPointer long CompilationDatabase_getCompileCommands(@FFMPointer long database, @FFMPointer long CompleteFileName);
        @FFMPointer long CompilationDatabase_getAllCompileCommands(@FFMPointer long database);
        void CompileCommands_dispose(@FFMPointer long commands);
        int CompileCommands_getSize(@FFMPointer long commands);
        @FFMPointer long CompileCommands_getCommand(@FFMPointer long commands, @FFMUnsigned int I);
        @FFMByValue CXString.FFM CompileCommand_getDirectory(SegmentAllocator __allocator, @FFMPointer long command);
        @FFMByValue CXString.FFM CompileCommand_getFilename(SegmentAllocator __allocator, @FFMPointer long command);
        int CompileCommand_getNumArgs(@FFMPointer long command);
        @FFMByValue CXString.FFM CompileCommand_getArg(SegmentAllocator __allocator, @FFMPointer long command, @FFMUnsigned int I);
        int CompileCommand_getNumMappedSources(@FFMPointer long command);
        @FFMByValue CXString.FFM CompileCommand_getMappedSourcePath(SegmentAllocator __allocator, @FFMPointer long command, @FFMUnsigned int I);
        @FFMByValue CXString.FFM CompileCommand_getMappedSourceContent(SegmentAllocator __allocator, @FFMPointer long command, @FFMUnsigned int I);
    }

    public static final int
        CXCompilationDatabase_NoError            = 0,
        CXCompilationDatabase_CanNotLoadDatabase = 1;

    protected ClangCompilationDatabase() {
        throw new UnsupportedOperationException();
    }

    // --- [ clang_CompilationDatabase_fromDirectory ] ---

    /** {@code CXCompilationDatabase clang_CompilationDatabase_fromDirectory(char const * BuildDir, CXCompilationDatabase_Error * ErrorCode)} */
    public static @NativeType("CXCompilationDatabase") long clang_CompilationDatabase_fromDirectory(@NativeType("char const *") ByteBuffer BuildDir, @NativeType("CXCompilationDatabase_Error *") IntBuffer ErrorCode) {
        if (CHECKS) {
            checkNT1(BuildDir);
            check(ErrorCode, 1);
        }
        return $.CompilationDatabase_fromDirectory(memAddress(BuildDir), memAddress(ErrorCode));
    }

    /** {@code CXCompilationDatabase clang_CompilationDatabase_fromDirectory(char const * BuildDir, CXCompilationDatabase_Error * ErrorCode)} */
    public static @NativeType("CXCompilationDatabase") long clang_CompilationDatabase_fromDirectory(@NativeType("char const *") CharSequence BuildDir, @NativeType("CXCompilationDatabase_Error *") IntBuffer ErrorCode) {
        if (CHECKS) {
            check(ErrorCode, 1);
        }
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nASCII(BuildDir, true);
            var BuildDirEncoded = stack.getPointerAddress();
            return $.CompilationDatabase_fromDirectory(BuildDirEncoded, memAddress(ErrorCode));
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ clang_CompilationDatabase_dispose ] ---

    /** {@code void clang_CompilationDatabase_dispose(CXCompilationDatabase database)} */
    public static void clang_CompilationDatabase_dispose(@NativeType("CXCompilationDatabase") long database) {
        $.CompilationDatabase_dispose(database);
    }

    // --- [ clang_CompilationDatabase_getCompileCommands ] ---

    /** {@code CXCompileCommands clang_CompilationDatabase_getCompileCommands(CXCompilationDatabase database, char const * CompleteFileName)} */
    public static @NativeType("CXCompileCommands") long clang_CompilationDatabase_getCompileCommands(@NativeType("CXCompilationDatabase") long database, @NativeType("char const *") ByteBuffer CompleteFileName) {
        if (CHECKS) {
            checkNT1(CompleteFileName);
        }
        return $.CompilationDatabase_getCompileCommands(database, memAddress(CompleteFileName));
    }

    /** {@code CXCompileCommands clang_CompilationDatabase_getCompileCommands(CXCompilationDatabase database, char const * CompleteFileName)} */
    public static @NativeType("CXCompileCommands") long clang_CompilationDatabase_getCompileCommands(@NativeType("CXCompilationDatabase") long database, @NativeType("char const *") CharSequence CompleteFileName) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nASCII(CompleteFileName, true);
            var CompleteFileNameEncoded = stack.getPointerAddress();
            return $.CompilationDatabase_getCompileCommands(database, CompleteFileNameEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ clang_CompilationDatabase_getAllCompileCommands ] ---

    /** {@code CXCompileCommands clang_CompilationDatabase_getAllCompileCommands(CXCompilationDatabase database)} */
    public static @NativeType("CXCompileCommands") long clang_CompilationDatabase_getAllCompileCommands(@NativeType("CXCompilationDatabase") long database) {
        return $.CompilationDatabase_getAllCompileCommands(database);
    }

    // --- [ clang_CompileCommands_dispose ] ---

    /** {@code void clang_CompileCommands_dispose(CXCompileCommands commands)} */
    public static void clang_CompileCommands_dispose(@NativeType("CXCompileCommands") long commands) {
        $.CompileCommands_dispose(commands);
    }

    // --- [ clang_CompileCommands_getSize ] ---

    /** {@code unsigned int clang_CompileCommands_getSize(CXCompileCommands commands)} */
    public static @NativeType("unsigned int") int clang_CompileCommands_getSize(@NativeType("CXCompileCommands") long commands) {
        return $.CompileCommands_getSize(commands);
    }

    // --- [ clang_CompileCommands_getCommand ] ---

    /** {@code CXCompileCommand clang_CompileCommands_getCommand(CXCompileCommands commands, unsigned int I)} */
    public static @NativeType("CXCompileCommand") long clang_CompileCommands_getCommand(@NativeType("CXCompileCommands") long commands, @NativeType("unsigned int") int I) {
        return $.CompileCommands_getCommand(commands, I);
    }

    // --- [ clang_CompileCommand_getDirectory ] ---

    /** {@code CXString clang_CompileCommand_getDirectory(CXCompileCommand command)} */
    public static void nclang_CompileCommand_getDirectory(long command, long __result) {
        $.CompileCommand_getDirectory((__size, _) -> MemorySegment.ofAddress(__result).reinterpret(__size), command);
    }

    /** {@code CXString clang_CompileCommand_getDirectory(CXCompileCommand command)} */
    public static CXString clang_CompileCommand_getDirectory(@NativeType("CXCompileCommand") long command, CXString __result) {
        nclang_CompileCommand_getDirectory(command, __result.address());
        return __result;
    }

    // --- [ clang_CompileCommand_getFilename ] ---

    /** {@code CXString clang_CompileCommand_getFilename(CXCompileCommand command)} */
    public static void nclang_CompileCommand_getFilename(long command, long __result) {
        $.CompileCommand_getFilename((__size, _) -> MemorySegment.ofAddress(__result).reinterpret(__size), command);
    }

    /** {@code CXString clang_CompileCommand_getFilename(CXCompileCommand command)} */
    public static CXString clang_CompileCommand_getFilename(@NativeType("CXCompileCommand") long command, CXString __result) {
        nclang_CompileCommand_getFilename(command, __result.address());
        return __result;
    }

    // --- [ clang_CompileCommand_getNumArgs ] ---

    /** {@code unsigned int clang_CompileCommand_getNumArgs(CXCompileCommand command)} */
    public static @NativeType("unsigned int") int clang_CompileCommand_getNumArgs(@NativeType("CXCompileCommand") long command) {
        return $.CompileCommand_getNumArgs(command);
    }

    // --- [ clang_CompileCommand_getArg ] ---

    /** {@code CXString clang_CompileCommand_getArg(CXCompileCommand command, unsigned int I)} */
    public static void nclang_CompileCommand_getArg(long command, int I, long __result) {
        $.CompileCommand_getArg((__size, _) -> MemorySegment.ofAddress(__result).reinterpret(__size), command, I);
    }

    /** {@code CXString clang_CompileCommand_getArg(CXCompileCommand command, unsigned int I)} */
    public static CXString clang_CompileCommand_getArg(@NativeType("CXCompileCommand") long command, @NativeType("unsigned int") int I, CXString __result) {
        nclang_CompileCommand_getArg(command, I, __result.address());
        return __result;
    }

    // --- [ clang_CompileCommand_getNumMappedSources ] ---

    /** {@code unsigned int clang_CompileCommand_getNumMappedSources(CXCompileCommand command)} */
    public static @NativeType("unsigned int") int clang_CompileCommand_getNumMappedSources(@NativeType("CXCompileCommand") long command) {
        return $.CompileCommand_getNumMappedSources(command);
    }

    // --- [ clang_CompileCommand_getMappedSourcePath ] ---

    /** {@code CXString clang_CompileCommand_getMappedSourcePath(CXCompileCommand command, unsigned int I)} */
    public static void nclang_CompileCommand_getMappedSourcePath(long command, int I, long __result) {
        $.CompileCommand_getMappedSourcePath((__size, _) -> MemorySegment.ofAddress(__result).reinterpret(__size), command, I);
    }

    /** {@code CXString clang_CompileCommand_getMappedSourcePath(CXCompileCommand command, unsigned int I)} */
    public static CXString clang_CompileCommand_getMappedSourcePath(@NativeType("CXCompileCommand") long command, @NativeType("unsigned int") int I, CXString __result) {
        nclang_CompileCommand_getMappedSourcePath(command, I, __result.address());
        return __result;
    }

    // --- [ clang_CompileCommand_getMappedSourceContent ] ---

    /** {@code CXString clang_CompileCommand_getMappedSourceContent(CXCompileCommand command, unsigned int I)} */
    public static void nclang_CompileCommand_getMappedSourceContent(long command, int I, long __result) {
        $.CompileCommand_getMappedSourceContent((__size, _) -> MemorySegment.ofAddress(__result).reinterpret(__size), command, I);
    }

    /** {@code CXString clang_CompileCommand_getMappedSourceContent(CXCompileCommand command, unsigned int I)} */
    public static CXString clang_CompileCommand_getMappedSourceContent(@NativeType("CXCompileCommand") long command, @NativeType("unsigned int") int I, CXString __result) {
        nclang_CompileCommand_getMappedSourceContent(command, I, __result.address());
        return __result;
    }

}