/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.llvm;

import java.nio.*;

import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.Checks.*;
import static org.lwjgl.system.MemoryStack.*;
import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

public class ClangRewrite {

    public static final Binding $ = ffmGenerate(Binding.class, ClangIndex.LIBRARY_CONFIG);

    @FFMPrefix("clang_CXRewriter_")
    public interface Binding {
        @FFMPointer long create(@FFMPointer long TU);
        void insertTextBefore(@FFMPointer long Rew, @FFMByValue CXSourceLocation.FFM Loc, @FFMPointer long Insert);
        void replaceText(@FFMPointer long Rew, @FFMByValue CXSourceRange.FFM ToBeReplaced, @FFMPointer long Replacement);
        void removeText(@FFMPointer long Rew, @FFMByValue CXSourceRange.FFM ToBeRemoved);
        @FFMBooleanInt boolean overwriteChangedFiles(@FFMPointer long Rew);
        void writeMainFileToStdOut(@FFMPointer long Rew);
        void dispose(@FFMPointer long Rew);
    }

    protected ClangRewrite() {
        throw new UnsupportedOperationException();
    }

    // --- [ clang_CXRewriter_create ] ---

    /** {@code CXRewriter clang_CXRewriter_create(CXTranslationUnit TU)} */
    public static @NativeType("CXRewriter") long clang_CXRewriter_create(@NativeType("CXTranslationUnit") long TU) {
        return $.create(TU);
    }

    // --- [ clang_CXRewriter_insertTextBefore ] ---

    /** {@code void clang_CXRewriter_insertTextBefore(CXRewriter Rew, CXSourceLocation Loc, char const * Insert)} */
    public static void nclang_CXRewriter_insertTextBefore(long Rew, long Loc, long Insert) {
        $.insertTextBefore(Rew, CXSourceLocation.$.ofAddress(Loc), Insert);
    }

    /** {@code void clang_CXRewriter_insertTextBefore(CXRewriter Rew, CXSourceLocation Loc, char const * Insert)} */
    public static void clang_CXRewriter_insertTextBefore(@NativeType("CXRewriter") long Rew, CXSourceLocation Loc, @NativeType("char const *") ByteBuffer Insert) {
        if (CHECKS) {
            checkNT1(Insert);
        }
        nclang_CXRewriter_insertTextBefore(Rew, Loc.address(), memAddress(Insert));
    }

    /** {@code void clang_CXRewriter_insertTextBefore(CXRewriter Rew, CXSourceLocation Loc, char const * Insert)} */
    public static void clang_CXRewriter_insertTextBefore(@NativeType("CXRewriter") long Rew, CXSourceLocation Loc, @NativeType("char const *") CharSequence Insert) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(Insert, true);
            var InsertEncoded = stack.getPointerAddress();
            nclang_CXRewriter_insertTextBefore(Rew, Loc.address(), InsertEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ clang_CXRewriter_replaceText ] ---

    /** {@code void clang_CXRewriter_replaceText(CXRewriter Rew, CXSourceRange ToBeReplaced, char const * Replacement)} */
    public static void nclang_CXRewriter_replaceText(long Rew, long ToBeReplaced, long Replacement) {
        $.replaceText(Rew, CXSourceRange.$.ofAddress(ToBeReplaced), Replacement);
    }

    /** {@code void clang_CXRewriter_replaceText(CXRewriter Rew, CXSourceRange ToBeReplaced, char const * Replacement)} */
    public static void clang_CXRewriter_replaceText(@NativeType("CXRewriter") long Rew, CXSourceRange ToBeReplaced, @NativeType("char const *") ByteBuffer Replacement) {
        if (CHECKS) {
            checkNT1(Replacement);
        }
        nclang_CXRewriter_replaceText(Rew, ToBeReplaced.address(), memAddress(Replacement));
    }

    /** {@code void clang_CXRewriter_replaceText(CXRewriter Rew, CXSourceRange ToBeReplaced, char const * Replacement)} */
    public static void clang_CXRewriter_replaceText(@NativeType("CXRewriter") long Rew, CXSourceRange ToBeReplaced, @NativeType("char const *") CharSequence Replacement) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(Replacement, true);
            var ReplacementEncoded = stack.getPointerAddress();
            nclang_CXRewriter_replaceText(Rew, ToBeReplaced.address(), ReplacementEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ clang_CXRewriter_removeText ] ---

    /** {@code void clang_CXRewriter_removeText(CXRewriter Rew, CXSourceRange ToBeRemoved)} */
    public static void nclang_CXRewriter_removeText(long Rew, long ToBeRemoved) {
        $.removeText(Rew, CXSourceRange.$.ofAddress(ToBeRemoved));
    }

    /** {@code void clang_CXRewriter_removeText(CXRewriter Rew, CXSourceRange ToBeRemoved)} */
    public static void clang_CXRewriter_removeText(@NativeType("CXRewriter") long Rew, CXSourceRange ToBeRemoved) {
        nclang_CXRewriter_removeText(Rew, ToBeRemoved.address());
    }

    // --- [ clang_CXRewriter_overwriteChangedFiles ] ---

    /** {@code int clang_CXRewriter_overwriteChangedFiles(CXRewriter Rew)} */
    public static @NativeType("int") boolean clang_CXRewriter_overwriteChangedFiles(@NativeType("CXRewriter") long Rew) {
        return $.overwriteChangedFiles(Rew);
    }

    // --- [ clang_CXRewriter_writeMainFileToStdOut ] ---

    /** {@code void clang_CXRewriter_writeMainFileToStdOut(CXRewriter Rew)} */
    public static void clang_CXRewriter_writeMainFileToStdOut(@NativeType("CXRewriter") long Rew) {
        $.writeMainFileToStdOut(Rew);
    }

    // --- [ clang_CXRewriter_dispose ] ---

    /** {@code void clang_CXRewriter_dispose(CXRewriter Rew)} */
    public static void clang_CXRewriter_dispose(@NativeType("CXRewriter") long Rew) {
        $.dispose(Rew);
    }

}