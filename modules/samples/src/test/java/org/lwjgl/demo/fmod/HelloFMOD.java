/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 */
package org.lwjgl.demo.fmod;

import java.nio.*;

import static org.lwjgl.fmod.FMOD.*;
import static org.lwjgl.fmod.FMODStudio.*;
import static org.lwjgl.fmod.FSBank.*;
import static org.lwjgl.system.MemoryStack.*;
import static org.lwjgl.system.MemoryUtil.*;

public final class HelloFMOD {

    private HelloFMOD() { }

    static void main() {
        try (var stack = stackPush()) {
            var pp = stack.mallocPointer(1);

            // Test FMOD Core
            {
                check(FMOD_System_Create(pp, FMOD_VERSION));

                var fmod = pp.get(0);

                check(FMOD_System_Init(fmod, 2, 0, NULL));
                check(FMOD_System_Release(fmod));
            }

            // Test FMOD Studio
            {
                check(FMOD_Studio_System_Create(pp, FMOD_VERSION));

                var studio = pp.get(0);

                check(FMOD_Studio_System_Initialize(studio, 2, 0, 0, NULL));
                check(FMOD_Studio_System_Release(studio));
            }

            // Test FSBank
            {
                check(FSBank_Init(FSBANK_FSBVERSION_FSB5, FSBANK_INIT_NORMAL, 1, (ByteBuffer)null));

                check(FSBank_Release());
            }
        }

        // TODO: add real FMOD sample
    }

    private static void check(int result) {
        if (result != 0) {
            throw new IllegalStateException("FMOD returned error code: " + result);
        }
    }
}
