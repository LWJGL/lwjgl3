/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 */
package llvm.templates

import llvm.*
import org.lwjgl.generator.*

val LLVMObject = "LLVMObject".nativeClass(
    Module.LLVM,
    prefixConstant = "LLVM",
    prefixMethod = "LLVM",
    binding = LLVM_BINDING_DELEGATE
) {
    EnumConstant(
        "BinaryTypeArchive".enum("0"),
        "BinaryTypeMachOUniversalBinary".enum,
        "BinaryTypeCOFFImportFile".enum,
        "BinaryTypeIR".enum,
        "BinaryTypeWinRes".enum,
        "BinaryTypeCOFF".enum,
        "BinaryTypeELF32L".enum,
        "BinaryTypeELF32B".enum,
        "BinaryTypeELF64L".enum,
        "BinaryTypeELF64B".enum,
        "BinaryTypeMachO32L".enum,
        "BinaryTypeMachO32B".enum,
        "BinaryTypeMachO64L".enum,
        "BinaryTypeMachO64B".enum,
        "BinaryTypeWasm".enum,
        "BinaryTypeOffload".enum,
        "BinaryTypeDXcontainer".enum
    )

    LLVMBinaryRef(
        "CreateBinary",

        LLVMMemoryBufferRef("MemBuf"),
        nullable..LLVMContextRef("Context"),
        Check(1)..charUTF8.p.p("ErrorMessage")
    )

    void(
        "DisposeBinary",

        LLVMBinaryRef("BR")
    )

    LLVMMemoryBufferRef(
        "BinaryCopyMemoryBuffer",

        LLVMBinaryRef("BR")
    )

    LLVMBinaryType(
        "BinaryGetType",

        LLVMBinaryRef("BR")
    )

    LLVMBinaryRef(
        "MachOUniversalBinaryCopyObjectForArch",

        LLVMBinaryRef("BR"),
        charUTF8.const.p("Arch"),
        AutoSize("Arch")..size_t("ArchLen"),
        Check(1)..charUTF8.p.p("ErrorMessage")
    )

    LLVMSectionIteratorRef(
        "ObjectFileCopySectionIterator",

        LLVMBinaryRef("BR")
    )

    LLVMBool(
        "ObjectFileIsSectionIteratorAtEnd",

        LLVMBinaryRef("BR"),
        LLVMSectionIteratorRef("SI")
    )

    LLVMSymbolIteratorRef(
        "ObjectFileCopySymbolIterator",

        LLVMBinaryRef("BR")
    )

    LLVMBool(
        "ObjectFileIsSymbolIteratorAtEnd",

        LLVMBinaryRef("BR"),
        LLVMSymbolIteratorRef("SI")
    )

    void(
        "DisposeSectionIterator",

        LLVMSectionIteratorRef("SI")
    )

    void(
        "MoveToNextSection",

        LLVMSectionIteratorRef("SI")
    )

    void(
        "MoveToContainingSection",

        LLVMSectionIteratorRef("Sect"),
        LLVMSymbolIteratorRef("Sym")
    )

    void(
        "DisposeSymbolIterator",

        LLVMSymbolIteratorRef("SI")
    )

    void(
        "MoveToNextSymbol",

        LLVMSymbolIteratorRef("SI")
    )

    charUTF8.const.p(
        "GetSectionName",

        LLVMSectionIteratorRef("SI")
    )

    uint64_t(
        "GetSectionSize",

        LLVMSectionIteratorRef("SI")
    )

    charUTF8.const.p(
        "GetSectionContents",

        LLVMSectionIteratorRef("SI")
    )

    uint64_t(
        "GetSectionAddress",

        LLVMSectionIteratorRef("SI")
    )

    LLVMBool(
        "GetSectionContainsSymbol",

        LLVMSectionIteratorRef("SI"),
        LLVMSymbolIteratorRef("Sym")
    )

    LLVMRelocationIteratorRef(
        "GetRelocations",

        LLVMSectionIteratorRef("Section")
    )

    void(
        "DisposeRelocationIterator",

        LLVMRelocationIteratorRef("RI")
    )

    LLVMBool(
        "IsRelocationIteratorAtEnd",

        LLVMSectionIteratorRef("Section"),
        LLVMRelocationIteratorRef("RI")
    )

    void(
        "MoveToNextRelocation",

        LLVMRelocationIteratorRef("RI")
    )

    charUTF8.const.p(
        "GetSymbolName",

        LLVMSymbolIteratorRef("SI")
    )

    uint64_t(
        "GetSymbolAddress",

        LLVMSymbolIteratorRef("SI")
    )

    uint64_t(
        "GetSymbolSize",

        LLVMSymbolIteratorRef("SI")
    )

    uint64_t(
        "GetRelocationOffset",

        LLVMRelocationIteratorRef("RI")
    )

    LLVMSymbolIteratorRef(
        "GetRelocationSymbol",

        LLVMRelocationIteratorRef("RI")
    )

    uint64_t(
        "GetRelocationType",

        LLVMRelocationIteratorRef("RI")
    )

    charUTF8.const.p(
        "GetRelocationTypeName",

        LLVMRelocationIteratorRef("RI")
    )

    charUTF8.const.p(
        "GetRelocationValueString",

        LLVMRelocationIteratorRef("RI")
    )

    LLVMObjectFileRef(
        "CreateObjectFile",

        LLVMMemoryBufferRef("MemBuf")
    )

    void(
        "DisposeObjectFile",

        LLVMObjectFileRef("ObjectFile")
    )

    LLVMSectionIteratorRef(
        "GetSections",

        LLVMObjectFileRef("ObjectFile")
    )

    LLVMBool(
        "IsSectionIteratorAtEnd",

        LLVMObjectFileRef("ObjectFile"),
        LLVMSectionIteratorRef("SI")
    )

    LLVMSymbolIteratorRef(
        "GetSymbols",

        LLVMObjectFileRef("ObjectFile")
    )

    LLVMBool(
        "IsSymbolIteratorAtEnd",

        LLVMObjectFileRef("ObjectFile"),
        LLVMSymbolIteratorRef("SI")
    )
}