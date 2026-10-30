/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 */
package org.lwjgl.system.ffm;

import java.lang.annotation.*;

/**
 * Specifies that the native symbol of a method holds the address of its target, instead of being the target itself.
 *
 * <p>The symbol lookup resolves the native name to a pointer, e.g. a variable initialized with the address of a function. The address of the function, or
 * of the {@link FFMConstant constant's} data, is read from that pointer when the symbol is resolved. Pointers that the lookup resolves to {@code NULL} are
 * not read.</p>
 *
 * <p>This annotation cannot be combined with {@link FFMFunctionAddress}.</p>
 */
@Target(ElementType.METHOD)
@Retention(RetentionPolicy.RUNTIME)
public @interface FFMAddress {
}
