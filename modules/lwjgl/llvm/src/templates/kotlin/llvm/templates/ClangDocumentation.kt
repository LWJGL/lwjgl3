/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 */
package llvm.templates

import llvm.*
import org.lwjgl.generator.*

val ClangDocumentation = "ClangDocumentation".nativeClass(
    Module.LLVM,
    prefixConstant = "CX",
    prefixMethod = "clang_",
    binding = CLANG_BINDING_DELEGATE
) {
    nativeImport("clang-c/Documentation.h")

    CXCommentKind.values(
        "Comment_Null".."0",
        "Comment_Text",
        "Comment_InlineCommand",
        "Comment_HTMLStartTag",
        "Comment_HTMLEndTag",
        "Comment_Paragraph",
        "Comment_BlockCommand",
        "Comment_ParamCommand",
        "Comment_TParamCommand",
        "Comment_VerbatimBlockCommand",
        "Comment_VerbatimBlockLine",
        "Comment_VerbatimLine",
        "Comment_FullComment"
    )

    CXCommentInlineCommandRenderKind.values(
        "CommentInlineCommandRenderKind_Normal".."0",
        "CommentInlineCommandRenderKind_Bold",
        "CommentInlineCommandRenderKind_Monospaced",
        "CommentInlineCommandRenderKind_Emphasized",
        "CommentInlineCommandRenderKind_Anchor"
    )

    CXCommentParamPassDirection.values(
        "CommentParamPassDirection_In".."0",
        "CommentParamPassDirection_Out",
        "CommentParamPassDirection_InOut"
    )

    CXComment(
        "Cursor_getParsedComment",

        CXCursor("C")
    )

    CXCommentKind(
        "Comment_getKind",

        CXComment("Comment")
    )

    unsigned(
        "Comment_getNumChildren",

        CXComment("Comment")
    )

    CXComment(
        "Comment_getChild",

        CXComment("Comment"),
        unsigned("ChildIdx")
    )

    unsignedb(
        "Comment_isWhitespace",

        CXComment("Comment")
    )

    unsignedb(
        "InlineContentComment_hasTrailingNewline",

        CXComment("Comment")
    )

    CXString(
        "TextComment_getText",

        CXComment("Comment")
    )

    CXString(
        "InlineCommandComment_getCommandName",

        CXComment("Comment")
    )

    CXCommentInlineCommandRenderKind(
        "InlineCommandComment_getRenderKind",

        CXComment("Comment")
    )

    unsigned(
        "InlineCommandComment_getNumArgs",

        CXComment("Comment")
    )

    CXString(
        "InlineCommandComment_getArgText",

        CXComment("Comment"),
        unsigned("ArgIdx")
    )

    CXString(
        "HTMLTagComment_getTagName",

        CXComment("Comment")
    )

    unsignedb(
        "HTMLStartTagComment_isSelfClosing",

        CXComment("Comment")
    )

    unsigned(
        "HTMLStartTag_getNumAttrs",

        CXComment("Comment")
    )

    CXString(
        "HTMLStartTag_getAttrName",

        CXComment("Comment"),
        unsigned("AttrIdx")
    )

    CXString(
        "HTMLStartTag_getAttrValue",

        CXComment("Comment"),
        unsigned("AttrIdx")
    )

    CXString(
        "BlockCommandComment_getCommandName",

        CXComment("Comment")
    )

    unsigned(
        "BlockCommandComment_getNumArgs",

        CXComment("Comment")
    )

    CXString(
        "BlockCommandComment_getArgText",

        CXComment("Comment"),
        unsigned("ArgIdx")
    )

    CXComment(
        "BlockCommandComment_getParagraph",

        CXComment("Comment")
    )

    CXString(
        "ParamCommandComment_getParamName",

        CXComment("Comment")
    )

    unsignedb(
        "ParamCommandComment_isParamIndexValid",

        CXComment("Comment")
    )

    unsigned(
        "ParamCommandComment_getParamIndex",

        CXComment("Comment")
    )

    unsignedb(
        "ParamCommandComment_isDirectionExplicit",

        CXComment("Comment")
    )

    CXCommentParamPassDirection(
        "ParamCommandComment_getDirection",

        CXComment("Comment")
    )

    CXString(
        "TParamCommandComment_getParamName",

        CXComment("Comment")
    )

    unsignedb(
        "TParamCommandComment_isParamPositionValid",

        CXComment("Comment")
    )

    unsigned(
        "TParamCommandComment_getDepth",

        CXComment("Comment")
    )

    unsigned(
        "TParamCommandComment_getIndex",

        CXComment("Comment"),
        unsigned("Depth")
    )

    CXString(
        "VerbatimBlockLineComment_getText",

        CXComment("Comment")
    )

    CXString(
        "VerbatimLineComment_getText",

        CXComment("Comment")
    )

    CXString(
        "HTMLTagComment_getAsString",

        CXComment("Comment")
    )

    CXString(
        "FullComment_getAsHTML",

        CXComment("Comment")
    )

    CXString(
        "FullComment_getAsXML",

        CXComment("Comment")
    )

    CXErrorCode(
        "createAPISet",

        CXTranslationUnit("tu"),
        Check(1)..CXAPISet.p("out_api")
    )

    void(
        "disposeAPISet",

        CXAPISet("api")
    )

    CXString(
        "getSymbolGraphForUSR",

        charUTF8.const.p("usr"),
        CXAPISet("api")
    )

    CXString(
        "getSymbolGraphForCursor",

        CXCursor("cursor")
    )
}