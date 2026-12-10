/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 */
package org.lwjgl.system.macosx;

import org.jspecify.annotations.*;
import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import java.lang.invoke.*;
import java.nio.*;

import static org.lwjgl.system.MemoryStack.*;
import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;
import static org.lwjgl.system.macosx.DynamicLinkLoader.*;

/** Implements a {@link SharedLibrary} on the macOS using {@link DynamicLinkLoader#dlopen dlopen}. */
public class MacOSXLibraryDL extends MacOSXLibrary {

    /** The image functions of mach-o/dyld.h, which libSystem re-exports from libdyld. */
    private static final class Dyld {
        static final Binding BINDING = ffmGenerate(Binding.class, DynamicLinkLoader.LIBRARY_CONFIG);

        public interface Binding {
            @FFMName("_dyld_image_count")
            int imageCount();

            @FFMName("_dyld_get_image_name")
            @FFMPointer long getImageName(@FFMUnsigned int imageIndex);
        }
    }

    public MacOSXLibraryDL(String name) {
        this(name, loadLibrary(name));
    }

    public MacOSXLibraryDL(String name, long address) {
        super(name, address);
    }

    private static long loadLibrary(String name) {
        long handle;
        try (var stack = stackPush()) {
            // Link dlerror before dlopen, because linking may call dlsym, which clears the error. This also clears any earlier error.
            dlerror();
            handle = dlopen(stack.UTF8(name), RTLD_LAZY | RTLD_LOCAL);
        }
        if (handle == NULL) {
            throw new UnsatisfiedLinkError("Failed to dynamically load library: " + name + "(error = " + dlerror() + ")");
        }
        return handle;
    }

    @Override
    public @Nullable String getPath() {
        var handle = address();
        if (handle == NULL) {
            return ProcessHandle.current().info().command().orElse(null);
        }

        // dyld cannot map a handle to a path. Reopen the loaded images with RTLD_NOLOAD, which only increments their reference count, and compare the
        // handles. Without RTLD_LOCAL, macOS would add the images to the global namespace. Apple documents index-based image enumeration as not
        // thread-safe, so retry if the image list changes during the scan.
        for (var attempt = 0; attempt < 3; attempt++) {
            var count  = Dyld.BINDING.imageCount();
            var stable = true;
            for (var i = count; 0 < i; ) { // backwards, our image is more likely at the end
                var name = Dyld.BINDING.getImageName(--i);
                if (name == NULL) {
                    stable = false;
                    continue;
                }
                var image = DynamicLinkLoader.$.dlopen(name, RTLD_LAZY | RTLD_NOLOAD | RTLD_LOCAL);
                if (image != NULL) {
                    try {
                        // Flags may be stored in the low two bits of a handle, which are otherwise zero due to alignment.
                        if (((handle ^ image) & ~3L) == 0L) {
                            return memUTF8(name); // the reopened handle keeps the name alive
                        }
                    } finally {
                        dlclose(image);
                    }
                }
            }
            if (stable && count == Dyld.BINDING.imageCount()) {
                break;
            }
        }
        return null;
    }

    @Override
    public long getFunctionAddress(ByteBuffer functionName) {
        return dlsym(address(), functionName);
    }

    @Override
    public void free() {
        dlclose(address());
    }

}