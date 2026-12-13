/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.system.linux.drm;

import org.jspecify.annotations.*;

import org.lwjgl.system.*;

import static org.lwjgl.system.MemoryUtil.*;

/** Callback function: {@link #invoke (* anonymous)} */
public abstract class load_module extends Callback implements load_moduleI {

    /**
     * Creates a {@code load_module} instance from the specified function pointer.
     *
     * @return the new {@code load_module}
     */
    public static load_module create(long functionPointer) { return create(Callback.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    public static @Nullable load_module createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code load_module} instance that delegates to the specified {@code load_moduleI} instance. */
    public static load_module create(load_moduleI instance) { return create(instance, instance.address()); }

    private static load_module create(load_moduleI instance, long functionPointer) {
        return instance instanceof load_module
            ? (load_module)instance
            : new load_module(functionPointer) {
                @Override public int invoke(long name) {
                    return instance.invoke(name);
                }
            };
    }

    protected load_module() {
        super(DESCRIPTOR);
    }

    load_module(long functionPointer) {
        super(functionPointer);
    }

}