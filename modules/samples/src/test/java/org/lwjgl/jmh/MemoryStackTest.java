/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 */
package org.lwjgl.jmh;

import org.lwjgl.system.*;
import org.openjdk.jmh.annotations.*;
import org.openjdk.jmh.infra.*;

import static org.lwjgl.system.MemoryStack.*;

/** Measures the cost of the {@link MemoryStack} thread-local lookup. */
public class MemoryStackTest {

    @State(Scope.Thread)
    public static class ThreadState {
        private final MemoryStack stack = MemoryStack.create(32 * 1024);
    }

    @Benchmark
    public void stackParam(Blackhole bh, ThreadState state) {
        try (var stack = state.stack.push()) {
            var fp = stack.mallocFloat(1);
            bh.consume(fp.get(0));
        }
    }

    @Benchmark
    public void stackTL(Blackhole bh) {
        try (var stack = stackPush()) {
            var fp = stack.mallocFloat(1);
            bh.consume(fp.get(0));
        }
    }

}
