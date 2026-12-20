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
public abstract class vblank_handler extends Callback implements vblank_handlerI {

    /**
     * Creates a {@code vblank_handler} instance from the specified function pointer.
     *
     * @return the new {@code vblank_handler}
     */
    public static vblank_handler create(long functionPointer) { return create(Callback.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    public static @Nullable vblank_handler createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code vblank_handler} instance that delegates to the specified {@code vblank_handlerI} instance. */
    public static vblank_handler create(vblank_handlerI instance) { return create(instance, instance.address()); }

    private static vblank_handler create(vblank_handlerI instance, long functionPointer) {
        return instance instanceof vblank_handler
            ? (vblank_handler)instance
            : new vblank_handler(functionPointer) {
                @Override public void invoke(int fd, int sequence, int tv_sec, int tv_usec, long user_data) {
                    instance.invoke(fd, sequence, tv_sec, tv_usec, user_data);
                }
            };
    }

    protected vblank_handler() {
        super(DESCRIPTOR);
    }

    vblank_handler(long functionPointer) {
        super(functionPointer);
    }

}