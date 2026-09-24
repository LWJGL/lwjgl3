/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 */
package openal.templates

import org.lwjgl.generator.*
import openal.*

val AL_SOFT_source_length = "SOFTSourceLength".nativeClassAL("SOFT_source_length") {
    ints(
        "BYTE_LENGTH_SOFT"..0x2009,
        "SAMPLE_LENGTH_SOFT"..0x200A
    )

    ints(
        "SEC_LENGTH_SOFT"..0x200B
    )
}