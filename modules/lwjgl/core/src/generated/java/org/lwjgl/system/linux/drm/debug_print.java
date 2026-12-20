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
public abstract class debug_print extends Callback implements debug_printI {

    /**
     * Creates a {@code debug_print} instance from the specified function pointer.
     *
     * @return the new {@code debug_print}
     */
    public static debug_print create(long functionPointer) { return create(Callback.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    public static @Nullable debug_print createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code debug_print} instance that delegates to the specified {@code debug_printI} instance. */
    public static debug_print create(debug_printI instance) { return create(instance, instance.address()); }

    private static debug_print create(debug_printI instance, long functionPointer) {
        return instance instanceof debug_print
            ? (debug_print)instance
            : new debug_print(functionPointer) {
                @Override public int invoke(long format, long ap) {
                    return instance.invoke(format, ap);
                }
            };
    }

    protected debug_print() {
        super(DESCRIPTOR);
    }

    debug_print(long functionPointer) {
        super(functionPointer);
    }

}