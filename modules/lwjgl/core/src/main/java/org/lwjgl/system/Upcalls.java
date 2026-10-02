/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 */
package org.lwjgl.system;

import org.jspecify.annotations.*;
import org.lwjgl.system.ffm.*;

import java.lang.foreign.*;
import java.util.concurrent.*;
import java.util.function.*;

import static org.lwjgl.system.APIUtil.*;
import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

/**
 * Support for dynamically created native functions that call into Java code.
 *
 * <p>Callbacks use native resources and must be explicitly freed when no longer used.</p>
 */
public final class Upcalls {

    private static final boolean DEBUG_ALLOCATOR = Configuration.DEBUG_MEMORY_ALLOCATOR.get(false);

    private record Upcall(
        @Nullable Arena arena,
        Callback callback
    ) { }

    private static final ConcurrentHashMap<Long, Upcall> UPCALL_REGISTRY = new ConcurrentHashMap<>();

    private sealed interface ArenaType {
        Arena create();
        boolean isCloseable();

        final class Auto implements ArenaType {
            @Override public Arena create()        { return Arena.ofAuto(); }
            @Override public boolean isCloseable() { return false; }
        }

        final class Confined implements ArenaType {
            @Override public Arena create()        { return Arena.ofConfined(); }
            @Override public boolean isCloseable() { return true; }
        }

        final class Shared implements ArenaType {
            @Override public Arena create()        { return Arena.ofShared(); }
            @Override public boolean isCloseable() { return true; }
        }
    }

    private static final ArenaType ARENA_TYPE = switch (Configuration.FFM_UPCALL_ARENA.get("auto")) {
        case "auto" -> new ArenaType.Auto();
        case "confined" -> new ArenaType.Confined();
        case "shared" -> new ArenaType.Shared();
        default -> throw new IllegalArgumentException("Unsupported arena type specified: " + Configuration.FFM_UPCALL_ARENA.get());
    };

    private static final Arena UNBOUND_ARENA = Arena.ofConfined();

    static {
        apiLog("FFM upcalls enabled");
        apiLogMore("Arena: " + Configuration.FFM_UPCALL_ARENA.get("auto"));
        apiLogMore("Registry: ConcurrentHashMap");
        MemoryUtil.getAllocator();
    }

    private Upcalls() {
    }

    /**
     * Returns the original {@code Callback} instance associated with the specified function pointer.
     *
     * @param functionPointer a function pointer
     * @param <T>             the {@code Callback} instance type
     *
     * @return the original {@code Callback} instance
     */
    @SuppressWarnings("unchecked")
    public static <T extends Callback> T get(long functionPointer) {
        return (T)UPCALL_REGISTRY.get(functionPointer).callback;
    }

    /** Like {@link #get}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    public static <T extends Callback> @Nullable T getSafe(long functionPointer) {
        return functionPointer == NULL ? null : get(functionPointer);
    }

    /** Frees any resources held by the specified function pointer. */
    public static void free(long functionPointer) {
        if (DEBUG_ALLOCATOR) {
            MemoryManage.DebugAllocator.untrack(functionPointer);
        }

        var upcall = UPCALL_REGISTRY.remove(functionPointer);
        if (ARENA_TYPE.isCloseable() && upcall != null && upcall.arena != null) {
            upcall.arena.close();
        }
    }

    static long create(UpcallBinder<?> binder, Callback instance) {
        var scopedArena = ffmScopedArena().orElse(UNBOUND_ARENA);
        var arena = scopedArena != UNBOUND_ARENA
            ? scopedArena
            : ARENA_TYPE.create();

        var descriptor = binder.descriptor();
        Consumer<Throwable> handler = Configuration.FFM_UPCALL_EXCEPTION_CATCH.get(true) ? Upcalls::wrapException : null;
        var upcall = Linker.nativeLinker().upcallStub(binder.bind(instance, arena, handler), descriptor, arena);

        if (DEBUG_ALLOCATOR) {
            /*
            AI estimations based on HotSpot code analysis:

            x86_64 : about 1.3-1.4   KiB persistent per stub, plus one JNI global handle.
            aarch64: about 1.15-1.25 KiB persistent per stub, plus one JNI global handle.
             */
            MemoryManage.DebugAllocator.track(upcall.address(), 1024L); // underestimated, but roughly accurate
        }

        UPCALL_REGISTRY.put(upcall.address(), new Upcall(scopedArena == UNBOUND_ARENA ? arena : null, instance));

        return upcall.address();
    }

    @SuppressWarnings("unchecked")
    @Nullable
    private static Consumer<Throwable> getUncaughtExceptionHandlerInstance(Object handler) {
        var className = handler.toString();
        try {
            return (Consumer<Throwable>)Class
                .forName(className)
                .getConstructor()
                .newInstance();
        } catch (Throwable t) {
            if (Checks.DEBUG) {
                t.printStackTrace(DEBUG_STREAM);
            }
            apiLog(String.format("Warning: Failed to instantiate uncaught exception handler: %s. Using the default.", className));
            return null;
        }
    }

    @SuppressWarnings("unchecked")
    private static void wrapException(Throwable t) {
        var handler = Configuration.FFM_UPCALL_EXCEPTION_HANDLER.get();

        if (handler != null && !"default".equals(handler)) {
            if (handler instanceof Consumer<?> consumer) {
                ((Consumer<Throwable>)consumer).accept(t);
                return;
            }

            var consumer = getUncaughtExceptionHandlerInstance(handler);
            if (consumer != null) {
                consumer.accept(t);
                return;
            }
        }

        DEBUG_STREAM.println("[LWJGL] Unhandled exception in callback:");
        t.printStackTrace(DEBUG_STREAM);
    }
}
