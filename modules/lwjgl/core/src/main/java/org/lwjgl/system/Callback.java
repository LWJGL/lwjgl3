/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 */
package org.lwjgl.system;

import org.lwjgl.system.ffm.*;

/**
 * Interface for dynamically created native functions that call into Java code (upcalls).
 *
 * <p>Pointers to such functions can be passed to native APIs as callbacks.</p>
 *
 * <p>Use a generated {@code create} factory to obtain a callback with a stable address that can be freed. Calling {@link #address()} directly on a
 * delegate creates a new upcall each time. Use the generated {@code create(long)} factory to obtain a freeable callback from a function pointer.</p>
 *
 * <p>Once native code has stopped using an upcall, explicitly free it by calling {@link #free()} on its container or {@link #free(long)} on its address.
 * This also applies to upcalls created with {@code ffmScopedRun} or {@code ffmScopedCall}. Free them before closing the supplied arena.</p>
 */
public interface Callback extends Pointer, NativeResource {

    /** Returns the upcall binder for this callback type. [INTERNAL API] */
    UpcallBinder<?> binder();

    @Override
    default long address() {
        return Upcalls.create(binder(), this);
    }

    @Override
    default void free() {
        throw new IllegalStateException("Create a callback container before freeing it");
    }

    /** Frees any resources held by the specified function pointer. */
    static void free(long functionPointer) {
        Upcalls.free(functionPointer);
    }

}
