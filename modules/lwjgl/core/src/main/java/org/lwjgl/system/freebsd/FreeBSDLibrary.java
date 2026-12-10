/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 */
package org.lwjgl.system.freebsd;

import org.jspecify.annotations.*;
import org.lwjgl.system.*;

import java.nio.*;

import static org.lwjgl.system.MemoryStack.*;
import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.freebsd.DynamicLinkLoader.*;

/** Implements a {@link SharedLibrary} on the FreeBSD OS. */
public class FreeBSDLibrary extends SharedLibrary.Default {

    public FreeBSDLibrary(String name) {
        this(name, loadLibrary(name));
    }

    public FreeBSDLibrary(String name, long address) {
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
        if (handle != NULL) {
            try (var stack = stackPush()) {
                var map = stack.mallocPointer(1);
                if (dlinfo(handle, RTLD_DI_LINKMAP, memAddress(map)) != 0) {
                    return null;
                }
                // The name of the library follows its base address in struct link_map. The main program has an empty name.
                var path = memUTF8Safe(memGetAddress(map.get(0) + POINTER_SIZE));
                if (path != null && !path.isEmpty()) {
                    return path;
                }
            }
        }
        return ProcessHandle.current().info().command().orElse(null);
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