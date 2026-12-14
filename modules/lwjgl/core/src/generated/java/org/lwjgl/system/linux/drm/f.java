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
public abstract class f extends Callback implements fI {

    /**
     * Creates a {@code f} instance from the specified function pointer.
     *
     * @return the new {@code f}
     */
    public static f create(long functionPointer) { return create(Callback.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    public static @Nullable f createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code f} instance that delegates to the specified {@code fI} instance. */
    public static f create(fI instance) { return create(instance, instance.address()); }

    private static f create(fI instance, long functionPointer) {
        return instance instanceof f
            ? (f)instance
            : new f(functionPointer) {
                @Override public void invoke(int fd, long key, long value) {
                    instance.invoke(fd, key, value);
                }
            };
    }

    protected f() {
        super(DESCRIPTOR);
    }

    f(long functionPointer) {
        super(functionPointer);
    }

}