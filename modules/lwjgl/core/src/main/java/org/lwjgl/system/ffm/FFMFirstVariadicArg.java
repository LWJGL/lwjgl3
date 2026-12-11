/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 */
package org.lwjgl.system.ffm;

import java.lang.annotation.*;
import java.lang.foreign.*;

/**
 * Marks the start of the variadic arguments for a variadic function.
 *
 * <p>When used on a method, the value is the native index of the first variadic argument, including any injected parameters.</p>
 *
 * <p>When used on a parameter, the annotation value is ignored and the native index of that parameter is used.</p>
 *
 * <p>Declare variadic arguments with C default promotions applied. Use {@code int} for narrow integers, including unsigned bytes and shorts, and
 * {@code double} for floats.</p>
 *
 * @see Linker.Option#firstVariadicArg
 */
@Target({ElementType.METHOD, ElementType.PARAMETER})
@Retention(RetentionPolicy.RUNTIME)
public @interface FFMFirstVariadicArg {
    int value() default 0;
}
