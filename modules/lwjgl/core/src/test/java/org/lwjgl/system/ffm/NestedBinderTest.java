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

    @FunctionalInterface
    public interface Callback {
        UpcallBinder<Callback> $ = ffmUpcall(Callback.class);

        void invoke();
    }

    public void testUnregisteredBinders() {
        var config = SharedBindings.CONFIG;
        // Building a binder does not register its field.
        assertNotNull(Holder.$);
        assertNotNull(Choice.$);
        assertNotNull(Callback.$);

        var struct = expectThrows(NullPointerException.class, () -> config.getStructBinder(Holder.FFM.class));
        var union  = expectThrows(NullPointerException.class, () -> config.getUnionBinder(Choice.FFM.class));
        var upcall = expectThrows(NullPointerException.class, () -> config.getUpcallBinder(Callback.class));
        assertEquals(struct.getMessage(), "No binder registered for " + Holder.FFM.class.getName());
        assertEquals(union.getMessage(), "No binder registered for " + Choice.FFM.class.getName());
        assertEquals(upcall.getMessage(), "No binder registered for " + Callback.class.getName());
    }

    public interface Parent {
        StructBinder<Parent> $ = ffmStruct(Parent.class).m("child", opaque.p()).build();

        @Nullable Child child();
        Parent child(@Nullable Child child);
    }

    public interface Child {
        StructBinder<Child> $ = ffmStruct(Child.class).m("parent", opaque.p()).build();

        @Nullable Parent parent();
        Child parent(@Nullable Parent parent);
    }

    public void testMutuallyRecursiveStructs() {
        var config = SharedBindings.CONFIG;
        try (var arena = Arena.ofConfined()) {
            var parent = Parent.$.allocate(arena);
            assertTrue(config.hasBinder(Child.class));
            var childBinder = config.getStructBinder(Child.class);
            assertSame(childBinder, Child.$);
            assertSame(config.getStructBinder(Parent.class), Parent.$);

            var child = childBinder.allocate(arena);
            parent.child(child);
            child.parent(parent);
            assertEquals(Parent.$.addressOf(parent.child().parent()), Parent.$.addressOf(parent));
            assertEquals(Child.$.addressOf(child.parent().child()), Child.$.addressOf(child));

            child.parent(null);
            assertNull(parent.child().parent());
            parent.child(null);
            assertNull(parent.child());
        }
    }

    public interface TypedParent {
        StructBinder<TypedParent> $ = ffmStruct(TypedParent.class)
            .m("child", ffmStruct().m("parent", opaque.p()).build().p())
            .build();

        TypedChild child();
    }

    public interface TypedChild {
        StructBinder<TypedChild> $ = ffmStruct(TypedChild.class)
            .m("parent", ffmStruct().m("child", opaque.p()).build().p())
            .build();

        TypedParent parent();
    }

    public interface Root {
        StructBinder<Root> $ = ffmStruct(Root.class).m("parent", opaque.p()).build();

        TypedParent parent();
    }

    public void testTypedPointerInitializationCycle() {
        var config = SharedBindings.CONFIG;
        try (var arena = Arena.ofConfined()) {
            var root = Root.$.allocate(arena);
            assertFalse(config.hasBinder(Root.class));
            assertTrue(config.hasBinder(TypedParent.class));

            var error = expectThrows(ExceptionInInitializerError.class, () -> config.getStructBinder(TypedParent.class));
            assertTrue(error.getCause() instanceof IllegalStateException);
            var message = error.getCause().getMessage();
            assertTrue(message.contains(TypedParent.class.getName() + ".$"), message);
            assertTrue(message.contains("opaque.p()"), message);

            assertTrue(config.hasBinder(TypedParent.class));
            assertThrows(NoClassDefFoundError.class, () -> config.getStructBinder(TypedParent.class));
            assertThrows(NoClassDefFoundError.class, root::parent);
        }
    }

    public static class ListNode {
        // Both binders are on the same class. The first one cannot read the second field during initialization.
        public static final UnionBinder<Link> LINK = ffmUnion(Link.class).m("node", opaque.p()).build();
        public static final StructBinder<Node> NODE = ffmStruct(Node.class).m("link", opaque.p()).build();

        public interface Link {
            Node node();
            Link node(Node node);
        }

        public interface Node {
            Link link();
            Node link(Link link);
        }
    }

    public void testMutuallyRecursiveEnclosingBinders() {
        try (var arena = Arena.ofConfined()) {
            var link = ListNode.LINK.allocate(arena);
            var node = ListNode.NODE.allocate(arena).link(link);
            link.node(node);
            assertEquals(ListNode.LINK.addressOf(link.node().link()), ListNode.LINK.addressOf(link));
            assertSame(SharedBindings.CONFIG.getUnionBinder(ListNode.Link.class), ListNode.LINK);
            assertSame(SharedBindings.CONFIG.getStructBinder(ListNode.Node.class), ListNode.NODE);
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
