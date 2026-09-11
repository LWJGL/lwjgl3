/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.sdl;

import org.jspecify.annotations.*;

import java.nio.*;

import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.Checks.*;
import static org.lwjgl.system.MemoryStack.*;
import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

public class SDLProperties {

    public static final Binding $ = ffmGenerate(Binding.class, SDL.LIBRARY_CONFIG);

    @FFMPrefix("SDL_")
    public interface Binding {
        int GetGlobalProperties();
        int CreateProperties();
        boolean CopyProperties(@FFMUnsigned int src, @FFMUnsigned int dst);
        boolean LockProperties(@FFMUnsigned int props);
        void UnlockProperties(@FFMUnsigned int props);
        boolean SetPointerPropertyWithCleanup(@FFMUnsigned int props, @FFMPointer long name, @FFMNullable @FFMPointer long value, @FFMNullable @FFMPointer long cleanup, @FFMNullable @FFMPointer long userdata);
        boolean SetPointerProperty(@FFMUnsigned int props, @FFMPointer long name, @FFMNullable @FFMPointer long value);
        boolean SetStringProperty(@FFMUnsigned int props, @FFMPointer long name, @FFMNullable @FFMPointer long value);
        boolean SetNumberProperty(@FFMUnsigned int props, @FFMPointer long name, long value);
        boolean SetFloatProperty(@FFMUnsigned int props, @FFMPointer long name, float value);
        boolean SetBooleanProperty(@FFMUnsigned int props, @FFMPointer long name, boolean value);
        boolean HasProperty(@FFMUnsigned int props, @FFMPointer long name);
        int GetPropertyType(@FFMUnsigned int props, @FFMPointer long name);
        @FFMPointer long GetPointerProperty(@FFMUnsigned int props, @FFMPointer long name, @FFMNullable @FFMPointer long default_value);
        @FFMPointer long GetStringProperty(@FFMUnsigned int props, @FFMPointer long name, @FFMNullable @FFMPointer long default_value);
        long GetNumberProperty(@FFMUnsigned int props, @FFMPointer long name, long default_value);
        float GetFloatProperty(@FFMUnsigned int props, @FFMPointer long name, float default_value);
        boolean GetBooleanProperty(@FFMUnsigned int props, @FFMPointer long name, boolean default_value);
        boolean ClearProperty(@FFMUnsigned int props, @FFMPointer long name);
        boolean EnumerateProperties(@FFMUnsigned int props, @FFMPointer long callback, @FFMNullable @FFMPointer long userdata);
        void DestroyProperties(@FFMUnsigned int props);
    }

    public static final int
        SDL_PROPERTY_TYPE_INVALID = 0x0,
        SDL_PROPERTY_TYPE_POINTER = 0x1,
        SDL_PROPERTY_TYPE_STRING  = 0x2,
        SDL_PROPERTY_TYPE_NUMBER  = 0x3,
        SDL_PROPERTY_TYPE_FLOAT   = 0x4,
        SDL_PROPERTY_TYPE_BOOLEAN = 0x5;

    public static final String SDL_PROP_NAME_STRING = "SDL.name";

    protected SDLProperties() {
        throw new UnsupportedOperationException();
    }

    // --- [ SDL_GetGlobalProperties ] ---

    /** {@code SDL_PropertiesID SDL_GetGlobalProperties(void)} */
    public static @NativeType("SDL_PropertiesID") int SDL_GetGlobalProperties() {
        return $.GetGlobalProperties();
    }

    // --- [ SDL_CreateProperties ] ---

    /** {@code SDL_PropertiesID SDL_CreateProperties(void)} */
    public static @NativeType("SDL_PropertiesID") int SDL_CreateProperties() {
        return $.CreateProperties();
    }

    // --- [ SDL_CopyProperties ] ---

    /** {@code bool SDL_CopyProperties(SDL_PropertiesID src, SDL_PropertiesID dst)} */
    public static @NativeType("bool") boolean SDL_CopyProperties(@NativeType("SDL_PropertiesID") int src, @NativeType("SDL_PropertiesID") int dst) {
        return $.CopyProperties(src, dst);
    }

    // --- [ SDL_LockProperties ] ---

    /** {@code bool SDL_LockProperties(SDL_PropertiesID props)} */
    public static @NativeType("bool") boolean SDL_LockProperties(@NativeType("SDL_PropertiesID") int props) {
        return $.LockProperties(props);
    }

    // --- [ SDL_UnlockProperties ] ---

    /** {@code void SDL_UnlockProperties(SDL_PropertiesID props)} */
    public static void SDL_UnlockProperties(@NativeType("SDL_PropertiesID") int props) {
        $.UnlockProperties(props);
    }

    // --- [ SDL_SetPointerPropertyWithCleanup ] ---

    /** {@code bool SDL_SetPointerPropertyWithCleanup(SDL_PropertiesID props, char const * name, void * value, SDL_CleanupPropertyCallback cleanup, void * userdata)} */
    public static @NativeType("bool") boolean SDL_SetPointerPropertyWithCleanup(@NativeType("SDL_PropertiesID") int props, @NativeType("char const *") ByteBuffer name, @NativeType("void *") long value, @Nullable SDL_CleanupPropertyCallback cleanup, @NativeType("void *") long userdata) {
        if (CHECKS) {
            checkNT1(name);
        }
        return $.SetPointerPropertyWithCleanup(props, memAddress(name), value, memAddressSafe(cleanup), userdata);
    }

    /** {@code bool SDL_SetPointerPropertyWithCleanup(SDL_PropertiesID props, char const * name, void * value, SDL_CleanupPropertyCallback cleanup, void * userdata)} */
    public static @NativeType("bool") boolean SDL_SetPointerPropertyWithCleanup(@NativeType("SDL_PropertiesID") int props, @NativeType("char const *") CharSequence name, @NativeType("void *") long value, @Nullable SDL_CleanupPropertyCallback cleanup, @NativeType("void *") long userdata) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nASCII(name, true);
            var nameEncoded = stack.getPointerAddress();
            return $.SetPointerPropertyWithCleanup(props, nameEncoded, value, memAddressSafe(cleanup), userdata);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ SDL_SetPointerProperty ] ---

    /** {@code bool SDL_SetPointerProperty(SDL_PropertiesID props, char const * name, void * value)} */
    public static @NativeType("bool") boolean SDL_SetPointerProperty(@NativeType("SDL_PropertiesID") int props, @NativeType("char const *") ByteBuffer name, @NativeType("void *") long value) {
        if (CHECKS) {
            checkNT1(name);
        }
        return $.SetPointerProperty(props, memAddress(name), value);
    }

    /** {@code bool SDL_SetPointerProperty(SDL_PropertiesID props, char const * name, void * value)} */
    public static @NativeType("bool") boolean SDL_SetPointerProperty(@NativeType("SDL_PropertiesID") int props, @NativeType("char const *") CharSequence name, @NativeType("void *") long value) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nASCII(name, true);
            var nameEncoded = stack.getPointerAddress();
            return $.SetPointerProperty(props, nameEncoded, value);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ SDL_SetStringProperty ] ---

    /** {@code bool SDL_SetStringProperty(SDL_PropertiesID props, char const * name, char const * value)} */
    public static @NativeType("bool") boolean SDL_SetStringProperty(@NativeType("SDL_PropertiesID") int props, @NativeType("char const *") ByteBuffer name, @Nullable @NativeType("char const *") ByteBuffer value) {
        if (CHECKS) {
            checkNT1(name);
            checkNT1Safe(value);
        }
        return $.SetStringProperty(props, memAddress(name), memAddressSafe(value));
    }

    /** {@code bool SDL_SetStringProperty(SDL_PropertiesID props, char const * name, char const * value)} */
    public static @NativeType("bool") boolean SDL_SetStringProperty(@NativeType("SDL_PropertiesID") int props, @NativeType("char const *") CharSequence name, @Nullable @NativeType("char const *") CharSequence value) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nASCII(name, true);
            var nameEncoded = stack.getPointerAddress();
            stack.nUTF8Safe(value, true);
            var valueEncoded = value == null ? NULL : stack.getPointerAddress();
            return $.SetStringProperty(props, nameEncoded, valueEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ SDL_SetNumberProperty ] ---

    /** {@code bool SDL_SetNumberProperty(SDL_PropertiesID props, char const * name, Sint64 value)} */
    public static @NativeType("bool") boolean SDL_SetNumberProperty(@NativeType("SDL_PropertiesID") int props, @NativeType("char const *") ByteBuffer name, @NativeType("Sint64") long value) {
        if (CHECKS) {
            checkNT1(name);
        }
        return $.SetNumberProperty(props, memAddress(name), value);
    }

    /** {@code bool SDL_SetNumberProperty(SDL_PropertiesID props, char const * name, Sint64 value)} */
    public static @NativeType("bool") boolean SDL_SetNumberProperty(@NativeType("SDL_PropertiesID") int props, @NativeType("char const *") CharSequence name, @NativeType("Sint64") long value) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nASCII(name, true);
            var nameEncoded = stack.getPointerAddress();
            return $.SetNumberProperty(props, nameEncoded, value);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ SDL_SetFloatProperty ] ---

    /** {@code bool SDL_SetFloatProperty(SDL_PropertiesID props, char const * name, float value)} */
    public static @NativeType("bool") boolean SDL_SetFloatProperty(@NativeType("SDL_PropertiesID") int props, @NativeType("char const *") ByteBuffer name, float value) {
        if (CHECKS) {
            checkNT1(name);
        }
        return $.SetFloatProperty(props, memAddress(name), value);
    }

    /** {@code bool SDL_SetFloatProperty(SDL_PropertiesID props, char const * name, float value)} */
    public static @NativeType("bool") boolean SDL_SetFloatProperty(@NativeType("SDL_PropertiesID") int props, @NativeType("char const *") CharSequence name, float value) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nASCII(name, true);
            var nameEncoded = stack.getPointerAddress();
            return $.SetFloatProperty(props, nameEncoded, value);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ SDL_SetBooleanProperty ] ---

    /** {@code bool SDL_SetBooleanProperty(SDL_PropertiesID props, char const * name, bool value)} */
    public static @NativeType("bool") boolean SDL_SetBooleanProperty(@NativeType("SDL_PropertiesID") int props, @NativeType("char const *") ByteBuffer name, @NativeType("bool") boolean value) {
        if (CHECKS) {
            checkNT1(name);
        }
        return $.SetBooleanProperty(props, memAddress(name), value);
    }

    /** {@code bool SDL_SetBooleanProperty(SDL_PropertiesID props, char const * name, bool value)} */
    public static @NativeType("bool") boolean SDL_SetBooleanProperty(@NativeType("SDL_PropertiesID") int props, @NativeType("char const *") CharSequence name, @NativeType("bool") boolean value) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nASCII(name, true);
            var nameEncoded = stack.getPointerAddress();
            return $.SetBooleanProperty(props, nameEncoded, value);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ SDL_HasProperty ] ---

    /** {@code bool SDL_HasProperty(SDL_PropertiesID props, char const * name)} */
    public static @NativeType("bool") boolean SDL_HasProperty(@NativeType("SDL_PropertiesID") int props, @NativeType("char const *") ByteBuffer name) {
        if (CHECKS) {
            checkNT1(name);
        }
        return $.HasProperty(props, memAddress(name));
    }

    /** {@code bool SDL_HasProperty(SDL_PropertiesID props, char const * name)} */
    public static @NativeType("bool") boolean SDL_HasProperty(@NativeType("SDL_PropertiesID") int props, @NativeType("char const *") CharSequence name) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nASCII(name, true);
            var nameEncoded = stack.getPointerAddress();
            return $.HasProperty(props, nameEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ SDL_GetPropertyType ] ---

    /** {@code SDL_PropertyType SDL_GetPropertyType(SDL_PropertiesID props, char const * name)} */
    public static @NativeType("SDL_PropertyType") int SDL_GetPropertyType(@NativeType("SDL_PropertiesID") int props, @NativeType("char const *") ByteBuffer name) {
        if (CHECKS) {
            checkNT1(name);
        }
        return $.GetPropertyType(props, memAddress(name));
    }

    /** {@code SDL_PropertyType SDL_GetPropertyType(SDL_PropertiesID props, char const * name)} */
    public static @NativeType("SDL_PropertyType") int SDL_GetPropertyType(@NativeType("SDL_PropertiesID") int props, @NativeType("char const *") CharSequence name) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nASCII(name, true);
            var nameEncoded = stack.getPointerAddress();
            return $.GetPropertyType(props, nameEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ SDL_GetPointerProperty ] ---

    /** {@code void * SDL_GetPointerProperty(SDL_PropertiesID props, char const * name, void * default_value)} */
    public static @NativeType("void *") long SDL_GetPointerProperty(@NativeType("SDL_PropertiesID") int props, @NativeType("char const *") ByteBuffer name, @NativeType("void *") long default_value) {
        if (CHECKS) {
            checkNT1(name);
        }
        return $.GetPointerProperty(props, memAddress(name), default_value);
    }

    /** {@code void * SDL_GetPointerProperty(SDL_PropertiesID props, char const * name, void * default_value)} */
    public static @NativeType("void *") long SDL_GetPointerProperty(@NativeType("SDL_PropertiesID") int props, @NativeType("char const *") CharSequence name, @NativeType("void *") long default_value) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nASCII(name, true);
            var nameEncoded = stack.getPointerAddress();
            return $.GetPointerProperty(props, nameEncoded, default_value);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ SDL_GetStringProperty ] ---

    /** {@code char const * SDL_GetStringProperty(SDL_PropertiesID props, char const * name, char const * default_value)} */
    public static @Nullable @NativeType("char const *") String SDL_GetStringProperty(@NativeType("SDL_PropertiesID") int props, @NativeType("char const *") ByteBuffer name, @Nullable @NativeType("char const *") ByteBuffer default_value) {
        if (CHECKS) {
            checkNT1(name);
            checkNT1Safe(default_value);
        }
        var __result = $.GetStringProperty(props, memAddress(name), memAddressSafe(default_value));
        return memUTF8Safe(__result);
    }

    /** {@code char const * SDL_GetStringProperty(SDL_PropertiesID props, char const * name, char const * default_value)} */
    public static @Nullable @NativeType("char const *") String SDL_GetStringProperty(@NativeType("SDL_PropertiesID") int props, @NativeType("char const *") CharSequence name, @Nullable @NativeType("char const *") CharSequence default_value) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nASCII(name, true);
            var nameEncoded = stack.getPointerAddress();
            stack.nUTF8Safe(default_value, true);
            var default_valueEncoded = default_value == null ? NULL : stack.getPointerAddress();
            var __result = $.GetStringProperty(props, nameEncoded, default_valueEncoded);
            return memUTF8Safe(__result);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ SDL_GetNumberProperty ] ---

    /** {@code Sint64 SDL_GetNumberProperty(SDL_PropertiesID props, char const * name, Sint64 default_value)} */
    public static @NativeType("Sint64") long SDL_GetNumberProperty(@NativeType("SDL_PropertiesID") int props, @NativeType("char const *") ByteBuffer name, @NativeType("Sint64") long default_value) {
        if (CHECKS) {
            checkNT1(name);
        }
        return $.GetNumberProperty(props, memAddress(name), default_value);
    }

    /** {@code Sint64 SDL_GetNumberProperty(SDL_PropertiesID props, char const * name, Sint64 default_value)} */
    public static @NativeType("Sint64") long SDL_GetNumberProperty(@NativeType("SDL_PropertiesID") int props, @NativeType("char const *") CharSequence name, @NativeType("Sint64") long default_value) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nASCII(name, true);
            var nameEncoded = stack.getPointerAddress();
            return $.GetNumberProperty(props, nameEncoded, default_value);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ SDL_GetFloatProperty ] ---

    /** {@code float SDL_GetFloatProperty(SDL_PropertiesID props, char const * name, float default_value)} */
    public static float SDL_GetFloatProperty(@NativeType("SDL_PropertiesID") int props, @NativeType("char const *") ByteBuffer name, float default_value) {
        if (CHECKS) {
            checkNT1(name);
        }
        return $.GetFloatProperty(props, memAddress(name), default_value);
    }

    /** {@code float SDL_GetFloatProperty(SDL_PropertiesID props, char const * name, float default_value)} */
    public static float SDL_GetFloatProperty(@NativeType("SDL_PropertiesID") int props, @NativeType("char const *") CharSequence name, float default_value) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nASCII(name, true);
            var nameEncoded = stack.getPointerAddress();
            return $.GetFloatProperty(props, nameEncoded, default_value);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ SDL_GetBooleanProperty ] ---

    /** {@code bool SDL_GetBooleanProperty(SDL_PropertiesID props, char const * name, bool default_value)} */
    public static @NativeType("bool") boolean SDL_GetBooleanProperty(@NativeType("SDL_PropertiesID") int props, @NativeType("char const *") ByteBuffer name, @NativeType("bool") boolean default_value) {
        if (CHECKS) {
            checkNT1(name);
        }
        return $.GetBooleanProperty(props, memAddress(name), default_value);
    }

    /** {@code bool SDL_GetBooleanProperty(SDL_PropertiesID props, char const * name, bool default_value)} */
    public static @NativeType("bool") boolean SDL_GetBooleanProperty(@NativeType("SDL_PropertiesID") int props, @NativeType("char const *") CharSequence name, @NativeType("bool") boolean default_value) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nASCII(name, true);
            var nameEncoded = stack.getPointerAddress();
            return $.GetBooleanProperty(props, nameEncoded, default_value);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ SDL_ClearProperty ] ---

    /** {@code bool SDL_ClearProperty(SDL_PropertiesID props, char const * name)} */
    public static @NativeType("bool") boolean SDL_ClearProperty(@NativeType("SDL_PropertiesID") int props, @NativeType("char const *") ByteBuffer name) {
        if (CHECKS) {
            checkNT1(name);
        }
        return $.ClearProperty(props, memAddress(name));
    }

    /** {@code bool SDL_ClearProperty(SDL_PropertiesID props, char const * name)} */
    public static @NativeType("bool") boolean SDL_ClearProperty(@NativeType("SDL_PropertiesID") int props, @NativeType("char const *") CharSequence name) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nASCII(name, true);
            var nameEncoded = stack.getPointerAddress();
            return $.ClearProperty(props, nameEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ SDL_EnumerateProperties ] ---

    /** {@code bool SDL_EnumerateProperties(SDL_PropertiesID props, SDL_EnumeratePropertiesCallback callback, void * userdata)} */
    public static @NativeType("bool") boolean SDL_EnumerateProperties(@NativeType("SDL_PropertiesID") int props, SDL_EnumeratePropertiesCallback callback, @NativeType("void *") long userdata) {
        return $.EnumerateProperties(props, callback.address(), userdata);
    }

    // --- [ SDL_DestroyProperties ] ---

    /** {@code void SDL_DestroyProperties(SDL_PropertiesID props)} */
    public static void SDL_DestroyProperties(@NativeType("SDL_PropertiesID") int props) {
        $.DestroyProperties(props);
    }

}