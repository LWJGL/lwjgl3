/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 */
package org.lwjgl.system.ffm;

import java.lang.annotation.*;
import java.lang.foreign.*;

/**
 * Marks a {@code long} parameter or return value as a C {@code long}.
 *
 * <p>Such values will be treated as 64-bit values on LP64 platforms ({@link ValueLayout#JAVA_LONG}) and 32-bit values on LLP64 platforms
 * ({@link ValueLayout#JAVA_INT}). Combine with {@link FFMUnsigned} for C {@code unsigned long} to zero-extend 32-bit values when widening to Java
 * {@code long}.</p>
 */
@Target({ElementType.METHOD, ElementType.PARAMETER})
@Retention(RetentionPolicy.RUNTIME)
public @interface FFMCLong {
}
