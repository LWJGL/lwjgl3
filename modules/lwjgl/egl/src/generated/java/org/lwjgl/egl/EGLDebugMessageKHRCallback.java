/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.egl;

import org.jspecify.annotations.*;

import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

/** Callback function: {@link #invoke EGLDEBUGPROCKHR} */
@FunctionalInterface
@NativeType("EGLDEBUGPROCKHR")
public interface EGLDebugMessageKHRCallback extends Callback {

    UpcallBinder<EGLDebugMessageKHRCallback> $ = ffmUpcall(EGLDebugMessageKHRCallback.class, EGL.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<EGLDebugMessageKHRCallback> binder() { return $; }

    /** Creates a {@code EGLDebugMessageKHRCallback} instance from the specified function pointer. */
    static EGLDebugMessageKHRCallback create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable EGLDebugMessageKHRCallback createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code EGLDebugMessageKHRCallback} instance that delegates to the specified callback. */
    static EGLDebugMessageKHRCallback create(EGLDebugMessageKHRCallback instance) { return $.container(instance, instance.address()); }

    /** {@code void (* EGLDEBUGPROCKHR) (EGLenum error, char const * command, EGLint messageType, EGLLabelKHR threadLabel, EGLLabelKHR objectLabel, char const * message)} */
    void invoke(@NativeType("EGLenum") int error, @FFMPointer @NativeType("char const *") long command, @NativeType("EGLint") int messageType, @FFMPointer @NativeType("EGLLabelKHR") long threadLabel, @FFMPointer @NativeType("EGLLabelKHR") long objectLabel, @FFMPointer @NativeType("char const *") long message);

    /**
     * Converts the specified {@link EGLDebugMessageKHRCallback} argument to a String.
     *
     * <p>This method may only be used inside an EGLDebugMessageKHRCallback invocation.</p>
     *
     * @param command the EGLDebugMessageKHRCallback {@code command} argument
     *
     * @return the command as a String
     */
    public static String getCommand(long command) {
        return memASCII(command);
    }

    /**
     * Converts the specified {@link EGLDebugMessageKHRCallback} argument to a String.
     *
     * <p>This method may only be used inside an EGLDebugMessageKHRCallback invocation.</p>
     *
     * @param message the EGLDebugMessageKHRCallback {@code message} argument
     *
     * @return the message as a String
     */
    public static String getMessage(long message) {
        return memUTF8(message);
    }

}