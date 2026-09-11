/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.util.shaderc;

import org.jspecify.annotations.*;

import java.nio.*;

import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.APIUtil.*;
import static org.lwjgl.system.Checks.*;
import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

public class GLSLangResourceLimits {

    private static final SharedLibrary SHADERC = Library.loadNative(GLSLangResourceLimits.class, "org.lwjgl.shaderc", Configuration.GLSLANG_RESOURCE_LIBRARY_NAME, Shaderc::getLibrary);

    static final FFMConfig LIBRARY_CONFIG = apiGetFFMConfig(SHADERC, Shaderc.LazyInit.BINDER_CONFIG);

    public static final Binding $ = ffmGenerate(Binding.class, LIBRARY_CONFIG);

    @FFMPrefix("glslang_")
    public interface Binding {
        @FFMPointer long resource();
        @FFMPointer long default_resource();
        @FFMPointer long default_resource_string();
        void decode_resource_limits(@FFMPointer long resources, @FFMPointer long config);
    }

    /** Returns the shaderc {@link SharedLibrary}. */
    public static SharedLibrary getLibrary() {
        return SHADERC;
    }

    protected GLSLangResourceLimits() {
        throw new UnsupportedOperationException();
    }

    // --- [ glslang_resource ] ---

    /** {@code glslang_resource_t * glslang_resource(void)} */
    public static @Nullable @NativeType("glslang_resource_t *") GLSLangResource glslang_resource() {
        var __result = $.resource();
        return GLSLangResource.createSafe(__result);
    }

    // --- [ glslang_default_resource ] ---

    /** {@code glslang_resource_t const * glslang_default_resource(void)} */
    public static @Nullable @NativeType("glslang_resource_t const *") GLSLangResource glslang_default_resource() {
        var __result = $.default_resource();
        return GLSLangResource.createSafe(__result);
    }

    // --- [ glslang_default_resource_string ] ---

    /** {@code const char * glslang_default_resource_string(void)} */
    public static @NativeType("const char *") long glslang_default_resource_string() {
        return $.default_resource_string();
    }

    // --- [ glslang_decode_resource_limits ] ---

    /** {@code void glslang_decode_resource_limits(glslang_resource_t * resources, char * config)} */
    public static void glslang_decode_resource_limits(@NativeType("glslang_resource_t *") GLSLangResource resources, @NativeType("char *") ByteBuffer config) {
        if (CHECKS) {
            checkNT1(config);
        }
        $.decode_resource_limits(resources.address(), memAddress(config));
    }

}