/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 */
package org.lwjgl.system.ffm;

import java.lang.annotation.*;

/**
 * Marks a {@code MemorySegment} or {@code String} getter as sized by an integer member. Segment counts are in elements, or bytes for an opaque
 * pointer. String lengths are in UTF-16 code units for UTF-16 and bytes for the other encodings.
 *
 * <p>On a {@code String} setter parameter, suppresses the terminating null. The caller must update the count separately.</p>
 *
 * <p>Getters read the count directly from the native field. Counts narrower than 64 bits are zero-extended using the field's declared width,
 * independently of its signedness and any Java accessors. The count field does not require a getter.</p>
 */
@Target({ElementType.METHOD, ElementType.PARAMETER})
@Retention(RetentionPolicy.RUNTIME)
public @interface FFMSize {
    /** The native field name or dotted path to the count, e.g. {@code header.length}. */
    String value();
    // TODO: support multipliers
}