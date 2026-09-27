/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 */
package org.lwjgl.opencl;

import org.testng.annotations.*;

import java.util.*;

import static org.lwjgl.system.MemoryUtil.*;
import static org.testng.Assert.*;

@Test
public class CLCapabilitiesTest {

    public void testOptionalSVMCommands() {
        var ext = Set.of("cl_khr_command_buffer");
        var caps = new CLCapabilities(name -> switch (memASCII(memAddress(name))) {
            case "clCommandSVMMemcpyKHR", "clCommandSVMMemFillKHR" -> NULL;
            default -> 1L;
        }, ext);
        assertTrue(caps.cl_khr_command_buffer);
        assertEquals(caps.clCommandSVMMemcpyKHR.address(), NULL);
        assertEquals(caps.clCommandSVMMemFillKHR.address(), NULL);
        assertTrue(new CLCapabilities(caps, ext).cl_khr_command_buffer);

        caps = new CLCapabilities(name -> memASCII(memAddress(name)).equals("clCreateCommandBufferKHR") ? NULL : 1L, ext);
        assertFalse(caps.cl_khr_command_buffer);
        assertEquals(caps.clCommandSVMMemcpyKHR.address(), 1L);
        assertEquals(caps.clCommandSVMMemFillKHR.address(), 1L);
    }

}
