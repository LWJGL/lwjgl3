/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 */
package org.lwjgl.system.ffm;

import java.lang.annotation.*;

/**
 * Marks the final struct parameter of a legacy callback method as the native by-value return value.
 *
 * <p>The annotated parameter is not a native argument. Its struct type supplies the native return layout, and the upcall wrapper passes a view of the
 * return storage to the Java callback method.</p>
 */
@Target(ElementType.PARAMETER)
@Retention(RetentionPolicy.RUNTIME)
public @interface FFMUpcallReturn {
}
