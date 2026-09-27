/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 */
package org.lwjgl.system.ffm;

import org.lwjgl.system.ffm.shared.*;
import org.testng.annotations.*;

import java.lang.foreign.*;
import java.lang.invoke.*;

import static org.lwjgl.system.ffm.FFM.*;
import static org.testng.Assert.*;

@Test
public class SharedConfigTest {

    public interface Binding {
        @FFMName("strlen")
        long length(@FFMPointer long string);
    }

    public void testSharedConfigAcrossPackages() {
        var binding = ffmGenerate(Binding.class, SharedBindings.CONFIG, MethodHandles.lookup());
        try (var arena = Arena.ofConfined()) {
            var string = arena.allocateFrom("shared configuration").address();
            assertEquals(binding.length(string), 20L);
            assertEquals(SharedBindings.BINDING.strlen(string), 20L);
            assertEquals(binding.getClass().getPackageName(), getClass().getPackageName());
            assertEquals(SharedBindings.BINDING.getClass().getPackageName(), SharedBindings.class.getPackageName());
            assertThrows(IllegalArgumentException.class, () -> binding.length(0L));
        }
    }
}
