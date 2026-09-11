/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.system.macosx;

import org.jspecify.annotations.*;

import java.lang.foreign.*;
import java.lang.invoke.*;
import java.nio.*;

import org.lwjgl.*;
import org.lwjgl.system.*;
import org.lwjgl.system.Struct;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.APIUtil.*;
import static org.lwjgl.system.Checks.*;
import static org.lwjgl.system.MemoryStack.*;
import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

public class ObjCRuntime {

    static final class LazyInit {
        static final FFMConfig BINDER_CONFIG = ffmConfigBuilder(MethodHandles.lookup()).build();
    }

    private static final SharedLibrary OBJC = Library.loadNative(ObjCRuntime.class, "org.lwjgl", "objc");

    static final FFMConfig LIBRARY_CONFIG = apiGetFFMConfig(OBJC, LazyInit.BINDER_CONFIG);

    public static final Binding $ = ffmGenerate(Binding.class, LIBRARY_CONFIG);

    public interface Binding {
        @FFMPointer long object_copy(@FFMNullable @FFMPointer long obj, long size);
        @FFMPointer long object_dispose(@FFMNullable @FFMPointer long obj);
        @FFMPointer long object_getClass(@FFMNullable @FFMPointer long obj);
        @FFMPointer long object_setClass(@FFMNullable @FFMPointer long obj, @FFMPointer long cls);
        boolean object_isClass(@FFMNullable @FFMPointer long obj);
        @FFMPointer long object_getClassName(@FFMNullable @FFMPointer long obj);
        @FFMPointer long object_getIndexedIvars(@FFMPointer long obj);
        @FFMPointer long object_getIvar(@FFMNullable @FFMPointer long obj, @FFMPointer long ivar);
        void object_setIvar(@FFMNullable @FFMPointer long obj, @FFMPointer long ivar, @FFMNullable @FFMPointer long value);
        void object_setIvarWithStrongDefault(@FFMNullable @FFMPointer long obj, @FFMPointer long ivar, @FFMNullable @FFMPointer long value);
        @FFMPointer long object_setInstanceVariable(@FFMNullable @FFMPointer long obj, @FFMPointer long name, @FFMNullable @FFMPointer long value);
        @FFMPointer long object_setInstanceVariableWithStrongDefault(@FFMNullable @FFMPointer long obj, @FFMPointer long name, @FFMNullable @FFMPointer long value);
        @FFMPointer long object_getInstanceVariable(@FFMNullable @FFMPointer long obj, @FFMPointer long name, @FFMNullable @FFMPointer long outValue);
        @FFMPointer long objc_getClass(@FFMPointer long name);
        @FFMPointer long objc_getMetaClass(@FFMPointer long name);
        @FFMPointer long objc_lookUpClass(@FFMPointer long name);
        @FFMPointer long objc_getRequiredClass(@FFMPointer long name);
        int objc_getClassList(@FFMNullable @FFMPointer long buffer, int bufferCount);
        @FFMPointer long objc_copyClassList(@FFMNullable @FFMPointer long outCount);
        @FFMPointer long class_getName(@FFMNullable @FFMPointer long cls);
        boolean class_isMetaClass(@FFMNullable @FFMPointer long cls);
        @FFMPointer long class_getSuperclass(@FFMNullable @FFMPointer long cls);
        int class_getVersion(@FFMNullable @FFMPointer long cls);
        void class_setVersion(@FFMNullable @FFMPointer long cls, int version);
        long class_getInstanceSize(@FFMNullable @FFMPointer long cls);
        @FFMPointer long class_getInstanceVariable(@FFMNullable @FFMPointer long cls, @FFMPointer long name);
        @FFMPointer long class_getClassVariable(@FFMNullable @FFMPointer long cls, @FFMPointer long name);
        @FFMPointer long class_copyIvarList(@FFMNullable @FFMPointer long cls, @FFMNullable @FFMPointer long outCount);
        @FFMPointer long class_getInstanceMethod(@FFMNullable @FFMPointer long cls, @FFMPointer long name);
        @FFMPointer long class_getClassMethod(@FFMNullable @FFMPointer long cls, @FFMPointer long name);
        @FFMPointer long class_getMethodImplementation(@FFMNullable @FFMPointer long cls, @FFMPointer long name);
        boolean class_respondsToSelector(@FFMNullable @FFMPointer long cls, @FFMPointer long name);
        @FFMPointer long class_copyMethodList(@FFMNullable @FFMPointer long cls, @FFMNullable @FFMPointer long outCount);
        boolean class_conformsToProtocol(@FFMNullable @FFMPointer long cls, @FFMNullable @FFMPointer long protocol);
        @FFMPointer long class_copyProtocolList(@FFMNullable @FFMPointer long cls, @FFMNullable @FFMPointer long outCount);
        @FFMPointer long class_getProperty(@FFMNullable @FFMPointer long cls, @FFMPointer long name);
        @FFMPointer long class_copyPropertyList(@FFMNullable @FFMPointer long cls, @FFMNullable @FFMPointer long outCount);
        @FFMPointer long class_getIvarLayout(@FFMNullable @FFMPointer long cls);
        @FFMPointer long class_getWeakIvarLayout(@FFMNullable @FFMPointer long cls);
        boolean class_addMethod(@FFMNullable @FFMPointer long cls, @FFMPointer long name, @FFMPointer long imp, @FFMNullable @FFMPointer long types);
        @FFMPointer long class_replaceMethod(@FFMNullable @FFMPointer long cls, @FFMPointer long name, @FFMPointer long imp, @FFMNullable @FFMPointer long types);
        boolean class_addIvar(@FFMNullable @FFMPointer long cls, @FFMPointer long name, long size, @FFMUnsigned byte alignment, @FFMNullable @FFMPointer long types);
        boolean class_addProtocol(@FFMNullable @FFMPointer long cls, @FFMPointer long protocol);
        boolean class_addProperty(@FFMNullable @FFMPointer long cls, @FFMPointer long name, @FFMNullable @FFMPointer long attributes, @FFMUnsigned int attributeCount);
        void class_replaceProperty(@FFMNullable @FFMPointer long cls, @FFMPointer long name, @FFMNullable @FFMPointer long attributes, @FFMUnsigned int attributeCount);
        void class_setIvarLayout(@FFMNullable @FFMPointer long cls, @FFMNullable @FFMPointer long layout);
        void class_setWeakIvarLayout(@FFMNullable @FFMPointer long cls, @FFMNullable @FFMPointer long layout);
        @FFMPointer long class_createInstance(@FFMNullable @FFMPointer long cls, long extraBytes);
        @FFMPointer long objc_constructInstance(@FFMNullable @FFMPointer long cls, @FFMNullable @FFMPointer long bytes);
        @FFMPointer long objc_destructInstance(@FFMNullable @FFMPointer long obj);
        @FFMPointer long objc_allocateClassPair(@FFMNullable @FFMPointer long superclass, @FFMPointer long name, long extraBytes);
        void objc_registerClassPair(@FFMPointer long cls);
        void objc_disposeClassPair(@FFMPointer long cls);
        @FFMPointer long method_getName(@FFMPointer long m);
        @FFMPointer long method_getImplementation(@FFMPointer long m);
        @FFMPointer long method_getTypeEncoding(@FFMPointer long m);
        int method_getNumberOfArguments(@FFMPointer long m);
        @FFMPointer long method_copyReturnType(@FFMPointer long m);
        @FFMPointer long method_copyArgumentType(@FFMPointer long m, @FFMUnsigned int index);
        void method_getReturnType(@FFMPointer long m, @FFMPointer long dst, long dst_len);
        void method_getArgumentType(@FFMPointer long m, @FFMUnsigned int index, @FFMNullable @FFMPointer long dst, long dst_len);
        @FFMPointer long method_getDescription(@FFMPointer long m);
        @FFMPointer long method_setImplementation(@FFMPointer long m, @FFMPointer long imp);
        void method_exchangeImplementations(@FFMPointer long m1, @FFMPointer long m2);
        @FFMPointer long ivar_getName(@FFMPointer long v);
        @FFMPointer long ivar_getTypeEncoding(@FFMPointer long v);
        long ivar_getOffset(@FFMPointer long v);
        @FFMPointer long property_getName(@FFMPointer long property);
        @FFMPointer long property_getAttributes(@FFMPointer long property);
        @FFMPointer long property_copyAttributeList(@FFMPointer long property, @FFMNullable @FFMPointer long outCount);
        @FFMPointer long property_copyAttributeValue(@FFMPointer long property, @FFMPointer long attributeName);
        @FFMPointer long objc_getProtocol(@FFMPointer long name);
        @FFMPointer long objc_copyProtocolList(@FFMNullable @FFMPointer long outCount);
        boolean protocol_conformsToProtocol(@FFMNullable @FFMPointer long proto, @FFMNullable @FFMPointer long other);
        boolean protocol_isEqual(@FFMNullable @FFMPointer long proto, @FFMNullable @FFMPointer long other);
        @FFMPointer long protocol_getName(@FFMPointer long p);
        @FFMByValue ObjCMethodDescription.FFM protocol_getMethodDescription(SegmentAllocator __allocator, @FFMPointer long p, @FFMPointer long aSel, boolean isRequiredMethod, boolean isInstanceMethod);
        @FFMPointer long protocol_copyMethodDescriptionList(@FFMPointer long p, boolean isRequiredMethod, boolean isInstanceMethod, @FFMNullable @FFMPointer long outCount);
        @FFMPointer long protocol_getProperty(@FFMPointer long proto, @FFMPointer long name, boolean isRequiredProperty, boolean isInstanceProperty);
        @FFMPointer long protocol_copyPropertyList(@FFMPointer long proto, @FFMNullable @FFMPointer long outCount);
        @FFMPointer long protocol_copyPropertyList2(@FFMPointer long proto, @FFMNullable @FFMPointer long outCount, boolean isRequiredProperty, boolean isInstanceProperty);
        @FFMPointer long protocol_copyProtocolList(@FFMPointer long proto, @FFMNullable @FFMPointer long outCount);
        @FFMPointer long objc_allocateProtocol(@FFMPointer long name);
        void objc_registerProtocol(@FFMPointer long proto);
        void protocol_addMethodDescription(@FFMPointer long proto, @FFMPointer long name, @FFMNullable @FFMPointer long types, boolean isRequiredMethod, boolean isInstanceMethod);
        void protocol_addProtocol(@FFMPointer long proto, @FFMPointer long addition);
        void protocol_addProperty(@FFMPointer long proto, @FFMPointer long name, @FFMNullable @FFMPointer long attributes, @FFMUnsigned int attributeCount, boolean isRequiredProperty, boolean isInstanceProperty);
        @FFMPointer long objc_copyImageNames(@FFMNullable @FFMPointer long outCount);
        @FFMPointer long class_getImageName(@FFMNullable @FFMPointer long cls);
        @FFMPointer long objc_copyClassNamesForImage(@FFMPointer long image, @FFMNullable @FFMPointer long outCount);
        @FFMPointer long sel_getName(@FFMPointer long sel);
        @FFMPointer long sel_getUid(@FFMPointer long str);
        @FFMPointer long sel_registerName(@FFMPointer long str);
        boolean sel_isEqual(@FFMPointer long lhs, @FFMPointer long rhs);
        void objc_enumerationMutation(@FFMPointer long obj);
        void objc_setEnumerationMutationHandler(@FFMNullable @FFMPointer long handler);
        void objc_setForwardHandler(@FFMPointer long fwd, @FFMPointer long fwd_stret);
        @FFMPointer long imp_implementationWithBlock(@FFMPointer long block);
        @FFMPointer long imp_getBlock(@FFMPointer long anImp);
        boolean imp_removeBlock(@FFMPointer long anImp);
        @FFMPointer long objc_loadWeak(@FFMPointer long location);
        @FFMPointer long objc_storeWeak(@FFMPointer long location, @FFMNullable @FFMPointer long obj);
        void objc_setAssociatedObject(@FFMPointer long object, @FFMPointer long key, @FFMNullable @FFMPointer long value, long policy);
        @FFMPointer long objc_getAssociatedObject(@FFMPointer long object, @FFMPointer long key);
        void objc_removeAssociatedObjects(@FFMPointer long object);
        void objc_setHook_getImageName(@FFMPointer long newValue, @FFMPointer long outOldValue);
        void objc_setHook_getClass(@FFMPointer long newValue, @FFMPointer long outOldValue);
        void objc_addLoadImageFunc(@FFMPointer long func);
        void objc_setHook_lazyClassNamer(@FFMPointer long newValue, @FFMPointer long oldOutValue);
    }

    /** Returns the objc {@link SharedLibrary}. */
    public static SharedLibrary getLibrary() {
        return OBJC;
    }

    public static final long nil = 0x0L;

    public static final byte
        YES = 1,
        NO  = 0;

    public static final char
        _C_ID       = '@',
        _C_CLASS    = '#',
        _C_SEL      = ':',
        _C_CHR      = 'c',
        _C_UCHR     = 'C',
        _C_SHT      = 's',
        _C_USHT     = 'S',
        _C_INT      = 'i',
        _C_UINT     = 'I',
        _C_LNG      = 'l',
        _C_ULNG     = 'L',
        _C_LNG_LNG  = 'q',
        _C_ULNG_LNG = 'Q',
        _C_FLT      = 'f',
        _C_DBL      = 'd',
        _C_BFLD     = 'b',
        _C_BOOL     = 'B',
        _C_VOID     = 'v',
        _C_UNDEF    = '?',
        _C_PTR      = '^',
        _C_CHARPTR  = '*',
        _C_ATOM     = '%',
        _C_ARY_B    = '[',
        _C_ARY_E    = ']',
        _C_UNION_B  = '(',
        _C_UNION_E  = ')',
        _C_STRUCT_B = '{',
        _C_STRUCT_E = '}',
        _C_VECTOR   = '!',
        _C_CONST    = 'r';

    public static final int
        OBJC_ASSOCIATION_ASSIGN           = 0,
        OBJC_ASSOCIATION_RETAIN_NONATOMIC = 1,
        OBJC_ASSOCIATION_COPY_NONATOMIC   = 3,
        OBJC_ASSOCIATION_RETAIN           = 01401,
        OBJC_ASSOCIATION_COPY             = 01403;

    protected ObjCRuntime() {
        throw new UnsupportedOperationException();
    }

    // --- [ object_copy ] ---

    /** {@code id object_copy(id obj, size_t size)} */
    public static @NativeType("id") long object_copy(@NativeType("id") long obj, @NativeType("size_t") long size) {
        return $.object_copy(obj, size);
    }

    // --- [ object_dispose ] ---

    /** {@code id object_dispose(id obj)} */
    public static @NativeType("id") long object_dispose(@NativeType("id") long obj) {
        return $.object_dispose(obj);
    }

    // --- [ object_getClass ] ---

    /** {@code Class object_getClass(id obj)} */
    public static @NativeType("Class") long object_getClass(@NativeType("id") long obj) {
        return $.object_getClass(obj);
    }

    // --- [ object_setClass ] ---

    /** {@code Class object_setClass(id obj, Class cls)} */
    public static @NativeType("Class") long object_setClass(@NativeType("id") long obj, @NativeType("Class") long cls) {
        return $.object_setClass(obj, cls);
    }

    // --- [ object_isClass ] ---

    /** {@code BOOL object_isClass(id obj)} */
    public static @NativeType("BOOL") boolean object_isClass(@NativeType("id") long obj) {
        return $.object_isClass(obj);
    }

    // --- [ object_getClassName ] ---

    /** {@code char const * object_getClassName(id obj)} */
    public static @Nullable @NativeType("char const *") String object_getClassName(@NativeType("id") long obj) {
        var __result = $.object_getClassName(obj);
        return memUTF8Safe(__result);
    }

    // --- [ object_getIndexedIvars ] ---

    /** {@code void * object_getIndexedIvars(id obj)} */
    public static @NativeType("void *") long object_getIndexedIvars(@NativeType("id") long obj) {
        return $.object_getIndexedIvars(obj);
    }

    // --- [ object_getIvar ] ---

    /** {@code id object_getIvar(id obj, Ivar ivar)} */
    public static @NativeType("id") long object_getIvar(@NativeType("id") long obj, @NativeType("Ivar") long ivar) {
        return $.object_getIvar(obj, ivar);
    }

    // --- [ object_setIvar ] ---

    /** {@code void object_setIvar(id obj, Ivar ivar, id value)} */
    public static void object_setIvar(@NativeType("id") long obj, @NativeType("Ivar") long ivar, @NativeType("id") long value) {
        $.object_setIvar(obj, ivar, value);
    }

    // --- [ object_setIvarWithStrongDefault ] ---

    /** {@code void object_setIvarWithStrongDefault(id obj, Ivar ivar, id value)} */
    public static void object_setIvarWithStrongDefault(@NativeType("id") long obj, @NativeType("Ivar") long ivar, @NativeType("id") long value) {
        $.object_setIvarWithStrongDefault(obj, ivar, value);
    }

    // --- [ object_setInstanceVariable ] ---

    /** {@code Ivar object_setInstanceVariable(id obj, char const * name, void * value)} */
    public static @NativeType("Ivar") long object_setInstanceVariable(@NativeType("id") long obj, @NativeType("char const *") ByteBuffer name, @Nullable @NativeType("void *") ByteBuffer value) {
        if (CHECKS) {
            checkNT1(name);
        }
        return $.object_setInstanceVariable(obj, memAddress(name), memAddressSafe(value));
    }

    /** {@code Ivar object_setInstanceVariable(id obj, char const * name, void * value)} */
    public static @NativeType("Ivar") long object_setInstanceVariable(@NativeType("id") long obj, @NativeType("char const *") CharSequence name, @Nullable @NativeType("void *") ByteBuffer value) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(name, true);
            var nameEncoded = stack.getPointerAddress();
            return $.object_setInstanceVariable(obj, nameEncoded, memAddressSafe(value));
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ object_setInstanceVariableWithStrongDefault ] ---

    /** {@code Ivar object_setInstanceVariableWithStrongDefault(id obj, char const * name, void * value)} */
    public static @NativeType("Ivar") long object_setInstanceVariableWithStrongDefault(@NativeType("id") long obj, @NativeType("char const *") ByteBuffer name, @Nullable @NativeType("void *") ByteBuffer value) {
        if (CHECKS) {
            checkNT1(name);
        }
        return $.object_setInstanceVariableWithStrongDefault(obj, memAddress(name), memAddressSafe(value));
    }

    /** {@code Ivar object_setInstanceVariableWithStrongDefault(id obj, char const * name, void * value)} */
    public static @NativeType("Ivar") long object_setInstanceVariableWithStrongDefault(@NativeType("id") long obj, @NativeType("char const *") CharSequence name, @Nullable @NativeType("void *") ByteBuffer value) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(name, true);
            var nameEncoded = stack.getPointerAddress();
            return $.object_setInstanceVariableWithStrongDefault(obj, nameEncoded, memAddressSafe(value));
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ object_getInstanceVariable ] ---

    /** {@code Ivar object_getInstanceVariable(id obj, char const * name, void ** outValue)} */
    public static @NativeType("Ivar") long object_getInstanceVariable(@NativeType("id") long obj, @NativeType("char const *") ByteBuffer name, @Nullable @NativeType("void **") PointerBuffer outValue) {
        if (CHECKS) {
            checkNT1(name);
            checkSafe(outValue, 1);
        }
        return $.object_getInstanceVariable(obj, memAddress(name), memAddressSafe(outValue));
    }

    /** {@code Ivar object_getInstanceVariable(id obj, char const * name, void ** outValue)} */
    public static @NativeType("Ivar") long object_getInstanceVariable(@NativeType("id") long obj, @NativeType("char const *") CharSequence name, @Nullable @NativeType("void **") PointerBuffer outValue) {
        if (CHECKS) {
            checkSafe(outValue, 1);
        }
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(name, true);
            var nameEncoded = stack.getPointerAddress();
            return $.object_getInstanceVariable(obj, nameEncoded, memAddressSafe(outValue));
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ objc_getClass ] ---

    /** {@code Class objc_getClass(char const * name)} */
    public static @NativeType("Class") long objc_getClass(@NativeType("char const *") ByteBuffer name) {
        if (CHECKS) {
            checkNT1(name);
        }
        return $.objc_getClass(memAddress(name));
    }

    /** {@code Class objc_getClass(char const * name)} */
    public static @NativeType("Class") long objc_getClass(@NativeType("char const *") CharSequence name) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(name, true);
            var nameEncoded = stack.getPointerAddress();
            return $.objc_getClass(nameEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ objc_getMetaClass ] ---

    /** {@code Class objc_getMetaClass(char const * name)} */
    public static @NativeType("Class") long objc_getMetaClass(@NativeType("char const *") ByteBuffer name) {
        if (CHECKS) {
            checkNT1(name);
        }
        return $.objc_getMetaClass(memAddress(name));
    }

    /** {@code Class objc_getMetaClass(char const * name)} */
    public static @NativeType("Class") long objc_getMetaClass(@NativeType("char const *") CharSequence name) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(name, true);
            var nameEncoded = stack.getPointerAddress();
            return $.objc_getMetaClass(nameEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ objc_lookUpClass ] ---

    /** {@code Class objc_lookUpClass(char const * name)} */
    public static @NativeType("Class") long objc_lookUpClass(@NativeType("char const *") ByteBuffer name) {
        if (CHECKS) {
            checkNT1(name);
        }
        return $.objc_lookUpClass(memAddress(name));
    }

    /** {@code Class objc_lookUpClass(char const * name)} */
    public static @NativeType("Class") long objc_lookUpClass(@NativeType("char const *") CharSequence name) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(name, true);
            var nameEncoded = stack.getPointerAddress();
            return $.objc_lookUpClass(nameEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ objc_getRequiredClass ] ---

    /** {@code Class objc_getRequiredClass(char const * name)} */
    public static @NativeType("Class") long objc_getRequiredClass(@NativeType("char const *") ByteBuffer name) {
        if (CHECKS) {
            checkNT1(name);
        }
        return $.objc_getRequiredClass(memAddress(name));
    }

    /** {@code Class objc_getRequiredClass(char const * name)} */
    public static @NativeType("Class") long objc_getRequiredClass(@NativeType("char const *") CharSequence name) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(name, true);
            var nameEncoded = stack.getPointerAddress();
            return $.objc_getRequiredClass(nameEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ objc_getClassList ] ---

    /** {@code int objc_getClassList(Class * buffer, int bufferCount)} */
    public static int objc_getClassList(@Nullable @NativeType("Class *") PointerBuffer buffer) {
        return $.objc_getClassList(memAddressSafe(buffer), remainingSafe(buffer));
    }

    // --- [ objc_copyClassList ] ---

    /** {@code Class * objc_copyClassList(unsigned int * outCount)} */
    public static @Nullable @NativeType("Class *") PointerBuffer objc_copyClassList() {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        var outCount = stack.callocInt(1);
        try {
            var __result = $.objc_copyClassList(memAddress(outCount));
            return memPointerBufferSafe(__result, outCount.get(0));
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ class_getName ] ---

    /** {@code char const * class_getName(Class cls)} */
    public static @NativeType("char const *") String class_getName(@NativeType("Class") long cls) {
        var __result = $.class_getName(cls);
        return memUTF8(__result);
    }

    // --- [ class_isMetaClass ] ---

    /** {@code BOOL class_isMetaClass(Class cls)} */
    public static @NativeType("BOOL") boolean class_isMetaClass(@NativeType("Class") long cls) {
        return $.class_isMetaClass(cls);
    }

    // --- [ class_getSuperclass ] ---

    /** {@code Class class_getSuperclass(Class cls)} */
    public static @NativeType("Class") long class_getSuperclass(@NativeType("Class") long cls) {
        return $.class_getSuperclass(cls);
    }

    // --- [ class_getVersion ] ---

    /** {@code int class_getVersion(Class cls)} */
    public static int class_getVersion(@NativeType("Class") long cls) {
        return $.class_getVersion(cls);
    }

    // --- [ class_setVersion ] ---

    /** {@code void class_setVersion(Class cls, int version)} */
    public static void class_setVersion(@NativeType("Class") long cls, int version) {
        $.class_setVersion(cls, version);
    }

    // --- [ class_getInstanceSize ] ---

    /** {@code size_t class_getInstanceSize(Class cls)} */
    public static @NativeType("size_t") long class_getInstanceSize(@NativeType("Class") long cls) {
        return $.class_getInstanceSize(cls);
    }

    // --- [ class_getInstanceVariable ] ---

    /** {@code Ivar class_getInstanceVariable(Class cls, char const * name)} */
    public static @NativeType("Ivar") long class_getInstanceVariable(@NativeType("Class") long cls, @NativeType("char const *") ByteBuffer name) {
        if (CHECKS) {
            checkNT1(name);
        }
        return $.class_getInstanceVariable(cls, memAddress(name));
    }

    /** {@code Ivar class_getInstanceVariable(Class cls, char const * name)} */
    public static @NativeType("Ivar") long class_getInstanceVariable(@NativeType("Class") long cls, @NativeType("char const *") CharSequence name) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(name, true);
            var nameEncoded = stack.getPointerAddress();
            return $.class_getInstanceVariable(cls, nameEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ class_getClassVariable ] ---

    /** {@code Ivar class_getClassVariable(Class cls, char const * name)} */
    public static @NativeType("Ivar") long class_getClassVariable(@NativeType("Class") long cls, @NativeType("char const *") ByteBuffer name) {
        if (CHECKS) {
            checkNT1(name);
        }
        return $.class_getClassVariable(cls, memAddress(name));
    }

    /** {@code Ivar class_getClassVariable(Class cls, char const * name)} */
    public static @NativeType("Ivar") long class_getClassVariable(@NativeType("Class") long cls, @NativeType("char const *") CharSequence name) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(name, true);
            var nameEncoded = stack.getPointerAddress();
            return $.class_getClassVariable(cls, nameEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ class_copyIvarList ] ---

    /** {@code Ivar * class_copyIvarList(Class cls, unsigned int * outCount)} */
    public static @Nullable @NativeType("Ivar *") PointerBuffer class_copyIvarList(@NativeType("Class") long cls) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        var outCount = stack.callocInt(1);
        try {
            var __result = $.class_copyIvarList(cls, memAddress(outCount));
            return memPointerBufferSafe(__result, outCount.get(0));
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ class_getInstanceMethod ] ---

    /** {@code Method class_getInstanceMethod(Class cls, SEL name)} */
    public static @NativeType("Method") long class_getInstanceMethod(@NativeType("Class") long cls, @NativeType("SEL") long name) {
        return $.class_getInstanceMethod(cls, name);
    }

    // --- [ class_getClassMethod ] ---

    /** {@code Method class_getClassMethod(Class cls, SEL name)} */
    public static @NativeType("Method") long class_getClassMethod(@NativeType("Class") long cls, @NativeType("SEL") long name) {
        return $.class_getClassMethod(cls, name);
    }

    // --- [ class_getMethodImplementation ] ---

    /** {@code IMP class_getMethodImplementation(Class cls, SEL name)} */
    public static @NativeType("IMP") long class_getMethodImplementation(@NativeType("Class") long cls, @NativeType("SEL") long name) {
        return $.class_getMethodImplementation(cls, name);
    }

    // --- [ class_respondsToSelector ] ---

    /** {@code BOOL class_respondsToSelector(Class cls, SEL name)} */
    public static @NativeType("BOOL") boolean class_respondsToSelector(@NativeType("Class") long cls, @NativeType("SEL") long name) {
        return $.class_respondsToSelector(cls, name);
    }

    // --- [ class_copyMethodList ] ---

    /** {@code Method * class_copyMethodList(Class cls, unsigned int * outCount)} */
    public static @Nullable @NativeType("Method *") PointerBuffer class_copyMethodList(@NativeType("Class") long cls) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        var outCount = stack.callocInt(1);
        try {
            var __result = $.class_copyMethodList(cls, memAddress(outCount));
            return memPointerBufferSafe(__result, outCount.get(0));
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ class_conformsToProtocol ] ---

    /** {@code BOOL class_conformsToProtocol(Class cls, Protocol * protocol)} */
    public static @NativeType("BOOL") boolean class_conformsToProtocol(@NativeType("Class") long cls, @NativeType("Protocol *") long protocol) {
        return $.class_conformsToProtocol(cls, protocol);
    }

    // --- [ class_copyProtocolList ] ---

    /** {@code Protocol ** class_copyProtocolList(Class cls, unsigned int * outCount)} */
    public static @Nullable @NativeType("Protocol **") PointerBuffer class_copyProtocolList(@NativeType("Class") long cls) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        var outCount = stack.callocInt(1);
        try {
            var __result = $.class_copyProtocolList(cls, memAddress(outCount));
            return memPointerBufferSafe(__result, outCount.get(0));
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ class_getProperty ] ---

    /** {@code objc_property_t class_getProperty(Class cls, char const * name)} */
    public static @NativeType("objc_property_t") long class_getProperty(@NativeType("Class") long cls, @NativeType("char const *") ByteBuffer name) {
        if (CHECKS) {
            checkNT1(name);
        }
        return $.class_getProperty(cls, memAddress(name));
    }

    /** {@code objc_property_t class_getProperty(Class cls, char const * name)} */
    public static @NativeType("objc_property_t") long class_getProperty(@NativeType("Class") long cls, @NativeType("char const *") CharSequence name) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(name, true);
            var nameEncoded = stack.getPointerAddress();
            return $.class_getProperty(cls, nameEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ class_copyPropertyList ] ---

    /** {@code objc_property_t * class_copyPropertyList(Class cls, unsigned int * outCount)} */
    public static @Nullable @NativeType("objc_property_t *") PointerBuffer class_copyPropertyList(@NativeType("Class") long cls) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        var outCount = stack.callocInt(1);
        try {
            var __result = $.class_copyPropertyList(cls, memAddress(outCount));
            return memPointerBufferSafe(__result, outCount.get(0));
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ class_getIvarLayout ] ---

    /** {@code uint8_t const * class_getIvarLayout(Class cls)} */
    public static @Nullable @NativeType("uint8_t const *") String class_getIvarLayout(@NativeType("Class") long cls) {
        var __result = $.class_getIvarLayout(cls);
        return memASCIISafe(__result);
    }

    // --- [ class_getWeakIvarLayout ] ---

    /** {@code uint8_t const * class_getWeakIvarLayout(Class cls)} */
    public static @Nullable @NativeType("uint8_t const *") String class_getWeakIvarLayout(@NativeType("Class") long cls) {
        var __result = $.class_getWeakIvarLayout(cls);
        return memASCIISafe(__result);
    }

    // --- [ class_addMethod ] ---

    /** {@code BOOL class_addMethod(Class cls, SEL name, IMP imp, char const * types)} */
    public static @NativeType("BOOL") boolean class_addMethod(@NativeType("Class") long cls, @NativeType("SEL") long name, @NativeType("IMP") long imp, @Nullable @NativeType("char const *") ByteBuffer types) {
        if (CHECKS) {
            checkNT1Safe(types);
        }
        return $.class_addMethod(cls, name, imp, memAddressSafe(types));
    }

    /** {@code BOOL class_addMethod(Class cls, SEL name, IMP imp, char const * types)} */
    public static @NativeType("BOOL") boolean class_addMethod(@NativeType("Class") long cls, @NativeType("SEL") long name, @NativeType("IMP") long imp, @Nullable @NativeType("char const *") CharSequence types) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8Safe(types, true);
            var typesEncoded = types == null ? NULL : stack.getPointerAddress();
            return $.class_addMethod(cls, name, imp, typesEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ class_replaceMethod ] ---

    /** {@code IMP class_replaceMethod(Class cls, SEL name, IMP imp, char const * types)} */
    public static @NativeType("IMP") long class_replaceMethod(@NativeType("Class") long cls, @NativeType("SEL") long name, @NativeType("IMP") long imp, @Nullable @NativeType("char const *") ByteBuffer types) {
        if (CHECKS) {
            checkNT1Safe(types);
        }
        return $.class_replaceMethod(cls, name, imp, memAddressSafe(types));
    }

    /** {@code IMP class_replaceMethod(Class cls, SEL name, IMP imp, char const * types)} */
    public static @NativeType("IMP") long class_replaceMethod(@NativeType("Class") long cls, @NativeType("SEL") long name, @NativeType("IMP") long imp, @Nullable @NativeType("char const *") CharSequence types) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8Safe(types, true);
            var typesEncoded = types == null ? NULL : stack.getPointerAddress();
            return $.class_replaceMethod(cls, name, imp, typesEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ class_addIvar ] ---

    /** {@code BOOL class_addIvar(Class cls, char const * name, size_t size, uint8_t alignment, char const * types)} */
    public static @NativeType("BOOL") boolean class_addIvar(@NativeType("Class") long cls, @NativeType("char const *") ByteBuffer name, @NativeType("size_t") long size, @NativeType("uint8_t") byte alignment, @Nullable @NativeType("char const *") ByteBuffer types) {
        if (CHECKS) {
            checkNT1(name);
            checkNT1Safe(types);
        }
        return $.class_addIvar(cls, memAddress(name), size, alignment, memAddressSafe(types));
    }

    /** {@code BOOL class_addIvar(Class cls, char const * name, size_t size, uint8_t alignment, char const * types)} */
    public static @NativeType("BOOL") boolean class_addIvar(@NativeType("Class") long cls, @NativeType("char const *") CharSequence name, @NativeType("size_t") long size, @NativeType("uint8_t") byte alignment, @Nullable @NativeType("char const *") CharSequence types) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(name, true);
            var nameEncoded = stack.getPointerAddress();
            stack.nUTF8Safe(types, true);
            var typesEncoded = types == null ? NULL : stack.getPointerAddress();
            return $.class_addIvar(cls, nameEncoded, size, alignment, typesEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ class_addProtocol ] ---

    /** {@code BOOL class_addProtocol(Class cls, Protocol * protocol)} */
    public static @NativeType("BOOL") boolean class_addProtocol(@NativeType("Class") long cls, @NativeType("Protocol *") long protocol) {
        return $.class_addProtocol(cls, protocol);
    }

    // --- [ class_addProperty ] ---

    /** {@code BOOL class_addProperty(Class cls, char const * name, objc_property_attribute_t const * attributes, unsigned int attributeCount)} */
    public static boolean nclass_addProperty(long cls, long name, long attributes, int attributeCount) {
        if (CHECKS) {
            if (attributes != NULL) {
                Struct.validate(attributes, attributeCount, ObjCPropertyAttribute.SIZEOF, ObjCPropertyAttribute::validate);
            }
        }
        return $.class_addProperty(cls, name, attributes, attributeCount);
    }

    /** {@code BOOL class_addProperty(Class cls, char const * name, objc_property_attribute_t const * attributes, unsigned int attributeCount)} */
    public static @NativeType("BOOL") boolean class_addProperty(@NativeType("Class") long cls, @NativeType("char const *") ByteBuffer name, @NativeType("objc_property_attribute_t const *") ObjCPropertyAttribute.@Nullable Buffer attributes) {
        if (CHECKS) {
            checkNT1(name);
        }
        return nclass_addProperty(cls, memAddress(name), memAddressSafe(attributes), remainingSafe(attributes));
    }

    /** {@code BOOL class_addProperty(Class cls, char const * name, objc_property_attribute_t const * attributes, unsigned int attributeCount)} */
    public static @NativeType("BOOL") boolean class_addProperty(@NativeType("Class") long cls, @NativeType("char const *") CharSequence name, @NativeType("objc_property_attribute_t const *") ObjCPropertyAttribute.@Nullable Buffer attributes) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(name, true);
            var nameEncoded = stack.getPointerAddress();
            return nclass_addProperty(cls, nameEncoded, memAddressSafe(attributes), remainingSafe(attributes));
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ class_replaceProperty ] ---

    /** {@code void class_replaceProperty(Class cls, char const * name, objc_property_attribute_t const * attributes, unsigned int attributeCount)} */
    public static void nclass_replaceProperty(long cls, long name, long attributes, int attributeCount) {
        if (CHECKS) {
            if (attributes != NULL) {
                Struct.validate(attributes, attributeCount, ObjCPropertyAttribute.SIZEOF, ObjCPropertyAttribute::validate);
            }
        }
        $.class_replaceProperty(cls, name, attributes, attributeCount);
    }

    /** {@code void class_replaceProperty(Class cls, char const * name, objc_property_attribute_t const * attributes, unsigned int attributeCount)} */
    public static void class_replaceProperty(@NativeType("Class") long cls, @NativeType("char const *") ByteBuffer name, @NativeType("objc_property_attribute_t const *") ObjCPropertyAttribute.@Nullable Buffer attributes) {
        if (CHECKS) {
            checkNT1(name);
        }
        nclass_replaceProperty(cls, memAddress(name), memAddressSafe(attributes), remainingSafe(attributes));
    }

    /** {@code void class_replaceProperty(Class cls, char const * name, objc_property_attribute_t const * attributes, unsigned int attributeCount)} */
    public static void class_replaceProperty(@NativeType("Class") long cls, @NativeType("char const *") CharSequence name, @NativeType("objc_property_attribute_t const *") ObjCPropertyAttribute.@Nullable Buffer attributes) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(name, true);
            var nameEncoded = stack.getPointerAddress();
            nclass_replaceProperty(cls, nameEncoded, memAddressSafe(attributes), remainingSafe(attributes));
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ class_setIvarLayout ] ---

    /** {@code void class_setIvarLayout(Class cls, uint8_t const * layout)} */
    public static void class_setIvarLayout(@NativeType("Class") long cls, @Nullable @NativeType("uint8_t const *") ByteBuffer layout) {
        if (CHECKS) {
            checkNT1Safe(layout);
        }
        $.class_setIvarLayout(cls, memAddressSafe(layout));
    }

    /** {@code void class_setIvarLayout(Class cls, uint8_t const * layout)} */
    public static void class_setIvarLayout(@NativeType("Class") long cls, @Nullable @NativeType("uint8_t const *") CharSequence layout) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nASCIISafe(layout, true);
            var layoutEncoded = layout == null ? NULL : stack.getPointerAddress();
            $.class_setIvarLayout(cls, layoutEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ class_setWeakIvarLayout ] ---

    /** {@code void class_setWeakIvarLayout(Class cls, uint8_t const * layout)} */
    public static void class_setWeakIvarLayout(@NativeType("Class") long cls, @Nullable @NativeType("uint8_t const *") ByteBuffer layout) {
        if (CHECKS) {
            checkNT1Safe(layout);
        }
        $.class_setWeakIvarLayout(cls, memAddressSafe(layout));
    }

    /** {@code void class_setWeakIvarLayout(Class cls, uint8_t const * layout)} */
    public static void class_setWeakIvarLayout(@NativeType("Class") long cls, @Nullable @NativeType("uint8_t const *") CharSequence layout) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nASCIISafe(layout, true);
            var layoutEncoded = layout == null ? NULL : stack.getPointerAddress();
            $.class_setWeakIvarLayout(cls, layoutEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ class_createInstance ] ---

    /** {@code id class_createInstance(Class cls, size_t extraBytes)} */
    public static @NativeType("id") long class_createInstance(@NativeType("Class") long cls, @NativeType("size_t") long extraBytes) {
        return $.class_createInstance(cls, extraBytes);
    }

    // --- [ objc_constructInstance ] ---

    /** {@code id objc_constructInstance(Class cls, void * bytes)} */
    public static @NativeType("id") long objc_constructInstance(@NativeType("Class") long cls, @Nullable @NativeType("void *") ByteBuffer bytes) {
        if (CHECKS) {
            if (DEBUG) {
                checkSafe(bytes, class_getInstanceSize(cls));
            }
        }
        return $.objc_constructInstance(cls, memAddressSafe(bytes));
    }

    // --- [ objc_destructInstance ] ---

    /** {@code void * objc_destructInstance(id obj)} */
    public static @NativeType("void *") long objc_destructInstance(@NativeType("id") long obj) {
        return $.objc_destructInstance(obj);
    }

    // --- [ objc_allocateClassPair ] ---

    /** {@code Class objc_allocateClassPair(Class superclass, char const * name, size_t extraBytes)} */
    public static @NativeType("Class") long objc_allocateClassPair(@NativeType("Class") long superclass, @NativeType("char const *") ByteBuffer name, @NativeType("size_t") long extraBytes) {
        if (CHECKS) {
            checkNT1(name);
        }
        return $.objc_allocateClassPair(superclass, memAddress(name), extraBytes);
    }

    /** {@code Class objc_allocateClassPair(Class superclass, char const * name, size_t extraBytes)} */
    public static @NativeType("Class") long objc_allocateClassPair(@NativeType("Class") long superclass, @NativeType("char const *") CharSequence name, @NativeType("size_t") long extraBytes) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(name, true);
            var nameEncoded = stack.getPointerAddress();
            return $.objc_allocateClassPair(superclass, nameEncoded, extraBytes);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ objc_registerClassPair ] ---

    /** {@code void objc_registerClassPair(Class cls)} */
    public static void objc_registerClassPair(@NativeType("Class") long cls) {
        $.objc_registerClassPair(cls);
    }

    // --- [ objc_disposeClassPair ] ---

    /** {@code void objc_disposeClassPair(Class cls)} */
    public static void objc_disposeClassPair(@NativeType("Class") long cls) {
        $.objc_disposeClassPair(cls);
    }

    // --- [ method_getName ] ---

    /** {@code SEL method_getName(Method m)} */
    public static @NativeType("SEL") long method_getName(@NativeType("Method") long m) {
        return $.method_getName(m);
    }

    // --- [ method_getImplementation ] ---

    /** {@code IMP method_getImplementation(Method m)} */
    public static @NativeType("IMP") long method_getImplementation(@NativeType("Method") long m) {
        return $.method_getImplementation(m);
    }

    // --- [ method_getTypeEncoding ] ---

    /** {@code char const * method_getTypeEncoding(Method m)} */
    public static @Nullable @NativeType("char const *") String method_getTypeEncoding(@NativeType("Method") long m) {
        var __result = $.method_getTypeEncoding(m);
        return memUTF8Safe(__result);
    }

    // --- [ method_getNumberOfArguments ] ---

    /** {@code unsigned int method_getNumberOfArguments(Method m)} */
    public static @NativeType("unsigned int") int method_getNumberOfArguments(@NativeType("Method") long m) {
        return $.method_getNumberOfArguments(m);
    }

    // --- [ method_copyReturnType ] ---

    /** {@code char * method_copyReturnType(Method m)} */
    public static @NativeType("char *") String method_copyReturnType(@NativeType("Method") long m) {
        var __result = $.method_copyReturnType(m);
        return memUTF8(__result);
    }

    // --- [ method_copyArgumentType ] ---

    /** {@code char * method_copyArgumentType(Method m, unsigned int index)} */
    public static @Nullable @NativeType("char *") String method_copyArgumentType(@NativeType("Method") long m, @NativeType("unsigned int") int index) {
        var __result = NULL;
        try {
            __result = $.method_copyArgumentType(m, index);
            return memUTF8Safe(__result);
        } finally {
            if (__result != NULL) LibSystem.$.free(__result);
        }
    }

    // --- [ method_getReturnType ] ---

    /** {@code void method_getReturnType(Method m, char * dst, size_t dst_len)} */
    public static void method_getReturnType(@NativeType("Method") long m, @NativeType("char *") ByteBuffer dst) {
        $.method_getReturnType(m, memAddress(dst), (long)dst.remaining());
    }

    /** {@code void method_getReturnType(Method m, char * dst, size_t dst_len)} */
    public static @NativeType("void") String method_getReturnType(@NativeType("Method") long m, @NativeType("size_t") long dst_len) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            var dst = stack.malloc((int)dst_len);
            $.method_getReturnType(m, memAddress(dst), dst_len);
            return memUTF8(memByteBufferNT1(memAddress(dst), (int)dst_len));
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ method_getArgumentType ] ---

    /** {@code void method_getArgumentType(Method m, unsigned int index, char * dst, size_t dst_len)} */
    public static void method_getArgumentType(@NativeType("Method") long m, @NativeType("unsigned int") int index, @Nullable @NativeType("char *") ByteBuffer dst) {
        $.method_getArgumentType(m, index, memAddressSafe(dst), (long)remainingSafe(dst));
    }

    /** {@code void method_getArgumentType(Method m, unsigned int index, char * dst, size_t dst_len)} */
    public static @NativeType("void") String method_getArgumentType(@NativeType("Method") long m, @NativeType("unsigned int") int index, @NativeType("size_t") long dst_len) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            var dst = stack.malloc((int)dst_len);
            $.method_getArgumentType(m, index, memAddress(dst), dst_len);
            return memUTF8(memByteBufferNT1(memAddress(dst), (int)dst_len));
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ method_getDescription ] ---

    /** {@code struct objc_method_description * method_getDescription(Method m)} */
    public static @NativeType("struct objc_method_description *") ObjCMethodDescription method_getDescription(@NativeType("Method") long m) {
        var __result = $.method_getDescription(m);
        return ObjCMethodDescription.create(__result);
    }

    // --- [ method_setImplementation ] ---

    /** {@code IMP method_setImplementation(Method m, IMP imp)} */
    public static @NativeType("IMP") long method_setImplementation(@NativeType("Method") long m, @NativeType("IMP") long imp) {
        return $.method_setImplementation(m, imp);
    }

    // --- [ method_exchangeImplementations ] ---

    /** {@code void method_exchangeImplementations(Method m1, Method m2)} */
    public static void method_exchangeImplementations(@NativeType("Method") long m1, @NativeType("Method") long m2) {
        $.method_exchangeImplementations(m1, m2);
    }

    // --- [ ivar_getName ] ---

    /** {@code char const * ivar_getName(Ivar v)} */
    public static @Nullable @NativeType("char const *") String ivar_getName(@NativeType("Ivar") long v) {
        var __result = $.ivar_getName(v);
        return memUTF8Safe(__result);
    }

    // --- [ ivar_getTypeEncoding ] ---

    /** {@code char const * ivar_getTypeEncoding(Ivar v)} */
    public static @Nullable @NativeType("char const *") String ivar_getTypeEncoding(@NativeType("Ivar") long v) {
        var __result = $.ivar_getTypeEncoding(v);
        return memUTF8Safe(__result);
    }

    // --- [ ivar_getOffset ] ---

    /** {@code ptrdiff_t ivar_getOffset(Ivar v)} */
    public static @NativeType("ptrdiff_t") long ivar_getOffset(@NativeType("Ivar") long v) {
        return $.ivar_getOffset(v);
    }

    // --- [ property_getName ] ---

    /** {@code char const * property_getName(objc_property_t property)} */
    public static @NativeType("char const *") String property_getName(@NativeType("objc_property_t") long property) {
        var __result = $.property_getName(property);
        return memUTF8(__result);
    }

    // --- [ property_getAttributes ] ---

    /** {@code char const * property_getAttributes(objc_property_t property)} */
    public static @Nullable @NativeType("char const *") String property_getAttributes(@NativeType("objc_property_t") long property) {
        var __result = $.property_getAttributes(property);
        return memUTF8Safe(__result);
    }

    // --- [ property_copyAttributeList ] ---

    /** {@code objc_property_attribute_t * property_copyAttributeList(objc_property_t property, unsigned int * outCount)} */
    public static @NativeType("objc_property_attribute_t *") ObjCPropertyAttribute.@Nullable Buffer property_copyAttributeList(@NativeType("objc_property_t") long property) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        var outCount = stack.callocInt(1);
        try {
            var __result = $.property_copyAttributeList(property, memAddress(outCount));
            return ObjCPropertyAttribute.createSafe(__result, outCount.get(0));
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ property_copyAttributeValue ] ---

    /** {@code char * property_copyAttributeValue(objc_property_t property, char const * attributeName)} */
    public static @Nullable @NativeType("char *") String property_copyAttributeValue(@NativeType("objc_property_t") long property, @NativeType("char const *") ByteBuffer attributeName) {
        if (CHECKS) {
            checkNT1(attributeName);
        }
        var __result = NULL;
        try {
            __result = $.property_copyAttributeValue(property, memAddress(attributeName));
            return memUTF8Safe(__result);
        } finally {
            if (__result != NULL) LibSystem.$.free(__result);
        }
    }

    /** {@code char * property_copyAttributeValue(objc_property_t property, char const * attributeName)} */
    public static @Nullable @NativeType("char *") String property_copyAttributeValue(@NativeType("objc_property_t") long property, @NativeType("char const *") CharSequence attributeName) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        var __result = NULL;
        try {
            stack.nUTF8(attributeName, true);
            var attributeNameEncoded = stack.getPointerAddress();
            __result = $.property_copyAttributeValue(property, attributeNameEncoded);
            return memUTF8Safe(__result);
        } finally {
            if (__result != NULL) LibSystem.$.free(__result);
            stack.setPointer(stackPointer);
        }
    }

    // --- [ objc_getProtocol ] ---

    /** {@code Protocol * objc_getProtocol(char const * name)} */
    public static @NativeType("Protocol *") long objc_getProtocol(@NativeType("char const *") ByteBuffer name) {
        if (CHECKS) {
            checkNT1(name);
        }
        return $.objc_getProtocol(memAddress(name));
    }

    /** {@code Protocol * objc_getProtocol(char const * name)} */
    public static @NativeType("Protocol *") long objc_getProtocol(@NativeType("char const *") CharSequence name) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(name, true);
            var nameEncoded = stack.getPointerAddress();
            return $.objc_getProtocol(nameEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ objc_copyProtocolList ] ---

    /** {@code Protocol ** objc_copyProtocolList(unsigned int * outCount)} */
    public static @Nullable @NativeType("Protocol **") PointerBuffer objc_copyProtocolList() {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        var outCount = stack.callocInt(1);
        try {
            var __result = $.objc_copyProtocolList(memAddress(outCount));
            return memPointerBufferSafe(__result, outCount.get(0));
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ protocol_conformsToProtocol ] ---

    /** {@code BOOL protocol_conformsToProtocol(Protocol * proto, Protocol * other)} */
    public static @NativeType("BOOL") boolean protocol_conformsToProtocol(@NativeType("Protocol *") long proto, @NativeType("Protocol *") long other) {
        return $.protocol_conformsToProtocol(proto, other);
    }

    // --- [ protocol_isEqual ] ---

    /** {@code BOOL protocol_isEqual(Protocol * proto, Protocol * other)} */
    public static @NativeType("BOOL") boolean protocol_isEqual(@NativeType("Protocol *") long proto, @NativeType("Protocol *") long other) {
        return $.protocol_isEqual(proto, other);
    }

    // --- [ protocol_getName ] ---

    /** {@code char const * protocol_getName(Protocol * p)} */
    public static @NativeType("char const *") String protocol_getName(@NativeType("Protocol *") long p) {
        var __result = $.protocol_getName(p);
        return memUTF8(__result);
    }

    // --- [ protocol_getMethodDescription ] ---

    /** {@code struct objc_method_description protocol_getMethodDescription(Protocol * p, SEL aSel, BOOL isRequiredMethod, BOOL isInstanceMethod)} */
    public static void nprotocol_getMethodDescription(long p, long aSel, boolean isRequiredMethod, boolean isInstanceMethod, long __result) {
        $.protocol_getMethodDescription((__size, _) -> MemorySegment.ofAddress(__result).reinterpret(__size), p, aSel, isRequiredMethod, isInstanceMethod);
    }

    /** {@code struct objc_method_description protocol_getMethodDescription(Protocol * p, SEL aSel, BOOL isRequiredMethod, BOOL isInstanceMethod)} */
    public static @NativeType("struct objc_method_description") ObjCMethodDescription protocol_getMethodDescription(@NativeType("Protocol *") long p, @NativeType("SEL") long aSel, @NativeType("BOOL") boolean isRequiredMethod, @NativeType("BOOL") boolean isInstanceMethod, @NativeType("struct objc_method_description") ObjCMethodDescription __result) {
        nprotocol_getMethodDescription(p, aSel, isRequiredMethod, isInstanceMethod, __result.address());
        return __result;
    }

    // --- [ protocol_copyMethodDescriptionList ] ---

    /** {@code struct objc_method_description * protocol_copyMethodDescriptionList(Protocol * p, BOOL isRequiredMethod, BOOL isInstanceMethod, unsigned int * outCount)} */
    public static @NativeType("struct objc_method_description *") ObjCMethodDescription.@Nullable Buffer protocol_copyMethodDescriptionList(@NativeType("Protocol *") long p, @NativeType("BOOL") boolean isRequiredMethod, @NativeType("BOOL") boolean isInstanceMethod) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        var outCount = stack.callocInt(1);
        try {
            var __result = $.protocol_copyMethodDescriptionList(p, isRequiredMethod, isInstanceMethod, memAddress(outCount));
            return ObjCMethodDescription.createSafe(__result, outCount.get(0));
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ protocol_getProperty ] ---

    /** {@code objc_property_t protocol_getProperty(Protocol * proto, char const * name, BOOL isRequiredProperty, BOOL isInstanceProperty)} */
    public static @NativeType("objc_property_t") long protocol_getProperty(@NativeType("Protocol *") long proto, @NativeType("char const *") ByteBuffer name, @NativeType("BOOL") boolean isRequiredProperty, @NativeType("BOOL") boolean isInstanceProperty) {
        if (CHECKS) {
            checkNT1(name);
        }
        return $.protocol_getProperty(proto, memAddress(name), isRequiredProperty, isInstanceProperty);
    }

    /** {@code objc_property_t protocol_getProperty(Protocol * proto, char const * name, BOOL isRequiredProperty, BOOL isInstanceProperty)} */
    public static @NativeType("objc_property_t") long protocol_getProperty(@NativeType("Protocol *") long proto, @NativeType("char const *") CharSequence name, @NativeType("BOOL") boolean isRequiredProperty, @NativeType("BOOL") boolean isInstanceProperty) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(name, true);
            var nameEncoded = stack.getPointerAddress();
            return $.protocol_getProperty(proto, nameEncoded, isRequiredProperty, isInstanceProperty);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ protocol_copyPropertyList ] ---

    /** {@code objc_property_t * protocol_copyPropertyList(Protocol * proto, unsigned int * outCount)} */
    public static @Nullable @NativeType("objc_property_t *") PointerBuffer protocol_copyPropertyList(@NativeType("Protocol *") long proto) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        var outCount = stack.callocInt(1);
        try {
            var __result = $.protocol_copyPropertyList(proto, memAddress(outCount));
            return memPointerBufferSafe(__result, outCount.get(0));
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ protocol_copyPropertyList2 ] ---

    /** {@code objc_property_t * protocol_copyPropertyList2(Protocol * proto, unsigned int * outCount, BOOL isRequiredProperty, BOOL isInstanceProperty)} */
    public static @Nullable @NativeType("objc_property_t *") PointerBuffer protocol_copyPropertyList2(@NativeType("Protocol *") long proto, @NativeType("BOOL") boolean isRequiredProperty, @NativeType("BOOL") boolean isInstanceProperty) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        var outCount = stack.callocInt(1);
        try {
            var __result = $.protocol_copyPropertyList2(proto, memAddress(outCount), isRequiredProperty, isInstanceProperty);
            return memPointerBufferSafe(__result, outCount.get(0));
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ protocol_copyProtocolList ] ---

    /** {@code Protocol ** protocol_copyProtocolList(Protocol * proto, unsigned int * outCount)} */
    public static @Nullable @NativeType("Protocol **") PointerBuffer protocol_copyProtocolList(@NativeType("Protocol *") long proto) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        var outCount = stack.callocInt(1);
        try {
            var __result = $.protocol_copyProtocolList(proto, memAddress(outCount));
            return memPointerBufferSafe(__result, outCount.get(0));
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ objc_allocateProtocol ] ---

    /** {@code Protocol * objc_allocateProtocol(char const * name)} */
    public static @NativeType("Protocol *") long objc_allocateProtocol(@NativeType("char const *") ByteBuffer name) {
        if (CHECKS) {
            checkNT1(name);
        }
        return $.objc_allocateProtocol(memAddress(name));
    }

    /** {@code Protocol * objc_allocateProtocol(char const * name)} */
    public static @NativeType("Protocol *") long objc_allocateProtocol(@NativeType("char const *") CharSequence name) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(name, true);
            var nameEncoded = stack.getPointerAddress();
            return $.objc_allocateProtocol(nameEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ objc_registerProtocol ] ---

    /** {@code void objc_registerProtocol(Protocol * proto)} */
    public static void objc_registerProtocol(@NativeType("Protocol *") long proto) {
        $.objc_registerProtocol(proto);
    }

    // --- [ protocol_addMethodDescription ] ---

    /** {@code void protocol_addMethodDescription(Protocol * proto, SEL name, char const * types, BOOL isRequiredMethod, BOOL isInstanceMethod)} */
    public static void protocol_addMethodDescription(@NativeType("Protocol *") long proto, @NativeType("SEL") long name, @Nullable @NativeType("char const *") ByteBuffer types, @NativeType("BOOL") boolean isRequiredMethod, @NativeType("BOOL") boolean isInstanceMethod) {
        if (CHECKS) {
            checkNT1Safe(types);
        }
        $.protocol_addMethodDescription(proto, name, memAddressSafe(types), isRequiredMethod, isInstanceMethod);
    }

    /** {@code void protocol_addMethodDescription(Protocol * proto, SEL name, char const * types, BOOL isRequiredMethod, BOOL isInstanceMethod)} */
    public static void protocol_addMethodDescription(@NativeType("Protocol *") long proto, @NativeType("SEL") long name, @Nullable @NativeType("char const *") CharSequence types, @NativeType("BOOL") boolean isRequiredMethod, @NativeType("BOOL") boolean isInstanceMethod) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8Safe(types, true);
            var typesEncoded = types == null ? NULL : stack.getPointerAddress();
            $.protocol_addMethodDescription(proto, name, typesEncoded, isRequiredMethod, isInstanceMethod);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ protocol_addProtocol ] ---

    /** {@code void protocol_addProtocol(Protocol * proto, Protocol * addition)} */
    public static void protocol_addProtocol(@NativeType("Protocol *") long proto, @NativeType("Protocol *") long addition) {
        $.protocol_addProtocol(proto, addition);
    }

    // --- [ protocol_addProperty ] ---

    /** {@code void protocol_addProperty(Protocol * proto, char const * name, objc_property_attribute_t const * attributes, unsigned int attributeCount, BOOL isRequiredProperty, BOOL isInstanceProperty)} */
    public static void nprotocol_addProperty(long proto, long name, long attributes, int attributeCount, boolean isRequiredProperty, boolean isInstanceProperty) {
        if (CHECKS) {
            if (attributes != NULL) {
                Struct.validate(attributes, attributeCount, ObjCPropertyAttribute.SIZEOF, ObjCPropertyAttribute::validate);
            }
        }
        $.protocol_addProperty(proto, name, attributes, attributeCount, isRequiredProperty, isInstanceProperty);
    }

    /** {@code void protocol_addProperty(Protocol * proto, char const * name, objc_property_attribute_t const * attributes, unsigned int attributeCount, BOOL isRequiredProperty, BOOL isInstanceProperty)} */
    public static void protocol_addProperty(@NativeType("Protocol *") long proto, @NativeType("char const *") ByteBuffer name, @NativeType("objc_property_attribute_t const *") ObjCPropertyAttribute.@Nullable Buffer attributes, @NativeType("BOOL") boolean isRequiredProperty, @NativeType("BOOL") boolean isInstanceProperty) {
        if (CHECKS) {
            checkNT1(name);
        }
        nprotocol_addProperty(proto, memAddress(name), memAddressSafe(attributes), remainingSafe(attributes), isRequiredProperty, isInstanceProperty);
    }

    /** {@code void protocol_addProperty(Protocol * proto, char const * name, objc_property_attribute_t const * attributes, unsigned int attributeCount, BOOL isRequiredProperty, BOOL isInstanceProperty)} */
    public static void protocol_addProperty(@NativeType("Protocol *") long proto, @NativeType("char const *") CharSequence name, @NativeType("objc_property_attribute_t const *") ObjCPropertyAttribute.@Nullable Buffer attributes, @NativeType("BOOL") boolean isRequiredProperty, @NativeType("BOOL") boolean isInstanceProperty) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(name, true);
            var nameEncoded = stack.getPointerAddress();
            nprotocol_addProperty(proto, nameEncoded, memAddressSafe(attributes), remainingSafe(attributes), isRequiredProperty, isInstanceProperty);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ objc_copyImageNames ] ---

    /** {@code char const ** objc_copyImageNames(unsigned int * outCount)} */
    public static @NativeType("char const **") PointerBuffer objc_copyImageNames() {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        var outCount = stack.callocInt(1);
        try {
            var __result = $.objc_copyImageNames(memAddress(outCount));
            return memPointerBuffer(__result, outCount.get(0));
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ class_getImageName ] ---

    /** {@code char const * class_getImageName(Class cls)} */
    public static @Nullable @NativeType("char const *") String class_getImageName(@NativeType("Class") long cls) {
        var __result = $.class_getImageName(cls);
        return memUTF8Safe(__result);
    }

    // --- [ objc_copyClassNamesForImage ] ---

    /** {@code char const ** objc_copyClassNamesForImage(char const * image, unsigned int * outCount)} */
    public static @Nullable @NativeType("char const **") PointerBuffer objc_copyClassNamesForImage(@NativeType("char const *") ByteBuffer image) {
        if (CHECKS) {
            checkNT1(image);
        }
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        var outCount = stack.callocInt(1);
        try {
            var __result = $.objc_copyClassNamesForImage(memAddress(image), memAddress(outCount));
            return memPointerBufferSafe(__result, outCount.get(0));
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    /** {@code char const ** objc_copyClassNamesForImage(char const * image, unsigned int * outCount)} */
    public static @Nullable @NativeType("char const **") PointerBuffer objc_copyClassNamesForImage(@NativeType("char const *") CharSequence image) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            var outCount = stack.callocInt(1);
            stack.nUTF8(image, true);
            var imageEncoded = stack.getPointerAddress();
            var __result = $.objc_copyClassNamesForImage(imageEncoded, memAddress(outCount));
            return memPointerBufferSafe(__result, outCount.get(0));
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ sel_getName ] ---

    /** {@code char const * sel_getName(SEL sel)} */
    public static @Nullable @NativeType("char const *") String sel_getName(@NativeType("SEL") long sel) {
        var __result = $.sel_getName(sel);
        return memUTF8Safe(__result);
    }

    // --- [ sel_getUid ] ---

    /** {@code SEL sel_getUid(char const * str)} */
    public static @NativeType("SEL") long sel_getUid(@NativeType("char const *") ByteBuffer str) {
        if (CHECKS) {
            checkNT1(str);
        }
        return $.sel_getUid(memAddress(str));
    }

    /** {@code SEL sel_getUid(char const * str)} */
    public static @NativeType("SEL") long sel_getUid(@NativeType("char const *") CharSequence str) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(str, true);
            var strEncoded = stack.getPointerAddress();
            return $.sel_getUid(strEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ sel_registerName ] ---

    /** {@code SEL sel_registerName(char const * str)} */
    public static @NativeType("SEL") long sel_registerName(@NativeType("char const *") ByteBuffer str) {
        if (CHECKS) {
            checkNT1(str);
        }
        return $.sel_registerName(memAddress(str));
    }

    /** {@code SEL sel_registerName(char const * str)} */
    public static @NativeType("SEL") long sel_registerName(@NativeType("char const *") CharSequence str) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(str, true);
            var strEncoded = stack.getPointerAddress();
            return $.sel_registerName(strEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ sel_isEqual ] ---

    /** {@code BOOL sel_isEqual(SEL lhs, SEL rhs)} */
    public static @NativeType("BOOL") boolean sel_isEqual(@NativeType("SEL") long lhs, @NativeType("SEL") long rhs) {
        return $.sel_isEqual(lhs, rhs);
    }

    // --- [ objc_enumerationMutation ] ---

    /** {@code void objc_enumerationMutation(id obj)} */
    public static void objc_enumerationMutation(@NativeType("id") long obj) {
        $.objc_enumerationMutation(obj);
    }

    // --- [ objc_setEnumerationMutationHandler ] ---

    /** {@code void objc_setEnumerationMutationHandler(EnumerationMutationHandler handler)} */
    public static void objc_setEnumerationMutationHandler(@Nullable EnumerationMutationHandler handler) {
        $.objc_setEnumerationMutationHandler(memAddressSafe(handler));
    }

    // --- [ objc_setForwardHandler ] ---

    /** {@code void objc_setForwardHandler(void * fwd, void * fwd_stret)} */
    public static void objc_setForwardHandler(@NativeType("void *") long fwd, @NativeType("void *") long fwd_stret) {
        $.objc_setForwardHandler(fwd, fwd_stret);
    }

    // --- [ imp_implementationWithBlock ] ---

    /** {@code IMP imp_implementationWithBlock(id block)} */
    public static @NativeType("IMP") long imp_implementationWithBlock(@NativeType("id") long block) {
        return $.imp_implementationWithBlock(block);
    }

    // --- [ imp_getBlock ] ---

    /** {@code id imp_getBlock(IMP anImp)} */
    public static @NativeType("id") long imp_getBlock(@NativeType("IMP") long anImp) {
        return $.imp_getBlock(anImp);
    }

    // --- [ imp_removeBlock ] ---

    /** {@code BOOL imp_removeBlock(IMP anImp)} */
    public static @NativeType("BOOL") boolean imp_removeBlock(@NativeType("IMP") long anImp) {
        return $.imp_removeBlock(anImp);
    }

    // --- [ objc_loadWeak ] ---

    /** {@code id objc_loadWeak(id * location)} */
    public static @NativeType("id") long objc_loadWeak(@NativeType("id *") PointerBuffer location) {
        if (CHECKS) {
            check(location, 1);
        }
        return $.objc_loadWeak(memAddress(location));
    }

    // --- [ objc_storeWeak ] ---

    /** {@code id objc_storeWeak(id * location, id obj)} */
    public static @NativeType("id") long objc_storeWeak(@NativeType("id *") PointerBuffer location, @NativeType("id") long obj) {
        if (CHECKS) {
            check(location, 1);
        }
        return $.objc_storeWeak(memAddress(location), obj);
    }

    // --- [ objc_setAssociatedObject ] ---

    /** {@code void objc_setAssociatedObject(id object, void const * key, id value, objc_AssociationPolicy policy)} */
    public static void objc_setAssociatedObject(@NativeType("id") long object, @NativeType("void const *") long key, @NativeType("id") long value, @NativeType("objc_AssociationPolicy") long policy) {
        $.objc_setAssociatedObject(object, key, value, policy);
    }

    // --- [ objc_getAssociatedObject ] ---

    /** {@code id objc_getAssociatedObject(id object, void const * key)} */
    public static @NativeType("id") long objc_getAssociatedObject(@NativeType("id") long object, @NativeType("void const *") long key) {
        return $.objc_getAssociatedObject(object, key);
    }

    // --- [ objc_removeAssociatedObjects ] ---

    /** {@code void objc_removeAssociatedObjects(id object)} */
    public static void objc_removeAssociatedObjects(@NativeType("id") long object) {
        $.objc_removeAssociatedObjects(object);
    }

    // --- [ objc_setHook_getImageName ] ---

    /** {@code void objc_setHook_getImageName(objc_hook_getImageName newValue, objc_hook_getImageName * outOldValue)} */
    public static void objc_setHook_getImageName(@NativeType("objc_hook_getImageName") ObjCGetImageNameHook newValue, @NativeType("objc_hook_getImageName *") PointerBuffer outOldValue) {
        if (CHECKS) {
            check(outOldValue, 1);
        }
        $.objc_setHook_getImageName(newValue.address(), memAddress(outOldValue));
    }

    // --- [ objc_setHook_getClass ] ---

    /** {@code void objc_setHook_getClass(objc_hook_getClass newValue, objc_hook_getClass * outOldValue)} */
    public static void objc_setHook_getClass(@NativeType("objc_hook_getClass") ObjCGetClassHook newValue, @NativeType("objc_hook_getClass *") PointerBuffer outOldValue) {
        if (CHECKS) {
            check(outOldValue, 1);
        }
        $.objc_setHook_getClass(newValue.address(), memAddress(outOldValue));
    }

    // --- [ objc_addLoadImageFunc ] ---

    /** {@code void objc_addLoadImageFunc(objc_func_loadImage func)} */
    public static void objc_addLoadImageFunc(@NativeType("objc_func_loadImage") ObjCLoadImageFunc func) {
        $.objc_addLoadImageFunc(func.address());
    }

    // --- [ objc_setHook_lazyClassNamer ] ---

    /** {@code void objc_setHook_lazyClassNamer(objc_hook_lazyClassNamer newValue, objc_hook_lazyClassNamer * oldOutValue)} */
    public static void objc_setHook_lazyClassNamer(@NativeType("objc_hook_lazyClassNamer") ObjCLazyClassNamer newValue, @NativeType("objc_hook_lazyClassNamer *") PointerBuffer oldOutValue) {
        if (CHECKS) {
            check(oldOutValue, 1);
        }
        $.objc_setHook_lazyClassNamer(newValue.address(), memAddress(oldOutValue));
    }

    /** Frees the strings that the Objective-C runtime allocates with {@code malloc}. */
    private interface LibSystem {
        LibSystem $ = ffmGenerate(
            LibSystem.class,
            LazyInit.BINDER_CONFIG.withSymbolLookup(Linker.nativeLinker().defaultLookup())
        );

        void free(@FFMPointer long ptr);
    }

}