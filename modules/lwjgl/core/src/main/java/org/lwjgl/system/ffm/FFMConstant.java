/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 */
package org.lwjgl.system.ffm;

import java.lang.annotation.*;
import java.lang.foreign.*;

/**
 * Binds a method without parameters to the value of a native constant, instead of a native function.
 *
 * <p>The symbol lookup resolves the native name of the method to the address of the constant's data, or to a pointer to the data if the method is also
 * annotated with {@link FFMAddress}. The first invocation reads the value and stores it in the binding implementation, and later invocations return the
 * stored value without accessing native memory.</p>
 *
 * <p>The data is read like a downcall return value of the same type:</p>
 * <ul>
 *     <li>a primitive type other than {@code char}, or {@link MemorySegment} for pointer values, as described by {@link FFMCLong}, {@link FFMPointer} and
 *     {@link FFMBooleanInt}</li>
 *     <li>{@code String}, for a pointer to a null-terminated string, decoded with the {@link FFMCharset} of the method</li>
 *     <li>a struct or union type, for a pointer to the struct, or for the struct itself if annotated with {@link FFMByValue}. A struct value is copied, a
 *     pointer is mapped.</li>
 * </ul>
 *
 * <p>A {@code NULL} string or struct pointer is returned as {@code null}. Binding factories do not support constants.</p>
 */
@Target(ElementType.METHOD)
@Retention(RetentionPolicy.RUNTIME)
public @interface FFMConstant {
}
