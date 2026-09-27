/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 */
package org.lwjgl.demo.util.ktx;

import org.lwjgl.util.ktx.*;

import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.util.ktx.KTX.*;
import static org.testng.Assert.*;

public final class HelloKTX {

    private HelloKTX() { }

    static void main() {
        // For now just verify that both ktx and ktx_read load correctly
        System.out.println("KTX_ETC1S_DEFAULT_COMPRESSION_LEVEL = " + KTX_ETC1S_DEFAULT_COMPRESSION_LEVEL);

        assertNotEquals(KTX.getLibrary().getFunctionAddress("ktxPrintInfoForMemory"), NULL);
        assertNotEquals(KTX.getLibrary().getFunctionAddress("ktxTexture2_GetVkFormat"), NULL);

        System.out.println(KTX.getLibrary().getFunctionAddress("ktxTexture1_WriteKTX2ToMemory"));
        System.out.println(KTX.getLibrary().getFunctionAddress("ktxTexture2_CompressBasis"));

        // TODO: add real KTX sample
    }
}
