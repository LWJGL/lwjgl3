/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 */
package org.lwjgl.system;

import org.jspecify.annotations.*;
import org.lwjgl.system.ffm.*;

import java.lang.foreign.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.concurrent.atomic.*;

import static org.lwjgl.system.APIUtil.*;
import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.StackWalkUtil.*;
import static org.lwjgl.system.ffm.FFM.*;
import static org.lwjgl.system.libffi.LibFFI.*;

/** Provides {@link MemoryAllocator} implementations for {@link MemoryUtil} to use. */
final class MemoryManage {

    private MemoryManage() {
    }

    static MemoryAllocator getInstance() {
        var allocator = Configuration.MEMORY_ALLOCATOR.get();
        if (allocator instanceof MemoryAllocator memoryAllocator) {
            return memoryAllocator;
        }

        if (!"system".equals(allocator)) {
            List<String> allocatorClasses = new ArrayList<>(4);

            if (allocator == null) {
                allocatorClasses.add("org.lwjgl.system.mimalloc.mimalloc$Allocator");
                allocatorClasses.add("org.lwjgl.system.rpmalloc.RPmalloc$Allocator");
                allocatorClasses.add("org.lwjgl.system.jemalloc.JEmalloc$Allocator");
            } else {
                var name = allocator.toString();
                switch (name) {
                    case "mimalloc" -> allocatorClasses.add("org.lwjgl.system.mimalloc.mimalloc$Allocator");
                    case "rpmalloc" -> allocatorClasses.add("org.lwjgl.system.rpmalloc.RPmalloc$Allocator");
                    case "jemalloc" -> allocatorClasses.add("org.lwjgl.system.jemalloc.JEmalloc$Allocator");
                    default -> allocatorClasses.add(name);
                }
            }

            for (var allocatorClass : allocatorClasses) {
                try {
                    return (MemoryAllocator)Class.forName(allocatorClass)
                        .getDeclaredConstructor()
                        .newInstance();
                } catch (Throwable t) {
                    if (Checks.DEBUG && (allocator != null || !(t instanceof ClassNotFoundException))) {
                        t.printStackTrace(DEBUG_STREAM);
                        if (t.getCause() != null) {
                            t.getCause().printStackTrace(DEBUG_STREAM);
                        }
                    }
                    apiLog(String.format("Warning: Failed to instantiate memory allocator: %s", allocatorClass));
                }
            }
            apiLogMore("Using the system default.");
        }

        return new StdlibAllocator();
    }

    /**
     * The memory allocator of the C standard library.
     *
     * <p>{@code malloc}, {@code calloc}, {@code realloc}, and {@code free} are resolved with {@link Linker#defaultLookup}: libc on Linux and FreeBSD,
     * libSystem on macOS and the Universal CRT on Windows. {@code aligned_alloc} and {@code aligned_free} are implemented by the core library (see
     * {@code MemoryAccessJNI}).</p>
     */
    private static final class StdlibAllocator implements MemoryAllocator {

        private static final SymbolLookup LOOKUP = name -> switch (name) {
            case "aligned_alloc" -> Optional.of(MemorySegment.ofAddress(MemoryAccessJNI.aligned_alloc));
            case "aligned_free" -> Optional.of(MemorySegment.ofAddress(MemoryAccessJNI.aligned_free));
            default -> Linker.nativeLinker().defaultLookup().find(name);
        };

        interface LibC {
            LibC $ = ffmGenerate(LibC.class, CoreNative.LazyInit.BINDER_CONFIG.withSymbolLookup(LOOKUP));

            @FFMPointer long malloc(long size);
            @FFMPointer long calloc(long num, long size);
            @FFMPointer long realloc(@FFMNullable @FFMPointer long ptr, long size);
            void free(@FFMNullable @FFMPointer long ptr);
            @FFMPointer long aligned_alloc(long alignment, long size);
            void aligned_free(@FFMNullable @FFMPointer long ptr);
        }

        private static final long
            MALLOC  = address("malloc"),
            CALLOC  = address("calloc"),
            REALLOC = address("realloc"),
            FREE    = address("free");

        private static long address(String name) {
            return LOOKUP.findOrThrow(name).address();
        }

        @Override public long getMalloc()                              { return MALLOC; }
        @Override public long getCalloc()                              { return CALLOC; }
        @Override public long getRealloc()                             { return REALLOC; }
        @Override public long getFree()                                { return FREE; }
        @Override public long getAlignedAlloc()                        { return MemoryAccessJNI.aligned_alloc; }
        @Override public long getAlignedFree()                         { return MemoryAccessJNI.aligned_free; }

        @Override public long malloc(long size)                        { return LibC.$.malloc(size); }
        @Override public long calloc(long num, long size)              { return LibC.$.calloc(num, size); }
        @Override public long realloc(long ptr, long size)             { return LibC.$.realloc(ptr, size); }
        @Override public void free(long ptr)                           { LibC.$.free(ptr); }
        @Override public long aligned_alloc(long alignment, long size) { return LibC.$.aligned_alloc(alignment, size); }
        @Override public void aligned_free(long ptr)                   { LibC.$.aligned_free(ptr); }

    }

    /** Wraps a MemoryAllocator to track allocations and detect memory leaks. */
    static class DebugAllocator implements MemoryAllocator {

        private static final ConcurrentMap<Allocation, Allocation> ALLOCATIONS = new ConcurrentHashMap<>();
        private static final ConcurrentMap<Long, String>           THREADS     = new ConcurrentHashMap<>();

        private final MemoryAllocator allocator;

        private final long[] callbacks;

        DebugAllocator(MemoryAllocator allocator) {
            this.allocator = allocator;

            this.callbacks = new long[] {
                ((CallbackPP)this::malloc).address(),
                ((CallbackPPP)this::calloc).address(),
                ((CallbackPPP)this::realloc).address(),
                ((CallbackIV)this::free).address(),
                ((CallbackPPP)this::aligned_alloc).address(),
                ((CallbackIV)this::aligned_free).address()
            };

            Runtime.getRuntime().addShutdownHook(new Thread(() -> {
                for (var callback : callbacks) {
                    Callback.free(callback);
                }

                if (ALLOCATIONS.isEmpty()) {
                    return;
                }

                var missingStacktrace = false;
                for (var allocation : ALLOCATIONS.keySet()) {
                    var sb = new StringBuilder(512);

                    sb
                        .append("[LWJGL] ")
                        .append(allocation.size)
                        .append(" bytes leaked, thread ")
                        .append(allocation.threadId)
                        .append(" (")
                        .append(THREADS.get(allocation.threadId))
                        .append("), address: 0x")
                        .append(Long.toHexString(allocation.address).toUpperCase())
                        .append("\n");

                    var stackTrace = allocation.getElements();
                    if (stackTrace != null) {
                        for (var el : stackTrace) {
                            sb
                                .append("\tat ")
                                .append(el)
                                .append("\n");
                        }
                    } else {
                        missingStacktrace = true;
                    }

                    DEBUG_STREAM.print(sb);
                }

                if (missingStacktrace) {
                    DEBUG_STREAM.print("[LWJGL] Reminder: disable Configuration.DEBUG_MEMORY_ALLOCATOR_FAST to get stacktraces of leaking allocations.\n");
                }
            }));
        }

        @FunctionalInterface
        public interface CallbackPP extends CallbackI {
            Callback.Descriptor DESCRIPTOR = new Callback.Descriptor(CallbackPP.class, MethodHandles.lookup(), apiCreateCIF(ffi_type_pointer, ffi_type_pointer));
            @Override default Callback.Descriptor getDescriptor() { return DESCRIPTOR; }
            @Override default void callback(long ret, long args) {
                long size = memGetAddress(memGetAddress(args));
                memPutAddress(ret, invoke(size));
            }
            long invoke(long size);
        }

        @FunctionalInterface
        public interface CallbackPPP extends CallbackI {
            Callback.Descriptor DESCRIPTOR = new Callback.Descriptor(CallbackPPP.class, MethodHandles.lookup(), apiCreateCIF(ffi_type_pointer, ffi_type_pointer, ffi_type_pointer));
            @Override default Callback.Descriptor getDescriptor() { return DESCRIPTOR; }
            @Override default void callback(long ret, long args) {
                long num  = memGetAddress(memGetAddress(args));
                long size = memGetAddress(memGetAddress(args + POINTER_SIZE));
                memPutAddress(ret, invoke(num, size));
            }
            long invoke(long num, long size);
        }

        @FunctionalInterface
        public interface CallbackIV extends CallbackI {
            Callback.Descriptor DESCRIPTOR = new Callback.Descriptor(CallbackIV.class, MethodHandles.lookup(), apiCreateCIF(ffi_type_void, ffi_type_pointer));
            @Override default Callback.Descriptor getDescriptor() { return DESCRIPTOR; }
            @Override default void callback(long ret, long args) {
                long ptr = memGetAddress(memGetAddress(args));
                invoke(ptr);
            }
            void invoke(long ptr);
        }

        @Override public long getMalloc()       { return callbacks[0]; }
        @Override public long getCalloc()       { return callbacks[1]; }
        @Override public long getRealloc()      { return callbacks[2]; }
        @Override public long getFree()         { return callbacks[3]; }
        @Override public long getAlignedAlloc() { return callbacks[4]; }
        @Override public long getAlignedFree()  { return callbacks[5]; }

        @Override public long malloc(long size) {
            return track(allocator.malloc(size), size);
        }

        @Override
        public long calloc(long num, long size) {
            return track(allocator.calloc(num, size), num * size);
        }

        @Override
        public long realloc(long ptr, long size) {
            /*
            realloc semantics:
            a) if size == 0 and ptr != NULL => free(ptr), return NULL
            b) if size != 0 and ptr == NULL => malloc(size), return new address
            c) if ptr != NULL and size < oldSize =>
                1) reduce size, return ptr
                2) malloc new address, memcpy, free(ptr), return new address
            d) if ptr != NULL and oldSize < size =>
                1) expand size, return ptr
                2) malloc new address, memcpy, free(ptr), return new address
                3) malloc fails, return NULL
             */

            var oldSize = untrack(ptr);

            var address = allocator.realloc(ptr, size);

            if (address != NULL) {
                track(address, size);
            } else if (size != 0L) {
                track(ptr, oldSize); // d3
            }

            return address;
        }

        @Override
        public void free(long ptr) {
            untrack(ptr);
            allocator.free(ptr);
        }

        @Override
        public long aligned_alloc(long alignment, long size) {
            return track(allocator.aligned_alloc(alignment, size), size);
        }

        @Override
        public void aligned_free(long ptr) {
            untrack(ptr);
            allocator.aligned_free(ptr);
        }

        static long track(long address, long size) {
            if (address != NULL) {
                var t = Thread.currentThread();
                THREADS.putIfAbsent(t.threadId(), t.getName());

                var allocationNew = new Allocation(
                    address,
                    size,
                    t.threadId(),
                    Configuration.DEBUG_MEMORY_ALLOCATOR_FAST.get(false) ? null : stackWalkGetTrace()
                );

                var allocationOld = ALLOCATIONS.put(allocationNew, allocationNew);
                if (allocationOld != null) {
                    trackAbort(address, allocationOld, allocationNew);
                }
            }

            return address;
        }
        private static void trackAbort(long address, Allocation allocationOld, Allocation allocationNew) {
            var addressHex = Long.toHexString(address).toUpperCase();

            trackAbortPrint(allocationOld, "Old", addressHex);
            trackAbortPrint(allocationNew, "New", addressHex);

            throw new IllegalStateException("The memory address specified is already being tracked: 0x" + addressHex);
        }
        private static void trackAbortPrint(Allocation allocation, String name, String address) {
            var sb = new StringBuilder(512);

            sb
                .append("[LWJGL] ")
                .append(name)
                .append(" allocation with size ")
                .append(allocation.size)
                .append(", thread ")
                .append(allocation.threadId)
                .append(" (")
                .append(THREADS.get(allocation.threadId))
                .append("), address: 0x")
                .append(address)
                .append("\n");

            var stackTrace = allocation.getElements();
            if (stackTrace != null) {
                for (var el : stackTrace) {
                    sb
                        .append("\tat ")
                        .append(el)
                        .append("\n");
                }
            }

            DEBUG_STREAM.print(sb);
        }

        static long untrack(long address) {
            if (address == NULL) {
                return 0L;
            }

            var allocation = ALLOCATIONS.remove(new Allocation(address, 0L, NULL, null));
            if (allocation == null) {
                throw untrackAbort(address);
            }

            return allocation.size;
        }
        private static IllegalStateException untrackAbort(long address) {
            var addressHex = Long.toHexString(address).toUpperCase();

            return new IllegalStateException("The memory address specified is not being tracked: 0x" + addressHex);
        }

        private record Allocation(
            long address,
            long size,
            long threadId,
            StackWalker.StackFrame @Nullable [] stacktrace
        ) {
            private StackTraceElement @Nullable [] getElements() {
                return stacktrace == null ? null : stackWalkArray(stacktrace);
            }
            @Override public boolean equals(Object obj) {
                return this == obj || (obj instanceof Allocation allocation && this.address == allocation.address);
            }
            @Override public int hashCode() {
                return Long.hashCode(address);
            }
        }

        static void report(MemoryAllocationReport report) {
            for (var allocation : ALLOCATIONS.keySet()) {
                report.invoke(allocation.address, allocation.size, allocation.threadId, THREADS.get(allocation.threadId), allocation.getElements());
            }
        }

        private static <T> void aggregate(T t, long size, Map<T, AtomicLong> map) {
            var node = map.computeIfAbsent(t, _ -> new AtomicLong());
            node.set(node.get() + size);
        }

        static void report(
            MemoryAllocationReport report,
            MemoryAllocationReport.Aggregate groupByStackTrace,
            boolean groupByThread
        ) {
            switch (groupByStackTrace) {
                case ALL -> reportAll(report, groupByThread);
                case GROUP_BY_METHOD -> reportByMethod(report, groupByThread);
                case GROUP_BY_STACKTRACE -> reportByStacktrace(report, groupByThread);
            }
        }
        private static void reportAll(MemoryAllocationReport report, boolean groupByThread) {
            if (groupByThread) {
                Map<Long, AtomicLong> mapThread = new HashMap<>();
                for (var allocation : ALLOCATIONS.values()) {
                    aggregate(allocation.threadId, allocation.size, mapThread);
                }
                for (var entry : mapThread.entrySet()) {
                    report.invoke(NULL, entry.getValue().get(), entry.getKey(), THREADS.get(entry.getKey()), (StackTraceElement[])null);
                }
            } else {
                var total = 0L;
                for (var allocation : ALLOCATIONS.values()) {
                    total += allocation.size;
                }
                report.invoke(NULL, total, NULL, null, (StackTraceElement[])null);
            }
        }
        private static void reportByMethod(MemoryAllocationReport report, boolean groupByThread) {
            // Group by stackTrace[0]
            if (groupByThread) {
                Map<Long, Map<StackTraceElement, AtomicLong>> mapThreadMethod = new HashMap<>();
                for (var allocation : ALLOCATIONS.keySet()) {
                    var elements = allocation.getElements();
                    if (elements != null) {
                        var mapMethod = mapThreadMethod.computeIfAbsent(allocation.threadId, _ -> new HashMap<>());
                        aggregate(elements[0], allocation.size, mapMethod);
                    }
                }

                for (var tms : mapThreadMethod.entrySet()) {
                    long threadId   = tms.getKey();
                    var  threadName = THREADS.get(threadId);
                    for (var ms : tms.getValue().entrySet()) {
                        report.invoke(NULL, ms.getValue().get(), threadId, threadName, ms.getKey());
                    }
                }
            } else {
                Map<StackTraceElement, AtomicLong> mapMethod = new HashMap<>();
                for (var allocation : ALLOCATIONS.keySet()) {
                    var elements = allocation.getElements();
                    if (elements != null) {
                        aggregate(elements[0], allocation.size, mapMethod);
                    }
                }
                for (var ms : mapMethod.entrySet()) {
                    report.invoke(NULL, ms.getValue().get(), NULL, null, ms.getKey());
                }
            }
        }
        private static void reportByStacktrace(MemoryAllocationReport report, boolean groupByThread) {
            // Group by stackTrace[]
            if (groupByThread) {
                Map<Long, Map<AllocationKey, AtomicLong>> mapThreadStackTrace = new HashMap<>();
                for (var allocation : ALLOCATIONS.keySet()) {
                    var elements = allocation.getElements();
                    if (elements != null) {
                        var mapStackTrace = mapThreadStackTrace.computeIfAbsent(allocation.threadId, _ -> new HashMap<>());
                        aggregate(new AllocationKey(elements), allocation.size, mapStackTrace);
                    }

                }

                for (var tss : mapThreadStackTrace.entrySet()) {
                    long threadId = tss.getKey();
                    for (var ss : tss.getValue().entrySet()) {
                        report.invoke(NULL, ss.getValue().get(), threadId, THREADS.get(threadId), ss.getKey().elements);
                    }
                }
            } else {
                Map<AllocationKey, AtomicLong> mapStackTrace = new HashMap<>();
                for (var allocation : ALLOCATIONS.keySet()) {
                    var elements = allocation.getElements();
                    if (elements != null) {
                        aggregate(new AllocationKey(elements), allocation.size, mapStackTrace);
                    }
                }
                for (var ss : mapStackTrace.entrySet()) {
                    report.invoke(NULL, ss.getValue().get(), NULL, null, ss.getKey().elements);
                }
            }
        }
        // Used by GROUP_BY_STACKTRACE only.
        private record AllocationKey(StackTraceElement[] elements) {
            @Override public boolean equals(Object obj) {
                return this == obj || (obj instanceof AllocationKey key && Arrays.equals(elements, key.elements));
            }
            @Override public int hashCode() {
                return Arrays.hashCode(elements);
            }
        }

    }

}