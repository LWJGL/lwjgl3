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
public abstract class page_flip_handler2 extends Callback implements page_flip_handler2I {

    /**
     * Creates a {@code page_flip_handler2} instance from the specified function pointer.
     *
     * @return the new {@code page_flip_handler2}
     */
    public static page_flip_handler2 create(long functionPointer) { return create(Callback.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    public static @Nullable page_flip_handler2 createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code page_flip_handler2} instance that delegates to the specified {@code page_flip_handler2I} instance. */
    public static page_flip_handler2 create(page_flip_handler2I instance) { return create(instance, instance.address()); }

    private static page_flip_handler2 create(page_flip_handler2I instance, long functionPointer) {
        return instance instanceof page_flip_handler2
            ? (page_flip_handler2)instance
            : new page_flip_handler2(functionPointer) {
                @Override public void invoke(int fd, int sequence, int tv_sec, int tv_usec, int crtc_id, long user_data) {
                    instance.invoke(fd, sequence, tv_sec, tv_usec, crtc_id, user_data);
                }
            };
    }

    protected page_flip_handler2() {
        super(DESCRIPTOR);
    }

    page_flip_handler2(long functionPointer) {
        super(functionPointer);
    }

}