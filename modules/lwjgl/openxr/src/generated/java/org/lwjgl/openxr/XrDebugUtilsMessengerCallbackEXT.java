/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.openxr;

import org.jspecify.annotations.*;

import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

/** Callback function: {@link #invoke PFN_xrDebugUtilsMessengerCallbackEXT} */
@FunctionalInterface
@NativeType("PFN_xrDebugUtilsMessengerCallbackEXT")
public interface XrDebugUtilsMessengerCallbackEXT extends Callback {

    UpcallBinder<XrDebugUtilsMessengerCallbackEXT> $ = ffmUpcall(XrDebugUtilsMessengerCallbackEXT.class, XR.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<XrDebugUtilsMessengerCallbackEXT> binder() { return $; }

    /** Creates a {@code XrDebugUtilsMessengerCallbackEXT} instance from the specified function pointer. */
    static XrDebugUtilsMessengerCallbackEXT create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable XrDebugUtilsMessengerCallbackEXT createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code XrDebugUtilsMessengerCallbackEXT} instance that delegates to the specified callback. */
    static XrDebugUtilsMessengerCallbackEXT create(XrDebugUtilsMessengerCallbackEXT instance) { return $.container(instance, instance.address()); }

    /** {@code XrBool32 (* PFN_xrDebugUtilsMessengerCallbackEXT) (XrDebugUtilsMessageSeverityFlagsEXT messageSeverity, XrDebugUtilsMessageTypeFlagsEXT messageTypes, XrDebugUtilsMessengerCallbackDataEXT const * callbackData, void * userData)} */
    @NativeType("XrBool32") int invoke(@NativeType("XrDebugUtilsMessageSeverityFlagsEXT") long messageSeverity, @NativeType("XrDebugUtilsMessageTypeFlagsEXT") long messageTypes, @FFMPointer @NativeType("XrDebugUtilsMessengerCallbackDataEXT const *") long callbackData, @FFMPointer @NativeType("void *") long userData);

}