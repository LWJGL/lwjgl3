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
public abstract class get_perms extends Callback implements get_permsI {

    /**
     * Creates a {@code get_perms} instance from the specified function pointer.
     *
     * @return the new {@code get_perms}
     */
    public static get_perms create(long functionPointer) { return create(Callback.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    public static @Nullable get_perms createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code get_perms} instance that delegates to the specified {@code get_permsI} instance. */
    public static get_perms create(get_permsI instance) { return create(instance, instance.address()); }

    private static get_perms create(get_permsI instance, long functionPointer) {
        return instance instanceof get_perms
            ? (get_perms)instance
            : new get_perms(functionPointer) {
                @Override public void invoke(long gid, long mode) {
                    instance.invoke(gid, mode);
                }
            };
    }

    protected get_perms() {
        super(DESCRIPTOR);
    }

    get_perms(long functionPointer) {
        super(functionPointer);
    }

}