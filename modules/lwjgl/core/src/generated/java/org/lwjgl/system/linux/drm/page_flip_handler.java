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
public abstract class page_flip_handler extends Callback implements page_flip_handlerI {

    /**
     * Creates a {@code page_flip_handler} instance from the specified function pointer.
     *
     * @return the new {@code page_flip_handler}
     */
    public static page_flip_handler create(long functionPointer) { return create(Callback.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    public static @Nullable page_flip_handler createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code page_flip_handler} instance that delegates to the specified {@code page_flip_handlerI} instance. */
    public static page_flip_handler create(page_flip_handlerI instance) { return create(instance, instance.address()); }

    private static page_flip_handler create(page_flip_handlerI instance, long functionPointer) {
        return instance instanceof page_flip_handler
            ? (page_flip_handler)instance
            : new page_flip_handler(functionPointer) {
                @Override public void invoke(int fd, int sequence, int tv_sec, int tv_usec, long user_data) {
                    instance.invoke(fd, sequence, tv_sec, tv_usec, user_data);
                }
            };
    }

    protected page_flip_handler() {
        super(DESCRIPTOR);
    }

    page_flip_handler(long functionPointer) {
        super(functionPointer);
    }

}