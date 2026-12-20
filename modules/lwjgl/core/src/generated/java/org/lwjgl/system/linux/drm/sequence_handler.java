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
public abstract class sequence_handler extends Callback implements sequence_handlerI {

    /**
     * Creates a {@code sequence_handler} instance from the specified function pointer.
     *
     * @return the new {@code sequence_handler}
     */
    public static sequence_handler create(long functionPointer) { return create(Callback.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    public static @Nullable sequence_handler createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code sequence_handler} instance that delegates to the specified {@code sequence_handlerI} instance. */
    public static sequence_handler create(sequence_handlerI instance) { return create(instance, instance.address()); }

    private static sequence_handler create(sequence_handlerI instance, long functionPointer) {
        return instance instanceof sequence_handler
            ? (sequence_handler)instance
            : new sequence_handler(functionPointer) {
                @Override public void invoke(int fd, long sequence, long ns, long user_data) {
                    instance.invoke(fd, sequence, ns, user_data);
                }
            };
    }

    protected sequence_handler() {
        super(DESCRIPTOR);
    }

    sequence_handler(long functionPointer) {
        super(functionPointer);
    }

}