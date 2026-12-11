/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 */
package org.lwjgl.system;

import org.lwjgl.system.ffm.*;

import java.lang.annotation.*;
import java.lang.invoke.*;

/**
 * Annotates binding methods of variadic native functions that LWJGL does not bind. Such methods always throw {@link UnsupportedOperationException}.
 *
 * <p>The types of the variadic arguments of these functions depend on their other arguments, e.g. on a printf-style format string, so a single Java method
 * cannot represent them. Instead, declare the variations that you need in a custom interface and generate it with
 * {@link FFM#ffmGenerate(Class, FFMConfig) ffmGenerate}:</p>
 *
 * <ul>
 * <li>Resolve the function from the library of the binding, with {@link FFM.FFMConfigBuilder#withFunctionProvider(FunctionProvider) withFunctionProvider}.</li>
 * <li>Declare the fixed parameters with the types of the native function, as documented by the {@link NativeType} annotations of the binding method.</li>
 * <li>Annotate the first variadic argument with {@link FFMFirstVariadicArg}.</li>
 * <li>Declare variadic arguments with their promoted C types: {@code int} instead of {@code boolean}, {@code byte}, {@code char} and {@code short}, and
 * {@code double} instead of {@code float}.</li>
 * <li>Declare each variation as a separate method. Overloads may share the name of the native function.</li>
 * </ul>
 *
 * <p>For example, for {@code bool SDL_SetError(char const * fmt, ...)}:</p>
 *
 * {@snippet :
 * interface SDLVarargs {
 *     SDLVarargs $ = ffmGenerate(
 *         SDLVarargs.class,
 *         ffmConfigBuilder(MethodHandles.lookup()).withFunctionProvider(SDL.getLibrary()).build()
 *     );
 *
 *     boolean SDL_SetError(String fmt, @FFMFirstVariadicArg String arg);
 *     boolean SDL_SetError(String fmt, @FFMFirstVariadicArg int count, double ratio);
 * }
 *
 * SDLVarargs.$.SDL_SetError("%s", message);
 * SDLVarargs.$.SDL_SetError("%d files, %.1f%% done", 12, 25.0);
 * }
 *
 * <p>The native function interprets every {@code %} in the format string. Format arbitrary text in Java and pass it as a {@code "%s"} argument, like the
 * first call above.</p>
 */
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.METHOD)
@Documented
public @interface UnboundVariadic {
}
