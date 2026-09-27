/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 */
package org.lwjgl.system.ffm;

import org.jspecify.annotations.*;
import org.lwjgl.system.ffm.shared.*;
import org.testng.annotations.*;

import java.lang.foreign.*;
import java.lang.invoke.*;

import static org.lwjgl.system.ffm.FFM.*;
import static org.testng.Assert.*;

@NullMarked
@Test
public class NestedBinderTest {

    static {
        ffmConfig(NestedBinderTest.class, SharedBindings.CONFIG);
    }

    public static class Element {
        public static final StructBinder<FFM> $;

        static {
            $ = ffmStruct(FFM.class, SharedBindings.CONFIG, MethodHandles.lookup())
                .m("value", jint)
                .m("next", opaque.p())
                .build();
        }

        public interface FFM {
            int value();
            FFM value(int value);
            @Nullable FFM next();
            FFM next(@Nullable FFM next);
        }
    }

    public static class Holder {
        public static final StructBinder<FFM> $;

        static {
            $ = ffmStruct(FFM.class, SharedBindings.CONFIG, MethodHandles.lookup())
                .m("element", Element.$)
                .m("pointer", Element.$.p())
                .build();
        }

        public interface FFM {
            Element.FFM element();
            FFM element(Element.FFM element);
            Element.@Nullable FFM pointer();
            FFM pointer(Element.@Nullable FFM pointer);
        }
    }

    public static class Choice {
        public static final UnionBinder<FFM> $ = ffmUnion(FFM.class, SharedBindings.CONFIG, MethodHandles.lookup())
            .m("number", int32_t)
            .m("real", float32)
            .build();

        public interface FFM {
            int number();
            FFM number(int number);
            float real();
            FFM real(float real);
        }
    }

    public void testEnclosingBinderAccessors() {
        try (var arena = Arena.ofConfined()) {
            var element = Element.$.allocate(arena).value(42);
            assertSame(getConfig(Element.FFM.class), SharedBindings.CONFIG);
            assertEquals(element.getClass().getPackageName(), getClass().getPackageName());
            element.next(element);
            assertEquals(element.next().value(), 42);
            element.next(null);
            assertNull(element.next());

            var holder = Holder.$.allocate(arena).element(element).pointer(element);
            assertEquals(holder.element().value(), 42);
            assertEquals(holder.pointer().value(), 42);
            holder.element().value(17);
            assertEquals(element.value(), 42);
            holder.pointer(null);
            assertNull(holder.pointer());
        }
    }

    public void testEnclosingUnionBinder() {
        try (var arena = Arena.ofConfined()) {
            var choice = Choice.$.allocate(arena).number(Float.floatToRawIntBits(1.25f));
            assertEquals(choice.real(), 1.25f);
            choice.real(2.5f);
            assertEquals(choice.number(), Float.floatToRawIntBits(2.5f));
        }
    }
}
