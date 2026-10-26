/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 */
package core.macos.templates

import org.lwjgl.generator.*
import core.macos.*

val objc_runtime = "ObjCRuntime".nativeClass(
    Module.CORE_MACOS,
    nativeSubPath = "macos",
    binding = simpleBinding(Module.CORE_MACOS, "objc")
) {
    javaImport(
        "java.lang.foreign.Linker",
        "java.lang.invoke.MethodHandles",
        "org.lwjgl.system.ffm.FFMPointer",
        "static org.lwjgl.system.ffm.FFM.*"
    )
    nativeImport("<objc/objc-runtime.h>")

    LongConstant(
        "nil"..0L
    )


    ByteConstant(
        "YES".."1",
        "NO".."0"
    )

    CharConstant(
        "_C_ID"..'@',
        "_C_CLASS"..'#',
        "_C_SEL"..':',
        "_C_CHR"..'c',
        "_C_UCHR"..'C',
        "_C_SHT"..'s',
        "_C_USHT"..'S',
        "_C_INT"..'i',
        "_C_UINT"..'I',
        "_C_LNG"..'l',
        "_C_ULNG"..'L',
        "_C_LNG_LNG"..'q',
        "_C_ULNG_LNG"..'Q',
        "_C_FLT"..'f',
        "_C_DBL"..'d',
        "_C_BFLD"..'b',
        "_C_BOOL"..'B',
        "_C_VOID"..'v',
        "_C_UNDEF"..'?',
        "_C_PTR"..'^',
        "_C_CHARPTR"..'*',
        "_C_ATOM"..'%',
        "_C_ARY_B"..'[',
        "_C_ARY_E"..']',
        "_C_UNION_B"..'(',
        "_C_UNION_E"..')',
        "_C_STRUCT_B"..'{',
        "_C_STRUCT_E"..'}',
        "_C_VECTOR"..'!',
        "_C_CONST"..'r'
    )

    // Working with Instances

    id(
        "object_copy",

        nullable..id("obj"),
        size_t("size")
    )

    id(
        "object_dispose",

        nullable..id("obj")
    )

    Class(
        "object_getClass",

        nullable..id("obj")
    )

    Class(
        "object_setClass",

        nullable..id("obj"),
        Class("cls")
    )

    BOOL(
        "object_isClass",

        nullable..id("obj")
    )

    charUTF8.const.p(
        "object_getClassName",

        nullable..id("obj")
    )

    opaque_p(
        "object_getIndexedIvars",

        id("obj")
    )

    id(
        "object_getIvar",

        nullable..id("obj"),
        Ivar("ivar")
    )

    void(
        "object_setIvar",

        nullable..id("obj"),
        Ivar("ivar"),
        nullable..id("value")
    )

    void(
        "object_setIvarWithStrongDefault",

        nullable..id("obj"),
        Ivar("ivar"),
        nullable..id("value")
    )

    Ivar(
        "object_setInstanceVariable",

        nullable..id("obj"),
        charUTF8.const.p("name"),
        Unsafe..nullable..void.p("value")
    )

    Ivar(
        "object_setInstanceVariableWithStrongDefault",

        nullable..id("obj"),
        charUTF8.const.p("name"),
        Unsafe..nullable..void.p("value")
    )

    Ivar(
        "object_getInstanceVariable",

        nullable..id("obj"),
        charUTF8.const.p("name"),
        Check(1)..nullable..void.p.p("outValue")
    )

    // Obtaining Class Definitions

    Class(
        "objc_getClass",

        charUTF8.const.p("name")
    )

    Class(
        "objc_getMetaClass",

        charUTF8.const.p("name")
    )

    Class(
        "objc_lookUpClass",

        charUTF8.const.p("name")
    )

    Nonnull..Class(
        "objc_getRequiredClass",

        charUTF8.const.p("name")
    )

    int(
        "objc_getClassList",

        nullable..Class.p("buffer"),
        AutoSize("buffer")..int("bufferCount")
    )

    Class.p(
        "objc_copyClassList",

        AutoSizeResult..nullable..unsigned_int.p("outCount")
    )

    // Working with Classes

    Nonnull..charUTF8.const.p(
        "class_getName",

        nullable..Class("cls")
    )

    BOOL(
        "class_isMetaClass",

        nullable..Class("cls")
    )

    Class(
        "class_getSuperclass",

        nullable..Class("cls")
    )

    // class_setSuperclass

    int(
        "class_getVersion",

        nullable..Class("cls")
    )

    void(
        "class_setVersion",

        nullable..Class("cls"),
        int("version")
    )

    size_t(
        "class_getInstanceSize",

        nullable..Class("cls")
    )

    Ivar(
        "class_getInstanceVariable",

        nullable..Class("cls"),
        charUTF8.const.p("name")
    )

    Ivar(
        "class_getClassVariable",

        nullable..Class("cls"),
        charUTF8.const.p("name")
    )

    Ivar.p(
        "class_copyIvarList",

        nullable..Class("cls"),
        AutoSizeResult..nullable..unsigned_int.p("outCount")
    )

    Method(
        "class_getInstanceMethod",

        nullable..Class("cls"),
        SEL("name")
    )

    Method(
        "class_getClassMethod",

        nullable..Class("cls"),
        SEL("name")
    )

    IMP(
        "class_getMethodImplementation",

        nullable..Class("cls"),
        SEL("name")
    )

    // class_getMethodImplementation_stret

    BOOL(
        "class_respondsToSelector",

        nullable..Class("cls"),
        SEL("name")
    )

    Method.p(
        "class_copyMethodList",

        nullable..Class("cls"),
        AutoSizeResult..nullable..unsigned_int.p("outCount")
    )

    BOOL(
        "class_conformsToProtocol",

        nullable..Class("cls"),
        nullable..Protocol.p("protocol")
    )

    Protocol.p.p(
        "class_copyProtocolList",

        nullable..Class("cls"),
        AutoSizeResult..nullable..unsigned_int.p("outCount")
    )

    objc_property_t(
        "class_getProperty",

        nullable..Class("cls"),
        charUTF8.const.p("name")
    )

    objc_property_t.p(
        "class_copyPropertyList",

        nullable..Class("cls"),
        AutoSizeResult..nullable..unsigned_int.p("outCount")
    )

    uint8_tASCII.const.p(
        "class_getIvarLayout",

        nullable..Class("cls")
    )

    uint8_tASCII.const.p(
        "class_getWeakIvarLayout",

        nullable..Class("cls")
    )

    BOOL(
        "class_addMethod",

        nullable..Class("cls"),
        SEL("name"),
        IMP("imp"),
        nullable..charUTF8.const.p("types")
    )

    IMP(
        "class_replaceMethod",

        nullable..Class("cls"),
        SEL("name"),
        IMP("imp"),
        nullable..charUTF8.const.p("types")
    )

    BOOL(
        "class_addIvar",

        nullable..Class("cls"),
        charUTF8.const.p("name"),
        size_t("size"),
        uint8_t("alignment"),
        nullable..charUTF8.const.p("types")
    )

    BOOL(
        "class_addProtocol",

        nullable..Class("cls"),
        Protocol.p("protocol")
    )

    BOOL(
        "class_addProperty",

        nullable..Class("cls"),
        charUTF8.const.p("name"),
        nullable..objc_property_attribute_t.const.p("attributes"),
        AutoSize("attributes")..unsigned_int("attributeCount")
    )

    void(
        "class_replaceProperty",

        nullable..Class("cls"),
        charUTF8.const.p("name"),
        nullable..objc_property_attribute_t.const.p("attributes"),
        AutoSize("attributes")..unsigned_int("attributeCount")
    )

    void(
        "class_setIvarLayout",

        nullable..Class("cls"),
        nullable..uint8_tASCII.const.p("layout")
    )

    void(
        "class_setWeakIvarLayout",

        nullable..Class("cls"),
        nullable..uint8_tASCII.const.p("layout")
    )

    // Instantiating Classes

    id(
        "class_createInstance",

        nullable..Class("cls"),
        size_t("extraBytes")
    )

    id(
        "objc_constructInstance",

        nullable..Class("cls"),
        Check("class_getInstanceSize(cls)", debug = true)..nullable..void.p("bytes")
    )

    opaque_p(
        "objc_destructInstance",

        nullable..id("obj")
    )

    // Adding Classes

    Class(
        "objc_allocateClassPair",

        nullable..Class("superclass"),
        charUTF8.const.p("name"),
        size_t("extraBytes")
    )

    void(
        "objc_registerClassPair",

        Class("cls")
    )

    void(
        "objc_disposeClassPair",

        Class("cls")
    )

    // Working with Methods

    Nonnull..SEL(
        "method_getName",

        Method("m")
    )

    Nonnull..IMP(
        "method_getImplementation",

        Method("m")
    )

    charUTF8.const.p(
        "method_getTypeEncoding",

        Method("m")
    )

    unsigned_int(
        "method_getNumberOfArguments",

        Method("m")
    )

    Nonnull..charUTF8.p(
        "method_copyReturnType",

        Method("m")
    )

    Code(
        javaFinally = statement("            if ($RESULT != NULL) LibSystem.$.free($RESULT);")
    )..charUTF8.p(
        "method_copyArgumentType",

        Method("m"),
        unsigned_int("index")
    )

    void(
        "method_getReturnType",

        Method("m"),
        ReturnParam..charUTF8.p("dst"),
        AutoSize("dst")..size_t("dst_len")
    )

    void(
        "method_getArgumentType",

        Method("m"),
        unsigned_int("index"),
        ReturnParam..nullable..charUTF8.p("dst"),
        AutoSize("dst")..size_t("dst_len")
    )

    Nonnull..objc_method_description.p(
        "method_getDescription",

        Method("m")
    )

    Nonnull..IMP(
        "method_setImplementation",

        Method("m"),
        IMP("imp")
    )

    void(
        "method_exchangeImplementations",

        Method("m1"),
        Method("m2")
    )

    // Working with Instance Variables

    charUTF8.const.p(
        "ivar_getName",

        Ivar("v")
    )

    charUTF8.const.p(
        "ivar_getTypeEncoding",

        Ivar("v")
    )

    ptrdiff_t(
        "ivar_getOffset",

        Ivar("v")
    )

    // Working with Properties

    Nonnull..charUTF8.const.p(
        "property_getName",

        objc_property_t("property")
    )

    charUTF8.const.p(
        "property_getAttributes",

        objc_property_t("property")
    )

    objc_property_attribute_t.p(
        "property_copyAttributeList",

        objc_property_t("property"),
        AutoSizeResult..nullable..unsigned_int.p("outCount")
    )

    Code(
        javaFinally = statement("            if ($RESULT != NULL) LibSystem.$.free($RESULT);")
    )..charUTF8.p(
        "property_copyAttributeValue",

        objc_property_t("property"),
        charUTF8.const.p("attributeName")
    )

    // Working with Protocols

    Protocol.p(
        "objc_getProtocol",

        charUTF8.const.p("name")
    )

    Protocol.p.p(
        "objc_copyProtocolList",

        AutoSizeResult..nullable..unsigned_int.p("outCount")
    )

    BOOL(
        "protocol_conformsToProtocol",

        nullable..Protocol.p("proto"),
        nullable..Protocol.p("other")
    )

    BOOL(
        "protocol_isEqual",

        nullable..Protocol.p("proto"),
        nullable..Protocol.p("other")
    )

    Nonnull..charUTF8.const.p(
        "protocol_getName",

        Protocol.p("p")
    )

    objc_method_description(
        "protocol_getMethodDescription",

        Protocol.p("p"),
        SEL("aSel"),
        BOOL("isRequiredMethod"),
        BOOL("isInstanceMethod")
    )

    objc_method_description.p(
        "protocol_copyMethodDescriptionList",

        Protocol.p("p"),
        BOOL("isRequiredMethod"),
        BOOL("isInstanceMethod"),
        AutoSizeResult..nullable..unsigned_int.p("outCount")
    )

    objc_property_t(
        "protocol_getProperty",

        Protocol.p("proto"),
        charUTF8.const.p("name"),
        BOOL("isRequiredProperty"),
        BOOL("isInstanceProperty")
    )

    objc_property_t.p(
        "protocol_copyPropertyList",

        Protocol.p("proto"),
        AutoSizeResult..nullable..unsigned_int.p("outCount")
    )

    objc_property_t.p(
        "protocol_copyPropertyList2",

        Protocol.p("proto"),
        AutoSizeResult..nullable..unsigned_int.p("outCount"),
        BOOL("isRequiredProperty"),
        BOOL("isInstanceProperty")
    )

    Protocol.p.p(
        "protocol_copyProtocolList",

        Protocol.p("proto"),
        AutoSizeResult..nullable..unsigned_int.p("outCount")
    )

    Protocol.p(
        "objc_allocateProtocol",

        charUTF8.const.p("name")
    )

    void(
        "objc_registerProtocol",

        Protocol.p("proto")
    )

    void(
        "protocol_addMethodDescription",

        Protocol.p("proto"),
        SEL("name"),
        nullable..charUTF8.const.p("types"),
        BOOL("isRequiredMethod"),
        BOOL("isInstanceMethod")
    )

    void(
        "protocol_addProtocol",

        Protocol.p("proto"),
        Protocol.p("addition")
    )

    void(
        "protocol_addProperty",

        Protocol.p("proto"),
        charUTF8.const.p("name"),
        nullable..objc_property_attribute_t.const.p("attributes"),
        AutoSize("attributes")..unsigned_int("attributeCount"),
        BOOL("isRequiredProperty"),
        BOOL("isInstanceProperty")
    )

    // Working with Libraries

    Nonnull..charUTF8.const.p.p(
        "objc_copyImageNames",

        AutoSizeResult..nullable..unsigned_int.p("outCount")
    )

    charUTF8.const.p(
        "class_getImageName",

        nullable..Class("cls")
    )

    charUTF8.const.p.p(
        "objc_copyClassNamesForImage",

        charUTF8.const.p("image"),
        AutoSizeResult..nullable..unsigned_int.p("outCount")
    )

    // Working with Selectors

    charUTF8.const.p(
        "sel_getName",

        SEL("sel")
    )

    SEL(
        "sel_getUid",

        charUTF8.const.p("str")
    )

    SEL(
        "sel_registerName",

        charUTF8.const.p("str")
    )

    BOOL(
        "sel_isEqual",

        SEL("lhs"),
        SEL("rhs")
    )

    // Objective-C Language Features

    void(
        "objc_enumerationMutation",

        id("obj")
    )

    void(
        "objc_setEnumerationMutationHandler",

        nullable..EnumerationMutationHandler("handler")
    )

    void(
        "objc_setForwardHandler",

        opaque_p("fwd"),
        opaque_p("fwd_stret")
    )

    Nonnull..IMP(
        "imp_implementationWithBlock",

        id("block")
    )

    id(
        "imp_getBlock",

        IMP("anImp")
    )

    BOOL(
        "imp_removeBlock",

        IMP("anImp")
    )

    id(
        "objc_loadWeak",

        Check(1)..id.p("location")
    )

    id(
        "objc_storeWeak",

        Check(1)..id.p("location"),
        nullable..id("obj")
    )

    // Associative References

    IntConstant(
        "OBJC_ASSOCIATION_ASSIGN".."0",
        "OBJC_ASSOCIATION_RETAIN_NONATOMIC".."1",
        "OBJC_ASSOCIATION_COPY_NONATOMIC".."3",
        "OBJC_ASSOCIATION_RETAIN".."01401",
        "OBJC_ASSOCIATION_COPY".."01403"
    )

    void(
        "objc_setAssociatedObject",

        id("object"),
        opaque_const_p("key"),
        nullable..id("value"),
        objc_AssociationPolicy("policy")
    )

    id(
        "objc_getAssociatedObject",

        id("object"),
        opaque_const_p("key")
    )

    void(
        "objc_removeAssociatedObjects",

        id("object")
    )

    // Hooks for Swift

    void(
        "objc_setHook_getImageName",

        objc_hook_getImageName("newValue"),
        Check(1)..objc_hook_getImageName.p("outOldValue")
    )

    void(
        "objc_setHook_getClass",

        objc_hook_getClass("newValue"),
        Check(1)..objc_hook_getClass.p("outOldValue")
    )

    void(
        "objc_addLoadImageFunc",

        objc_func_loadImage("func")
    )

    void(
        "objc_setHook_lazyClassNamer",

        objc_hook_lazyClassNamer("newValue"),
        Check(1)..objc_hook_lazyClassNamer.p("oldOutValue")
    )

    customMethod("""
    /** Frees the strings that the Objective-C runtime allocates with {@code malloc}. */
    private interface LibSystem {
        LibSystem $ = ffmGenerate(
            LibSystem.class,
            ffmConfigBuilder(MethodHandles.lookup())
                .withSymbolLookup(Linker.nativeLinker().defaultLookup())
                .build()
        );

        void free(@FFMPointer long ptr);
    }""")
}