/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 */
package org.lwjgl.system.ffm;

import java.lang.annotation.*;

/**
 * Marks a {@code byte} parameter or return value as a plain C {@code char}. Its signedness depends on the target platform.
 * Use an unannotated {@code byte} for {@code signed char} and {@link FFMUnsigned} for {@code unsigned char}.
 */
@Target({ElementType.METHOD, ElementType.PARAMETER})
@Retention(RetentionPolicy.RUNTIME)
public @interface FFMCChar {
}
