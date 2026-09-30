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

/** The bootstrapping methods define the generated classes with the lookup of their configuration, unless they are given a lookup. */
@Test
public class LookupTest {

    private static final String THIS_PACKAGE   = LookupTest.class.getPackageName();
    private static final String CONFIG_PACKAGE = SharedBindings.class.getPackageName();

    public interface Binding {
        @FFMName("strlen")
        long length(@FFMPointer long string);
    }

    @FunctionalInterface
    public interface Callback {
        int invoke(int value);
    }

    public static class DefaultUnion {
        public static final UnionBinder<FFM> $ = ffmUnion(FFM.class, MethodHandles.lookup())
            .m("number", int32_t)
            .m("real", float32)
            .build();

        public interface FFM {
            int number();
            FFM number(int number);
            float real();
        }
    }

    public static class ConfigUnion {
        public static final UnionBinder<FFM> $ = ffmUnion(FFM.class, SharedBindings.CONFIG)
            .m("number", int32_t)
            .m("real", float32)
            .build();

        public interface FFM {
            int number();
            FFM number(int number);
            float real();
        }
    }

    public void testFactory() {
        var defaultConfig = ffmGenerateFactory(Binding.class, MethodHandles.lookup());
        var sharedConfig  = ffmGenerateFactory(Binding.class, SharedBindings.CONFIG);

        var libc = Linker.nativeLinker().defaultLookup();
        try (var arena = Arena.ofConfined()) {
            var string = arena.allocateFrom("lookup").address();
            for (var factory : new BindingFactory<?>[] { defaultConfig, sharedConfig }) {
                assertEquals(((Binding)factory.create(libc)).length(string), 6L);
            }
        }

        assertEquals(defaultConfig.create(libc).getClass().getPackageName(), THIS_PACKAGE);
        assertEquals(sharedConfig.create(libc).getClass().getPackageName(), CONFIG_PACKAGE);
    }

    public void testUpcall() throws Throwable {
        var defaultConfig = ffmUpcall(Callback.class, MethodHandles.lookup());
        var sharedConfig  = ffmUpcall(Callback.class, SharedBindings.CONFIG);
        var ownLookup     = ffmUpcall(Callback.class, SharedBindings.CONFIG, MethodHandles.lookup());

        try (var arena = Arena.ofConfined()) {
            for (var binder : new UpcallBinder<?>[] { defaultConfig, sharedConfig, ownLookup }) {
                @SuppressWarnings("unchecked")
                var stub = ((UpcallBinder<Callback>)binder).allocate(arena, value -> value * 2);
                var call = Linker.nativeLinker().downcallHandle(stub, binder.descriptor());
                assertEquals(call.invokeWithArguments(21), 42);
            }
        }

        assertEquals(defaultConfig.getClass().getPackageName(), THIS_PACKAGE);
        assertEquals(sharedConfig.getClass().getPackageName(), CONFIG_PACKAGE);
        assertEquals(ownLookup.getClass().getPackageName(), THIS_PACKAGE);
    }

    public void testUnion() {
        try (var arena = Arena.ofConfined()) {
            assertEquals(DefaultUnion.$.allocate(arena).number(Float.floatToRawIntBits(1.25f)).real(), 1.25f);
            assertEquals(ConfigUnion.$.allocate(arena).number(Float.floatToRawIntBits(2.5f)).real(), 2.5f);
        }

        assertEquals(DefaultUnion.$.getClass().getPackageName(), THIS_PACKAGE);
        assertEquals(ConfigUnion.$.getClass().getPackageName(), CONFIG_PACKAGE);
    }
}
