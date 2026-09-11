/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.llvm;

import java.lang.foreign.*;
import java.nio.*;

import org.lwjgl.*;
import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.Checks.*;
import static org.lwjgl.system.MemoryStack.*;
import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

public class ClangDocumentation {

    public static final Binding $ = ffmGenerate(Binding.class, ClangIndex.LIBRARY_CONFIG);

    @FFMPrefix("clang_")
    public interface Binding {
        @FFMByValue CXComment.FFM Cursor_getParsedComment(SegmentAllocator __allocator, @FFMByValue CXCursor.FFM C);
        int Comment_getKind(@FFMByValue CXComment.FFM Comment);
        int Comment_getNumChildren(@FFMByValue CXComment.FFM Comment);
        @FFMByValue CXComment.FFM Comment_getChild(SegmentAllocator __allocator, @FFMByValue CXComment.FFM Comment, @FFMUnsigned int ChildIdx);
        @FFMBooleanInt boolean Comment_isWhitespace(@FFMByValue CXComment.FFM Comment);
        @FFMBooleanInt boolean InlineContentComment_hasTrailingNewline(@FFMByValue CXComment.FFM Comment);
        @FFMByValue CXString.FFM TextComment_getText(SegmentAllocator __allocator, @FFMByValue CXComment.FFM Comment);
        @FFMByValue CXString.FFM InlineCommandComment_getCommandName(SegmentAllocator __allocator, @FFMByValue CXComment.FFM Comment);
        int InlineCommandComment_getRenderKind(@FFMByValue CXComment.FFM Comment);
        int InlineCommandComment_getNumArgs(@FFMByValue CXComment.FFM Comment);
        @FFMByValue CXString.FFM InlineCommandComment_getArgText(SegmentAllocator __allocator, @FFMByValue CXComment.FFM Comment, @FFMUnsigned int ArgIdx);
        @FFMByValue CXString.FFM HTMLTagComment_getTagName(SegmentAllocator __allocator, @FFMByValue CXComment.FFM Comment);
        @FFMBooleanInt boolean HTMLStartTagComment_isSelfClosing(@FFMByValue CXComment.FFM Comment);
        int HTMLStartTag_getNumAttrs(@FFMByValue CXComment.FFM Comment);
        @FFMByValue CXString.FFM HTMLStartTag_getAttrName(SegmentAllocator __allocator, @FFMByValue CXComment.FFM Comment, @FFMUnsigned int AttrIdx);
        @FFMByValue CXString.FFM HTMLStartTag_getAttrValue(SegmentAllocator __allocator, @FFMByValue CXComment.FFM Comment, @FFMUnsigned int AttrIdx);
        @FFMByValue CXString.FFM BlockCommandComment_getCommandName(SegmentAllocator __allocator, @FFMByValue CXComment.FFM Comment);
        int BlockCommandComment_getNumArgs(@FFMByValue CXComment.FFM Comment);
        @FFMByValue CXString.FFM BlockCommandComment_getArgText(SegmentAllocator __allocator, @FFMByValue CXComment.FFM Comment, @FFMUnsigned int ArgIdx);
        @FFMByValue CXComment.FFM BlockCommandComment_getParagraph(SegmentAllocator __allocator, @FFMByValue CXComment.FFM Comment);
        @FFMByValue CXString.FFM ParamCommandComment_getParamName(SegmentAllocator __allocator, @FFMByValue CXComment.FFM Comment);
        @FFMBooleanInt boolean ParamCommandComment_isParamIndexValid(@FFMByValue CXComment.FFM Comment);
        int ParamCommandComment_getParamIndex(@FFMByValue CXComment.FFM Comment);
        @FFMBooleanInt boolean ParamCommandComment_isDirectionExplicit(@FFMByValue CXComment.FFM Comment);
        int ParamCommandComment_getDirection(@FFMByValue CXComment.FFM Comment);
        @FFMByValue CXString.FFM TParamCommandComment_getParamName(SegmentAllocator __allocator, @FFMByValue CXComment.FFM Comment);
        @FFMBooleanInt boolean TParamCommandComment_isParamPositionValid(@FFMByValue CXComment.FFM Comment);
        int TParamCommandComment_getDepth(@FFMByValue CXComment.FFM Comment);
        int TParamCommandComment_getIndex(@FFMByValue CXComment.FFM Comment, @FFMUnsigned int Depth);
        @FFMByValue CXString.FFM VerbatimBlockLineComment_getText(SegmentAllocator __allocator, @FFMByValue CXComment.FFM Comment);
        @FFMByValue CXString.FFM VerbatimLineComment_getText(SegmentAllocator __allocator, @FFMByValue CXComment.FFM Comment);
        @FFMByValue CXString.FFM HTMLTagComment_getAsString(SegmentAllocator __allocator, @FFMByValue CXComment.FFM Comment);
        @FFMByValue CXString.FFM FullComment_getAsHTML(SegmentAllocator __allocator, @FFMByValue CXComment.FFM Comment);
        @FFMByValue CXString.FFM FullComment_getAsXML(SegmentAllocator __allocator, @FFMByValue CXComment.FFM Comment);
        int createAPISet(@FFMPointer long tu, @FFMPointer long out_api);
        void disposeAPISet(@FFMPointer long api);
        @FFMByValue CXString.FFM getSymbolGraphForUSR(SegmentAllocator __allocator, @FFMPointer long usr, @FFMPointer long api);
        @FFMByValue CXString.FFM getSymbolGraphForCursor(SegmentAllocator __allocator, @FFMByValue CXCursor.FFM cursor);
    }

    public static final int
        CXComment_Null                 = 0,
        CXComment_Text                 = 1,
        CXComment_InlineCommand        = 2,
        CXComment_HTMLStartTag         = 3,
        CXComment_HTMLEndTag           = 4,
        CXComment_Paragraph            = 5,
        CXComment_BlockCommand         = 6,
        CXComment_ParamCommand         = 7,
        CXComment_TParamCommand        = 8,
        CXComment_VerbatimBlockCommand = 9,
        CXComment_VerbatimBlockLine    = 10,
        CXComment_VerbatimLine         = 11,
        CXComment_FullComment          = 12;

    public static final int
        CXCommentInlineCommandRenderKind_Normal     = 0,
        CXCommentInlineCommandRenderKind_Bold       = 1,
        CXCommentInlineCommandRenderKind_Monospaced = 2,
        CXCommentInlineCommandRenderKind_Emphasized = 3,
        CXCommentInlineCommandRenderKind_Anchor     = 4;

    public static final int
        CXCommentParamPassDirection_In    = 0,
        CXCommentParamPassDirection_Out   = 1,
        CXCommentParamPassDirection_InOut = 2;

    protected ClangDocumentation() {
        throw new UnsupportedOperationException();
    }

    // --- [ clang_Cursor_getParsedComment ] ---

    /** {@code CXComment clang_Cursor_getParsedComment(CXCursor C)} */
    public static void nclang_Cursor_getParsedComment(long C, long __result) {
        $.Cursor_getParsedComment((__size, _) -> MemorySegment.ofAddress(__result).reinterpret(__size), CXCursor.$.ofAddress(C));
    }

    /** {@code CXComment clang_Cursor_getParsedComment(CXCursor C)} */
    public static CXComment clang_Cursor_getParsedComment(CXCursor C, CXComment __result) {
        nclang_Cursor_getParsedComment(C.address(), __result.address());
        return __result;
    }

    // --- [ clang_Comment_getKind ] ---

    /** {@code enum CXCommentKind clang_Comment_getKind(CXComment Comment)} */
    public static int nclang_Comment_getKind(long Comment) {
        return $.Comment_getKind(CXComment.$.ofAddress(Comment));
    }

    /** {@code enum CXCommentKind clang_Comment_getKind(CXComment Comment)} */
    public static @NativeType("enum CXCommentKind") int clang_Comment_getKind(CXComment Comment) {
        return nclang_Comment_getKind(Comment.address());
    }

    // --- [ clang_Comment_getNumChildren ] ---

    /** {@code unsigned clang_Comment_getNumChildren(CXComment Comment)} */
    public static int nclang_Comment_getNumChildren(long Comment) {
        return $.Comment_getNumChildren(CXComment.$.ofAddress(Comment));
    }

    /** {@code unsigned clang_Comment_getNumChildren(CXComment Comment)} */
    public static @NativeType("unsigned") int clang_Comment_getNumChildren(CXComment Comment) {
        return nclang_Comment_getNumChildren(Comment.address());
    }

    // --- [ clang_Comment_getChild ] ---

    /** {@code CXComment clang_Comment_getChild(CXComment Comment, unsigned ChildIdx)} */
    public static void nclang_Comment_getChild(long Comment, int ChildIdx, long __result) {
        $.Comment_getChild((__size, _) -> MemorySegment.ofAddress(__result).reinterpret(__size), CXComment.$.ofAddress(Comment), ChildIdx);
    }

    /** {@code CXComment clang_Comment_getChild(CXComment Comment, unsigned ChildIdx)} */
    public static CXComment clang_Comment_getChild(CXComment Comment, @NativeType("unsigned") int ChildIdx, CXComment __result) {
        nclang_Comment_getChild(Comment.address(), ChildIdx, __result.address());
        return __result;
    }

    // --- [ clang_Comment_isWhitespace ] ---

    /** {@code unsigned clang_Comment_isWhitespace(CXComment Comment)} */
    public static int nclang_Comment_isWhitespace(long Comment) {
        return $.Comment_isWhitespace(CXComment.$.ofAddress(Comment)) ? 1 : 0;
    }

    /** {@code unsigned clang_Comment_isWhitespace(CXComment Comment)} */
    public static @NativeType("unsigned") boolean clang_Comment_isWhitespace(CXComment Comment) {
        return nclang_Comment_isWhitespace(Comment.address()) != 0;
    }

    // --- [ clang_InlineContentComment_hasTrailingNewline ] ---

    /** {@code unsigned clang_InlineContentComment_hasTrailingNewline(CXComment Comment)} */
    public static int nclang_InlineContentComment_hasTrailingNewline(long Comment) {
        return $.InlineContentComment_hasTrailingNewline(CXComment.$.ofAddress(Comment)) ? 1 : 0;
    }

    /** {@code unsigned clang_InlineContentComment_hasTrailingNewline(CXComment Comment)} */
    public static @NativeType("unsigned") boolean clang_InlineContentComment_hasTrailingNewline(CXComment Comment) {
        return nclang_InlineContentComment_hasTrailingNewline(Comment.address()) != 0;
    }

    // --- [ clang_TextComment_getText ] ---

    /** {@code CXString clang_TextComment_getText(CXComment Comment)} */
    public static void nclang_TextComment_getText(long Comment, long __result) {
        $.TextComment_getText((__size, _) -> MemorySegment.ofAddress(__result).reinterpret(__size), CXComment.$.ofAddress(Comment));
    }

    /** {@code CXString clang_TextComment_getText(CXComment Comment)} */
    public static CXString clang_TextComment_getText(CXComment Comment, CXString __result) {
        nclang_TextComment_getText(Comment.address(), __result.address());
        return __result;
    }

    // --- [ clang_InlineCommandComment_getCommandName ] ---

    /** {@code CXString clang_InlineCommandComment_getCommandName(CXComment Comment)} */
    public static void nclang_InlineCommandComment_getCommandName(long Comment, long __result) {
        $.InlineCommandComment_getCommandName((__size, _) -> MemorySegment.ofAddress(__result).reinterpret(__size), CXComment.$.ofAddress(Comment));
    }

    /** {@code CXString clang_InlineCommandComment_getCommandName(CXComment Comment)} */
    public static CXString clang_InlineCommandComment_getCommandName(CXComment Comment, CXString __result) {
        nclang_InlineCommandComment_getCommandName(Comment.address(), __result.address());
        return __result;
    }

    // --- [ clang_InlineCommandComment_getRenderKind ] ---

    /** {@code enum CXCommentInlineCommandRenderKind clang_InlineCommandComment_getRenderKind(CXComment Comment)} */
    public static int nclang_InlineCommandComment_getRenderKind(long Comment) {
        return $.InlineCommandComment_getRenderKind(CXComment.$.ofAddress(Comment));
    }

    /** {@code enum CXCommentInlineCommandRenderKind clang_InlineCommandComment_getRenderKind(CXComment Comment)} */
    public static @NativeType("enum CXCommentInlineCommandRenderKind") int clang_InlineCommandComment_getRenderKind(CXComment Comment) {
        return nclang_InlineCommandComment_getRenderKind(Comment.address());
    }

    // --- [ clang_InlineCommandComment_getNumArgs ] ---

    /** {@code unsigned clang_InlineCommandComment_getNumArgs(CXComment Comment)} */
    public static int nclang_InlineCommandComment_getNumArgs(long Comment) {
        return $.InlineCommandComment_getNumArgs(CXComment.$.ofAddress(Comment));
    }

    /** {@code unsigned clang_InlineCommandComment_getNumArgs(CXComment Comment)} */
    public static @NativeType("unsigned") int clang_InlineCommandComment_getNumArgs(CXComment Comment) {
        return nclang_InlineCommandComment_getNumArgs(Comment.address());
    }

    // --- [ clang_InlineCommandComment_getArgText ] ---

    /** {@code CXString clang_InlineCommandComment_getArgText(CXComment Comment, unsigned ArgIdx)} */
    public static void nclang_InlineCommandComment_getArgText(long Comment, int ArgIdx, long __result) {
        $.InlineCommandComment_getArgText((__size, _) -> MemorySegment.ofAddress(__result).reinterpret(__size), CXComment.$.ofAddress(Comment), ArgIdx);
    }

    /** {@code CXString clang_InlineCommandComment_getArgText(CXComment Comment, unsigned ArgIdx)} */
    public static CXString clang_InlineCommandComment_getArgText(CXComment Comment, @NativeType("unsigned") int ArgIdx, CXString __result) {
        nclang_InlineCommandComment_getArgText(Comment.address(), ArgIdx, __result.address());
        return __result;
    }

    // --- [ clang_HTMLTagComment_getTagName ] ---

    /** {@code CXString clang_HTMLTagComment_getTagName(CXComment Comment)} */
    public static void nclang_HTMLTagComment_getTagName(long Comment, long __result) {
        $.HTMLTagComment_getTagName((__size, _) -> MemorySegment.ofAddress(__result).reinterpret(__size), CXComment.$.ofAddress(Comment));
    }

    /** {@code CXString clang_HTMLTagComment_getTagName(CXComment Comment)} */
    public static CXString clang_HTMLTagComment_getTagName(CXComment Comment, CXString __result) {
        nclang_HTMLTagComment_getTagName(Comment.address(), __result.address());
        return __result;
    }

    // --- [ clang_HTMLStartTagComment_isSelfClosing ] ---

    /** {@code unsigned clang_HTMLStartTagComment_isSelfClosing(CXComment Comment)} */
    public static int nclang_HTMLStartTagComment_isSelfClosing(long Comment) {
        return $.HTMLStartTagComment_isSelfClosing(CXComment.$.ofAddress(Comment)) ? 1 : 0;
    }

    /** {@code unsigned clang_HTMLStartTagComment_isSelfClosing(CXComment Comment)} */
    public static @NativeType("unsigned") boolean clang_HTMLStartTagComment_isSelfClosing(CXComment Comment) {
        return nclang_HTMLStartTagComment_isSelfClosing(Comment.address()) != 0;
    }

    // --- [ clang_HTMLStartTag_getNumAttrs ] ---

    /** {@code unsigned clang_HTMLStartTag_getNumAttrs(CXComment Comment)} */
    public static int nclang_HTMLStartTag_getNumAttrs(long Comment) {
        return $.HTMLStartTag_getNumAttrs(CXComment.$.ofAddress(Comment));
    }

    /** {@code unsigned clang_HTMLStartTag_getNumAttrs(CXComment Comment)} */
    public static @NativeType("unsigned") int clang_HTMLStartTag_getNumAttrs(CXComment Comment) {
        return nclang_HTMLStartTag_getNumAttrs(Comment.address());
    }

    // --- [ clang_HTMLStartTag_getAttrName ] ---

    /** {@code CXString clang_HTMLStartTag_getAttrName(CXComment Comment, unsigned AttrIdx)} */
    public static void nclang_HTMLStartTag_getAttrName(long Comment, int AttrIdx, long __result) {
        $.HTMLStartTag_getAttrName((__size, _) -> MemorySegment.ofAddress(__result).reinterpret(__size), CXComment.$.ofAddress(Comment), AttrIdx);
    }

    /** {@code CXString clang_HTMLStartTag_getAttrName(CXComment Comment, unsigned AttrIdx)} */
    public static CXString clang_HTMLStartTag_getAttrName(CXComment Comment, @NativeType("unsigned") int AttrIdx, CXString __result) {
        nclang_HTMLStartTag_getAttrName(Comment.address(), AttrIdx, __result.address());
        return __result;
    }

    // --- [ clang_HTMLStartTag_getAttrValue ] ---

    /** {@code CXString clang_HTMLStartTag_getAttrValue(CXComment Comment, unsigned AttrIdx)} */
    public static void nclang_HTMLStartTag_getAttrValue(long Comment, int AttrIdx, long __result) {
        $.HTMLStartTag_getAttrValue((__size, _) -> MemorySegment.ofAddress(__result).reinterpret(__size), CXComment.$.ofAddress(Comment), AttrIdx);
    }

    /** {@code CXString clang_HTMLStartTag_getAttrValue(CXComment Comment, unsigned AttrIdx)} */
    public static CXString clang_HTMLStartTag_getAttrValue(CXComment Comment, @NativeType("unsigned") int AttrIdx, CXString __result) {
        nclang_HTMLStartTag_getAttrValue(Comment.address(), AttrIdx, __result.address());
        return __result;
    }

    // --- [ clang_BlockCommandComment_getCommandName ] ---

    /** {@code CXString clang_BlockCommandComment_getCommandName(CXComment Comment)} */
    public static void nclang_BlockCommandComment_getCommandName(long Comment, long __result) {
        $.BlockCommandComment_getCommandName((__size, _) -> MemorySegment.ofAddress(__result).reinterpret(__size), CXComment.$.ofAddress(Comment));
    }

    /** {@code CXString clang_BlockCommandComment_getCommandName(CXComment Comment)} */
    public static CXString clang_BlockCommandComment_getCommandName(CXComment Comment, CXString __result) {
        nclang_BlockCommandComment_getCommandName(Comment.address(), __result.address());
        return __result;
    }

    // --- [ clang_BlockCommandComment_getNumArgs ] ---

    /** {@code unsigned clang_BlockCommandComment_getNumArgs(CXComment Comment)} */
    public static int nclang_BlockCommandComment_getNumArgs(long Comment) {
        return $.BlockCommandComment_getNumArgs(CXComment.$.ofAddress(Comment));
    }

    /** {@code unsigned clang_BlockCommandComment_getNumArgs(CXComment Comment)} */
    public static @NativeType("unsigned") int clang_BlockCommandComment_getNumArgs(CXComment Comment) {
        return nclang_BlockCommandComment_getNumArgs(Comment.address());
    }

    // --- [ clang_BlockCommandComment_getArgText ] ---

    /** {@code CXString clang_BlockCommandComment_getArgText(CXComment Comment, unsigned ArgIdx)} */
    public static void nclang_BlockCommandComment_getArgText(long Comment, int ArgIdx, long __result) {
        $.BlockCommandComment_getArgText((__size, _) -> MemorySegment.ofAddress(__result).reinterpret(__size), CXComment.$.ofAddress(Comment), ArgIdx);
    }

    /** {@code CXString clang_BlockCommandComment_getArgText(CXComment Comment, unsigned ArgIdx)} */
    public static CXString clang_BlockCommandComment_getArgText(CXComment Comment, @NativeType("unsigned") int ArgIdx, CXString __result) {
        nclang_BlockCommandComment_getArgText(Comment.address(), ArgIdx, __result.address());
        return __result;
    }

    // --- [ clang_BlockCommandComment_getParagraph ] ---

    /** {@code CXComment clang_BlockCommandComment_getParagraph(CXComment Comment)} */
    public static void nclang_BlockCommandComment_getParagraph(long Comment, long __result) {
        $.BlockCommandComment_getParagraph((__size, _) -> MemorySegment.ofAddress(__result).reinterpret(__size), CXComment.$.ofAddress(Comment));
    }

    /** {@code CXComment clang_BlockCommandComment_getParagraph(CXComment Comment)} */
    public static CXComment clang_BlockCommandComment_getParagraph(CXComment Comment, CXComment __result) {
        nclang_BlockCommandComment_getParagraph(Comment.address(), __result.address());
        return __result;
    }

    // --- [ clang_ParamCommandComment_getParamName ] ---

    /** {@code CXString clang_ParamCommandComment_getParamName(CXComment Comment)} */
    public static void nclang_ParamCommandComment_getParamName(long Comment, long __result) {
        $.ParamCommandComment_getParamName((__size, _) -> MemorySegment.ofAddress(__result).reinterpret(__size), CXComment.$.ofAddress(Comment));
    }

    /** {@code CXString clang_ParamCommandComment_getParamName(CXComment Comment)} */
    public static CXString clang_ParamCommandComment_getParamName(CXComment Comment, CXString __result) {
        nclang_ParamCommandComment_getParamName(Comment.address(), __result.address());
        return __result;
    }

    // --- [ clang_ParamCommandComment_isParamIndexValid ] ---

    /** {@code unsigned clang_ParamCommandComment_isParamIndexValid(CXComment Comment)} */
    public static int nclang_ParamCommandComment_isParamIndexValid(long Comment) {
        return $.ParamCommandComment_isParamIndexValid(CXComment.$.ofAddress(Comment)) ? 1 : 0;
    }

    /** {@code unsigned clang_ParamCommandComment_isParamIndexValid(CXComment Comment)} */
    public static @NativeType("unsigned") boolean clang_ParamCommandComment_isParamIndexValid(CXComment Comment) {
        return nclang_ParamCommandComment_isParamIndexValid(Comment.address()) != 0;
    }

    // --- [ clang_ParamCommandComment_getParamIndex ] ---

    /** {@code unsigned clang_ParamCommandComment_getParamIndex(CXComment Comment)} */
    public static int nclang_ParamCommandComment_getParamIndex(long Comment) {
        return $.ParamCommandComment_getParamIndex(CXComment.$.ofAddress(Comment));
    }

    /** {@code unsigned clang_ParamCommandComment_getParamIndex(CXComment Comment)} */
    public static @NativeType("unsigned") int clang_ParamCommandComment_getParamIndex(CXComment Comment) {
        return nclang_ParamCommandComment_getParamIndex(Comment.address());
    }

    // --- [ clang_ParamCommandComment_isDirectionExplicit ] ---

    /** {@code unsigned clang_ParamCommandComment_isDirectionExplicit(CXComment Comment)} */
    public static int nclang_ParamCommandComment_isDirectionExplicit(long Comment) {
        return $.ParamCommandComment_isDirectionExplicit(CXComment.$.ofAddress(Comment)) ? 1 : 0;
    }

    /** {@code unsigned clang_ParamCommandComment_isDirectionExplicit(CXComment Comment)} */
    public static @NativeType("unsigned") boolean clang_ParamCommandComment_isDirectionExplicit(CXComment Comment) {
        return nclang_ParamCommandComment_isDirectionExplicit(Comment.address()) != 0;
    }

    // --- [ clang_ParamCommandComment_getDirection ] ---

    /** {@code enum CXCommentParamPassDirection clang_ParamCommandComment_getDirection(CXComment Comment)} */
    public static int nclang_ParamCommandComment_getDirection(long Comment) {
        return $.ParamCommandComment_getDirection(CXComment.$.ofAddress(Comment));
    }

    /** {@code enum CXCommentParamPassDirection clang_ParamCommandComment_getDirection(CXComment Comment)} */
    public static @NativeType("enum CXCommentParamPassDirection") int clang_ParamCommandComment_getDirection(CXComment Comment) {
        return nclang_ParamCommandComment_getDirection(Comment.address());
    }

    // --- [ clang_TParamCommandComment_getParamName ] ---

    /** {@code CXString clang_TParamCommandComment_getParamName(CXComment Comment)} */
    public static void nclang_TParamCommandComment_getParamName(long Comment, long __result) {
        $.TParamCommandComment_getParamName((__size, _) -> MemorySegment.ofAddress(__result).reinterpret(__size), CXComment.$.ofAddress(Comment));
    }

    /** {@code CXString clang_TParamCommandComment_getParamName(CXComment Comment)} */
    public static CXString clang_TParamCommandComment_getParamName(CXComment Comment, CXString __result) {
        nclang_TParamCommandComment_getParamName(Comment.address(), __result.address());
        return __result;
    }

    // --- [ clang_TParamCommandComment_isParamPositionValid ] ---

    /** {@code unsigned clang_TParamCommandComment_isParamPositionValid(CXComment Comment)} */
    public static int nclang_TParamCommandComment_isParamPositionValid(long Comment) {
        return $.TParamCommandComment_isParamPositionValid(CXComment.$.ofAddress(Comment)) ? 1 : 0;
    }

    /** {@code unsigned clang_TParamCommandComment_isParamPositionValid(CXComment Comment)} */
    public static @NativeType("unsigned") boolean clang_TParamCommandComment_isParamPositionValid(CXComment Comment) {
        return nclang_TParamCommandComment_isParamPositionValid(Comment.address()) != 0;
    }

    // --- [ clang_TParamCommandComment_getDepth ] ---

    /** {@code unsigned clang_TParamCommandComment_getDepth(CXComment Comment)} */
    public static int nclang_TParamCommandComment_getDepth(long Comment) {
        return $.TParamCommandComment_getDepth(CXComment.$.ofAddress(Comment));
    }

    /** {@code unsigned clang_TParamCommandComment_getDepth(CXComment Comment)} */
    public static @NativeType("unsigned") int clang_TParamCommandComment_getDepth(CXComment Comment) {
        return nclang_TParamCommandComment_getDepth(Comment.address());
    }

    // --- [ clang_TParamCommandComment_getIndex ] ---

    /** {@code unsigned clang_TParamCommandComment_getIndex(CXComment Comment, unsigned Depth)} */
    public static int nclang_TParamCommandComment_getIndex(long Comment, int Depth) {
        return $.TParamCommandComment_getIndex(CXComment.$.ofAddress(Comment), Depth);
    }

    /** {@code unsigned clang_TParamCommandComment_getIndex(CXComment Comment, unsigned Depth)} */
    public static @NativeType("unsigned") int clang_TParamCommandComment_getIndex(CXComment Comment, @NativeType("unsigned") int Depth) {
        return nclang_TParamCommandComment_getIndex(Comment.address(), Depth);
    }

    // --- [ clang_VerbatimBlockLineComment_getText ] ---

    /** {@code CXString clang_VerbatimBlockLineComment_getText(CXComment Comment)} */
    public static void nclang_VerbatimBlockLineComment_getText(long Comment, long __result) {
        $.VerbatimBlockLineComment_getText((__size, _) -> MemorySegment.ofAddress(__result).reinterpret(__size), CXComment.$.ofAddress(Comment));
    }

    /** {@code CXString clang_VerbatimBlockLineComment_getText(CXComment Comment)} */
    public static CXString clang_VerbatimBlockLineComment_getText(CXComment Comment, CXString __result) {
        nclang_VerbatimBlockLineComment_getText(Comment.address(), __result.address());
        return __result;
    }

    // --- [ clang_VerbatimLineComment_getText ] ---

    /** {@code CXString clang_VerbatimLineComment_getText(CXComment Comment)} */
    public static void nclang_VerbatimLineComment_getText(long Comment, long __result) {
        $.VerbatimLineComment_getText((__size, _) -> MemorySegment.ofAddress(__result).reinterpret(__size), CXComment.$.ofAddress(Comment));
    }

    /** {@code CXString clang_VerbatimLineComment_getText(CXComment Comment)} */
    public static CXString clang_VerbatimLineComment_getText(CXComment Comment, CXString __result) {
        nclang_VerbatimLineComment_getText(Comment.address(), __result.address());
        return __result;
    }

    // --- [ clang_HTMLTagComment_getAsString ] ---

    /** {@code CXString clang_HTMLTagComment_getAsString(CXComment Comment)} */
    public static void nclang_HTMLTagComment_getAsString(long Comment, long __result) {
        $.HTMLTagComment_getAsString((__size, _) -> MemorySegment.ofAddress(__result).reinterpret(__size), CXComment.$.ofAddress(Comment));
    }

    /** {@code CXString clang_HTMLTagComment_getAsString(CXComment Comment)} */
    public static CXString clang_HTMLTagComment_getAsString(CXComment Comment, CXString __result) {
        nclang_HTMLTagComment_getAsString(Comment.address(), __result.address());
        return __result;
    }

    // --- [ clang_FullComment_getAsHTML ] ---

    /** {@code CXString clang_FullComment_getAsHTML(CXComment Comment)} */
    public static void nclang_FullComment_getAsHTML(long Comment, long __result) {
        $.FullComment_getAsHTML((__size, _) -> MemorySegment.ofAddress(__result).reinterpret(__size), CXComment.$.ofAddress(Comment));
    }

    /** {@code CXString clang_FullComment_getAsHTML(CXComment Comment)} */
    public static CXString clang_FullComment_getAsHTML(CXComment Comment, CXString __result) {
        nclang_FullComment_getAsHTML(Comment.address(), __result.address());
        return __result;
    }

    // --- [ clang_FullComment_getAsXML ] ---

    /** {@code CXString clang_FullComment_getAsXML(CXComment Comment)} */
    public static void nclang_FullComment_getAsXML(long Comment, long __result) {
        $.FullComment_getAsXML((__size, _) -> MemorySegment.ofAddress(__result).reinterpret(__size), CXComment.$.ofAddress(Comment));
    }

    /** {@code CXString clang_FullComment_getAsXML(CXComment Comment)} */
    public static CXString clang_FullComment_getAsXML(CXComment Comment, CXString __result) {
        nclang_FullComment_getAsXML(Comment.address(), __result.address());
        return __result;
    }

    // --- [ clang_createAPISet ] ---

    /** {@code enum CXErrorCode clang_createAPISet(CXTranslationUnit tu, CXAPISet * out_api)} */
    public static @NativeType("enum CXErrorCode") int clang_createAPISet(@NativeType("CXTranslationUnit") long tu, @NativeType("CXAPISet *") PointerBuffer out_api) {
        if (CHECKS) {
            check(out_api, 1);
        }
        return $.createAPISet(tu, memAddress(out_api));
    }

    // --- [ clang_disposeAPISet ] ---

    /** {@code void clang_disposeAPISet(CXAPISet api)} */
    public static void clang_disposeAPISet(@NativeType("CXAPISet") long api) {
        $.disposeAPISet(api);
    }

    // --- [ clang_getSymbolGraphForUSR ] ---

    /** {@code CXString clang_getSymbolGraphForUSR(char const * usr, CXAPISet api)} */
    public static void nclang_getSymbolGraphForUSR(long usr, long api, long __result) {
        $.getSymbolGraphForUSR((__size, _) -> MemorySegment.ofAddress(__result).reinterpret(__size), usr, api);
    }

    /** {@code CXString clang_getSymbolGraphForUSR(char const * usr, CXAPISet api)} */
    public static CXString clang_getSymbolGraphForUSR(@NativeType("char const *") ByteBuffer usr, @NativeType("CXAPISet") long api, CXString __result) {
        if (CHECKS) {
            checkNT1(usr);
        }
        nclang_getSymbolGraphForUSR(memAddress(usr), api, __result.address());
        return __result;
    }

    /** {@code CXString clang_getSymbolGraphForUSR(char const * usr, CXAPISet api)} */
    public static CXString clang_getSymbolGraphForUSR(@NativeType("char const *") CharSequence usr, @NativeType("CXAPISet") long api, CXString __result) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(usr, true);
            var usrEncoded = stack.getPointerAddress();
            nclang_getSymbolGraphForUSR(usrEncoded, api, __result.address());
            return __result;
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ clang_getSymbolGraphForCursor ] ---

    /** {@code CXString clang_getSymbolGraphForCursor(CXCursor cursor)} */
    public static void nclang_getSymbolGraphForCursor(long cursor, long __result) {
        $.getSymbolGraphForCursor((__size, _) -> MemorySegment.ofAddress(__result).reinterpret(__size), CXCursor.$.ofAddress(cursor));
    }

    /** {@code CXString clang_getSymbolGraphForCursor(CXCursor cursor)} */
    public static CXString clang_getSymbolGraphForCursor(CXCursor cursor, CXString __result) {
        nclang_getSymbolGraphForCursor(cursor.address(), __result.address());
        return __result;
    }

}