package org.lwjgl.jmh;

import org.openjdk.jmh.annotations.*;

import java.nio.*;
import java.util.*;

import static org.lwjgl.system.MemoryUtil.*;

@Fork(1)
@Warmup(iterations = 3, time = 1)
@Measurement(iterations = 3, time = 1)
@State(Scope.Benchmark)
public class UnsafeAccessBench {

    private static final int MAX_SIZE = 1024;
    private static final int LONGS    = MAX_SIZE / 8;

    private final long       memory = nmemAlloc(MAX_SIZE);
    private final ByteBuffer buffer = memByteBuffer(memory, MAX_SIZE);

    private final int[] indices = new int[LONGS];

    @Setup(Level.Trial)
    public void setup() {
        for (var i = 0; i < indices.length; i++) {
            indices[i] = i;
        }

        // shuffle
        var rand = new Random(7);
        for (var i = indices.length - 1; 0 < i; i--) {
            var r = rand.nextInt(i + 1);
            var v = indices[r];
            indices[r] = indices[i];
            indices[i] = v;
        }
    }

    @Fork(jvmArgsAppend = {"-XX:+UnlockDiagnosticVMOptions", "-XX:LogFile=t0_baseline.xml"})
    @Benchmark
    public long t0_baseline() {
        var LONGS = buffer.remaining() >> 3;

        var sum = 0L;
        for (var i = 0; i < LONGS; i++) {
            sum += buffer.getLong(i << 3);
        }
        return sum;
    }

    @Fork(jvmArgsAppend = {"-XX:+UnlockDiagnosticVMOptions", "-XX:LogFile=t0_baseline_random.xml"})
    @Benchmark
    public long t0_baseline_random() {
        var sum = 0L;
        for (var index : indices) {
            sum += buffer.getLong(index << 3);
        }
        return sum;
    }

    @Fork(jvmArgsAppend = {"-XX:+UnlockDiagnosticVMOptions", "-XX:LogFile=t1_unsafe.xml"})
    @Benchmark
    public long t1_unsafe() {
        var sum = 0L;
        for (var i = 0; i < LONGS; i++) {
            sum += memGetLong(memory + ((long)i << 3));
        }
        return sum;
    }

    @Fork(jvmArgsAppend = {"-XX:+UnlockDiagnosticVMOptions", "-XX:LogFile=t1_unsafe_random.xml"})
    @Benchmark
    public long t1_unsafe_random() {
        var sum = 0L;
        for (var index : indices) {
            sum += memGetLong(memory + ((long)index << 3));
        }
        return sum;
    }

    @Fork(jvmArgsAppend = {"-XX:+UnlockDiagnosticVMOptions", "-XX:LogFile=t2_buffer.xml"})
    @Benchmark
    public long t2_buffer() {
        var LONGS = buffer.capacity() >> 3;

        var sum = 0L;
        for (var i = 0; i < LONGS; i++) {
            sum += memGetLong(buffer, (long)i << 3);
        }
        return sum;
    }

    @Fork(jvmArgsAppend = {"-XX:+UnlockDiagnosticVMOptions", "-XX:LogFile=t2_buffer_random.xml"})
    @Benchmark
    public long t2_buffer_random() {
        var sum = 0L;
        for (var index : indices) {
            sum += memGetLong(buffer, (long)index << 3);
        }
        return sum;
    }

    @Fork(jvmArgsAppend = {"-XX:+UnlockDiagnosticVMOptions", "-XX:LogFile=t3_bufferIndexed.xml"})
    @Benchmark
    public long t3_bufferIndexed() {
        var LONGS = buffer.capacity() >> 3;

        var sum = 0L;
        for (var i = 0; i < LONGS; i++) {
            sum += memGetLongAtIndex(buffer, i);
        }
        return sum;
    }

    @Fork(jvmArgsAppend = {"-XX:+UnlockDiagnosticVMOptions", "-XX:LogFile=t3_bufferIndexed_random.xml"})
    @Benchmark
    public long t3_bufferIndexed_random() {
        var sum = 0L;
        for (var index : indices) {
            sum += memGetLongAtIndex(buffer, index);
        }
        return sum;
    }

}
