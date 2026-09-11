/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.system.macosx;

import java.lang.foreign.*;
import java.nio.*;

import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

public class CoreFoundation {

    private static final SymbolLookup LOOKUP = SymbolLookup.libraryLookup("/System/Library/Frameworks/CoreFoundation.framework/CoreFoundation", Arena.global());

    static final FFMConfig LIBRARY_CONFIG = ObjCRuntime.LazyInit.BINDER_CONFIG.withSymbolLookup(LOOKUP);

    public static final Binding $ = ffmGenerate(Binding.class, LIBRARY_CONFIG);

    public interface Binding {
        @FFMConstant @FFMPointer long kCFAllocatorNull();
        @FFMPointer long CFRetain(@FFMPointer long cf);
        void CFRelease(@FFMPointer long cf);
        @FFMPointer long CFBundleCreate(@FFMNullable @FFMPointer long allocator, @FFMPointer long bundleURL);
        @FFMPointer long CFBundleGetBundleWithIdentifier(@FFMPointer long bundleID);
        @FFMPointer long CFBundleGetFunctionPointerForName(@FFMPointer long bundle, @FFMPointer long functionName);
        @FFMPointer long CFStringCreateWithCStringNoCopy(@FFMNullable @FFMPointer long allocator, @FFMPointer long cStr, @FFMUnsigned int encoding, @FFMNullable @FFMPointer long contentsDeallocator);
        @FFMPointer long CFURLCreateWithFileSystemPath(@FFMNullable @FFMPointer long allocator, @FFMPointer long filePath, long pathStyle, boolean isDirectory);
    }

    public static final int
        kCFStringEncodingASCII = 0x600,
        kCFStringEncodingUTF8  = 0x8000100;

    public static final int kCFURLPOSIXPathStyle = 0;

    protected CoreFoundation() {
        throw new UnsupportedOperationException();
    }

    // --- [ kCFAllocatorNull ] ---

    /** {@code CFAllocatorRef kCFAllocatorNull(void)} */
    public static final long kCFAllocatorNull = $.kCFAllocatorNull();

    // --- [ CFRetain ] ---

    /** {@code CFTypeRef CFRetain(CFTypeRef cf)} */
    public static @NativeType("CFTypeRef") long CFRetain(@NativeType("CFTypeRef") long cf) {
        return $.CFRetain(cf);
    }

    // --- [ CFRelease ] ---

    /** {@code void CFRelease(CFTypeRef cf)} */
    public static void CFRelease(@NativeType("CFTypeRef") long cf) {
        $.CFRelease(cf);
    }

    // --- [ CFBundleCreate ] ---

    /** {@code CFBundleRef CFBundleCreate(CFAllocatorRef allocator, CFURLRef bundleURL)} */
    public static @NativeType("CFBundleRef") long CFBundleCreate(@NativeType("CFAllocatorRef") long allocator, @NativeType("CFURLRef") long bundleURL) {
        return $.CFBundleCreate(allocator, bundleURL);
    }

    // --- [ CFBundleGetBundleWithIdentifier ] ---

    /** {@code CFBundleRef CFBundleGetBundleWithIdentifier(CFStringRef bundleID)} */
    public static @NativeType("CFBundleRef") long CFBundleGetBundleWithIdentifier(@NativeType("CFStringRef") long bundleID) {
        return $.CFBundleGetBundleWithIdentifier(bundleID);
    }

    // --- [ CFBundleGetFunctionPointerForName ] ---

    /** {@code void * CFBundleGetFunctionPointerForName(CFBundleRef bundle, CFStringRef functionName)} */
    public static @NativeType("void *") long CFBundleGetFunctionPointerForName(@NativeType("CFBundleRef") long bundle, @NativeType("CFStringRef") long functionName) {
        return $.CFBundleGetFunctionPointerForName(bundle, functionName);
    }

    // --- [ CFStringCreateWithCStringNoCopy ] ---

    /** {@code CFStringRef CFStringCreateWithCStringNoCopy(CFAllocatorRef allocator, char const * cStr, CFStringEncoding encoding, CFAllocatorRef contentsDeallocator)} */
    public static @NativeType("CFStringRef") long CFStringCreateWithCStringNoCopy(@NativeType("CFAllocatorRef") long allocator, @NativeType("char const *") ByteBuffer cStr, @NativeType("CFStringEncoding") int encoding, @NativeType("CFAllocatorRef") long contentsDeallocator) {
        return $.CFStringCreateWithCStringNoCopy(allocator, memAddress(cStr), encoding, contentsDeallocator);
    }

    // --- [ CFURLCreateWithFileSystemPath ] ---

    /** {@code CFURLRef CFURLCreateWithFileSystemPath(CFAllocatorRef allocator, CFStringRef filePath, CFURLPathStyle pathStyle, Boolean isDirectory)} */
    public static @NativeType("CFURLRef") long CFURLCreateWithFileSystemPath(@NativeType("CFAllocatorRef") long allocator, @NativeType("CFStringRef") long filePath, @NativeType("CFURLPathStyle") long pathStyle, @NativeType("Boolean") boolean isDirectory) {
        return $.CFURLCreateWithFileSystemPath(allocator, filePath, pathStyle, isDirectory);
    }

}