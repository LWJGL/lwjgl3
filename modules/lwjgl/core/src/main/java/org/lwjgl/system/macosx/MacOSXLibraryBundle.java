/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 */
package org.lwjgl.system.macosx;

import org.jspecify.annotations.*;
import org.lwjgl.system.*;

import java.nio.*;

import static org.lwjgl.system.Checks.*;
import static org.lwjgl.system.MemoryStack.*;
import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.macosx.CoreFoundation.*;

/** Implements a {@link SharedLibrary} on the macOS using {@code CFBundle}. */
public class MacOSXLibraryBundle extends MacOSXLibrary {

    public MacOSXLibraryBundle(String name, long address) {
        super(name, address);
    }

    public static MacOSXLibraryBundle getWithIdentifier(String bundleID) {
        var filePath = NULL;
        try (var stack = stackPush()) {
            filePath = CString2CFString(stack.UTF8(bundleID), kCFStringEncodingUTF8);

            var bundleRef = CFBundleGetBundleWithIdentifier(filePath);
            if (bundleRef == NULL) {
                throw new UnsatisfiedLinkError("Failed to retrieve bundle with identifier: " + bundleID);
            }

            CFRetain(bundleRef);
            return new MacOSXLibraryBundle(bundleID, bundleRef);
        } finally {
            if (filePath != NULL) {
                CFRelease(filePath);
            }
        }
    }

    public static MacOSXLibraryBundle create(String path) {
        var filePath = NULL;
        var url      = NULL;
        try (var stack = stackPush()) {
            filePath = CString2CFString(stack.UTF8(path), kCFStringEncodingUTF8);
            url = check(CFURLCreateWithFileSystemPath(NULL, filePath, kCFURLPOSIXPathStyle, true));

            var bundleRef = CFBundleCreate(NULL, url);
            if (bundleRef == NULL) {
                throw new UnsatisfiedLinkError("Failed to create bundle: " + path);
            }

            return new MacOSXLibraryBundle(path, bundleRef);
        } finally {
            if (url != NULL) {
                CFRelease(url);
            }
            if (filePath != NULL) {
                CFRelease(filePath);
            }
        }
    }

    @Override
    public @Nullable String getPath() {
        return null;
    }

    @Override
    public long getFunctionAddress(ByteBuffer functionName) {
        var nameRef = CString2CFString(functionName, kCFStringEncodingASCII);
        try {
            return CFBundleGetFunctionPointerForName(address(), nameRef);
        } finally {
            CFRelease(nameRef);
        }
    }

    private static long CString2CFString(ByteBuffer name, int encoding) {
        return check(CFStringCreateWithCStringNoCopy(NULL, name, encoding, kCFAllocatorNull));
    }

    @Override
    public void free() {
        CFRelease(address());
    }

}