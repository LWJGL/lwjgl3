/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 */
package org.lwjgl.demo.system.linux.liburing;

import org.lwjgl.system.*;
import org.lwjgl.system.linux.*;
import org.lwjgl.system.linux.liburing.*;

import java.io.*;
import java.lang.foreign.*;
import java.lang.invoke.*;
import java.nio.*;

import static java.lang.Math.*;
import static org.lwjgl.demo.system.linux.liburing.BenchBase.*;
import static org.lwjgl.system.MemoryStack.*;
import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.libc.LibCString.*;
import static org.lwjgl.system.linux.FCNTL.*;
import static org.lwjgl.system.linux.MMAN.*;
import static org.lwjgl.system.linux.UNISTD.*;
import static org.lwjgl.system.linux.liburing.LibIOURing.*;

/**
 * Compares Java I/O to io_uring using the low-level interface.
 *
 * <p>This sample simply reads a file repeatedly to a pre-allocated buffer. It is not representative of real workloads, nor does it do a good job of showcasing
 * io_uring's advantages. However it does demonstrate a working io_uring I/O loop with advanced features, like {@code IORING_REGISTER_BUFFERS},
 * {@code IORING_REGISTER_FILES} and {@code IOSQE_ASYNC}. It is also configured with {@code IORING_SETUP_SQPOLL} (submission queue polling from a kernel thread,
 * IRQ-driven completion), which means zero syscalls in the I/O loop.</p>
 *
 * <p>This implementation uses a {@link VarHandle} to implement the appropriate atomicity/ordering semantics. Alternative, the high-level liburing interface
 * may be used, which handles memory ordering constraints internally (see {@link HelloLibURing}).</p>
 */
public final class HelloLibIOURing {

    private HelloLibIOURing() { }

    static void main(String[] args) {
        var filePath = args.length == 0 ? "modules/lwjgl/vulkan/src/templates/kotlin/vulkan/templates/VK10.kt" : args[0];

        var f = new File(filePath);
        System.out.println("Reading: " + f.getAbsolutePath());
        if (args.length == 0) {
            System.out.println("\tUse 'ant demo -Dclass=org.lwjgl.demo.system.linux.liburing.HelloLibIOURing -Dargs=<path>' to cat a different file.");
        }

        var fileLength = (int)f.length();

        benchInit(filePath, fileLength);

        benchIO(filePath, fileLength);
        benchNIO(filePath, fileLength);
        benchFRAB(filePath);
        benchLibC(filePath, fileLength);
        benchIOURing(filePath, fileLength);
    }

    private static final VarHandle VH_JAVA_INT = ValueLayout.JAVA_INT.varHandle();

    private static class SubmissionRing {
        private final MemorySegment tail;
        private final MemorySegment flags;

        private final int ringMask;

        private final IntBuffer array;

        SubmissionRing(long address, IOURingParams params) {
            tail = MemorySegment.ofAddress(address + params.sq_off().tail()).reinterpret(ValueLayout.JAVA_INT.byteSize());
            flags = MemorySegment.ofAddress(address + params.sq_off().flags()).reinterpret(ValueLayout.JAVA_INT.byteSize());

            ringMask = memGetInt(address + params.sq_off().ring_mask());
            array = memIntBuffer(address + params.sq_off().array(), memGetInt(address + params.sq_off().ring_entries()));
        }

        int getTail() {
            return (int)VH_JAVA_INT.get(tail);
        }

        int getIndex(int index) {
            return index & ringMask;
        }

        void setIndex(int index, int value) {
            array.put(index, value);
        }

        void updateTail(int tail) {
            // atomic_store_release(sqring->tail, tail);
            VH_JAVA_INT.setRelease(this.tail, 0L, tail);
        }

        boolean needsWakeup() {
            // unsigned flags = atomic_load_relaxed(sq_ring->flags);
            return ((int)VH_JAVA_INT.getOpaque(flags, 0L) & IORING_SQ_NEED_WAKEUP) != 0;
        }
    }

    private static class CompletionRing {
        private final MemorySegment head;
        private final MemorySegment tail;

        private final int ringMask;

        private final IOURingCQE.Buffer completionRingEntries;

        CompletionRing(long address, IOURingParams params) {
            head = MemorySegment.ofAddress(address + params.cq_off().head()).reinterpret(ValueLayout.JAVA_INT.byteSize());
            tail = MemorySegment.ofAddress(address + params.cq_off().tail()).reinterpret(ValueLayout.JAVA_INT.byteSize());

            ringMask = memGetInt(address + params.cq_off().ring_mask());
            completionRingEntries = IOURingCQE.create(address + params.cq_off().cqes(), memGetInt(address + params.cq_off().ring_entries()));
        }

        int getHead() {
            return (int)VH_JAVA_INT.get(head, 0L);
        }

        int getTail() {
            return (int)VH_JAVA_INT.get(tail, 0L);
        }

        IOURingCQE getEntry(int index) {
            return completionRingEntries.get(index & ringMask);
        }
    }

    private static class IOURingContainer implements AutoCloseable {
        private final int ringFD;

        private final SubmissionRing    submissionRing;
        private final IOURingSQE.Buffer submissionRingEntries;

        private final CompletionRing completionRing;

        private int registeredFiles;

        IOURingContainer(MemoryStack stack) {
            try (var frame = stack.push()) {
                var errno = frame.mallocInt(1);

                var params = IOURingParams.calloc(frame);
                params.flags(IORING_SETUP_CQSIZE | IORING_SETUP_SQPOLL);
                params.sq_thread_idle(1000);
                params.cq_entries(QUEUE_DEPTH);

                ringFD = io_uring_setup(errno, QUEUE_DEPTH, params);
                if (ringFD < 0) {
                    throw new IllegalStateException("Failed io_uring_setup: " + strerror(errno.get(0)));
                }

                /*System.out.println("io_uring features: (supported by current kernel)");
                System.out.println("------------------");
                printFeature(params, "IORING_FEAT_SINGLE_MMAP", IORING_FEAT_SINGLE_MMAP);
                printFeature(params, "IORING_FEAT_NODROP", IORING_FEAT_NODROP);
                printFeature(params, "IORING_FEAT_SUBMIT_STABLE", IORING_FEAT_SUBMIT_STABLE);
                printFeature(params, "IORING_FEAT_RW_CUR_POS", IORING_FEAT_RW_CUR_POS);
                printFeature(params, "IORING_FEAT_CUR_PERSONALITY", IORING_FEAT_CUR_PERSONALITY);
                printFeature(params, "IORING_FEAT_FAST_POLL", IORING_FEAT_FAST_POLL);
                printFeature(params, "IORING_FEAT_POLL_32BITS", IORING_FEAT_POLL_32BITS);
                printFeature(params, "IORING_FEAT_SQPOLL_NONFIXED", IORING_FEAT_SQPOLL_NONFIXED);
                printFeature(params, "IORING_FEAT_EXT_ARG", IORING_FEAT_EXT_ARG);
                printFeature(params, "IORING_FEAT_NATIVE_WORKERS", IORING_FEAT_NATIVE_WORKERS);
                printFeature(params, "IORING_FEAT_RSRC_TAGS", IORING_FEAT_RSRC_TAGS);
                System.out.println("------------------");*/

                var submissionRingSize        = params.sq_off().array() + params.sq_entries() * Integer.BYTES;
                var submissionRingEntriesSize = params.sq_entries() * IOURingSQE.SIZEOF;
                var completionRingSize        = params.cq_off().cqes() + params.cq_entries() * IOURingCQE.SIZEOF;

                if ((params.features() & IORING_FEAT_SINGLE_MMAP) != 0) {
                    if (submissionRingSize < completionRingSize) {
                        submissionRingSize = completionRingSize;
                    }
                    completionRingSize = submissionRingSize;
                }

                var submissionRingAddress        = NULL;
                var submissionRingEntriesAddress = NULL;
                var completionRingAddress        = NULL;

                try {
                    submissionRingAddress = mmap(errno, NULL, submissionRingSize, PROT_READ | PROT_WRITE, MAP_SHARED | MAP_POPULATE, ringFD, IORING_OFF_SQ_RING);
                    if (submissionRingAddress == MAP_FAILED) {
                        throw new IllegalStateException("Failed to memory map submission ring buffer: " + strerror(errno.get(0)));
                    }

                    submissionRingEntriesAddress = mmap(errno, 0, submissionRingEntriesSize, PROT_READ | PROT_WRITE, MAP_SHARED | MAP_POPULATE, ringFD, IORING_OFF_SQES);
                    if (submissionRingEntriesAddress == MAP_FAILED) {
                        throw new IllegalStateException("Failed to memory map submission ring entries: " + strerror(errno.get(0)));
                    }

                    if ((params.features() & IORING_FEAT_SINGLE_MMAP) != 0) {
                        completionRingAddress = submissionRingAddress;
                    } else {
                        completionRingAddress = mmap(errno, 0, completionRingSize, PROT_READ | PROT_WRITE, MAP_SHARED | MAP_POPULATE, ringFD, IORING_OFF_CQ_RING);
                        if (completionRingAddress == MAP_FAILED) {
                            nmunmap(NULL, submissionRingAddress, submissionRingSize);
                            throw new IllegalStateException("Failed to memory map completion ring buffer: " + strerror(errno.get(0)));
                        }
                    }
                } catch (Exception e) {
                    if (submissionRingEntriesAddress != NULL) {
                        nmunmap(NULL, submissionRingEntriesAddress, submissionRingEntriesSize);
                    }
                    if (completionRingAddress != NULL && completionRingAddress != submissionRingAddress) {
                        nmunmap(NULL, completionRingAddress, completionRingSize);
                    }
                    if (submissionRingAddress != NULL) {
                        nmunmap(NULL, submissionRingAddress, submissionRingSize);
                    }
                    throw e;
                }

                submissionRing = new SubmissionRing(submissionRingAddress, params);
                submissionRingEntries = IOURingSQE.create(submissionRingEntriesAddress, params.sq_entries());

                completionRing = new CompletionRing(completionRingAddress, params);
            }
        }

        private static void printFeature(IOURingParams params, String name, int featureBit) {
            System.out.println(name + ": " + ((params.features() & featureBit) != 0));
        }

        public void registerFile(int fileFD) {
            try (var stack = stackPush()) {
                int  opcode;
                long arg;
                if (registeredFiles == 0) {
                    arg = memAddress(stack.ints(fileFD));
                    opcode = IORING_REGISTER_FILES;
                    registeredFiles = 1;
                } else {
                    opcode = IORING_REGISTER_FILES_UPDATE;
                    arg = IOURingRSRCUpdate.calloc(stack)
                        .offset(0)
                        .data(memAddress(stack.ints(fileFD)))
                        .address();
                }

                var errno = stack.mallocInt(1);

                var ret = io_uring_register(errno, ringFD, opcode, arg, 1);
                if (ret == -1) {
                    throw new IllegalStateException("Failed to register file: " + strerror(errno.get(0)));
                }
            }
        }

        public void enter(int flags, IntBuffer errno) {
            var result = io_uring_enter(errno, ringFD, 0, 0, flags, NULL);
            if (result == -1) {
                throw new IllegalStateException("Failed io_uring_enter: " + strerror(errno.get(0)));
            }
        }

        @Override
        public void close() {
            try (var stack = stackPush()) {
                var errno = stack.mallocInt(1);
                if (UNISTD.close(errno, ringFD) != 0) {
                    System.err.println("Failed to close io_ring fd: " + strerror(errno.get(0)));
                }
            }
        }
    }

    private static void benchIOURing(String filePath, int fileLength) {
        var buffer = memAlignedAlloc(PAGE_SIZE, fileLength);

        try (
            var stack = stackPush();
            var container = new IOURingContainer(stack)
        ) {
            var errno = stack.mallocInt(1);

            try (var frame = stackPush()) {
                var IOVECS = IOVec.malloc(1, frame);
                IOVECS.get(0)
                    .iov_base(buffer)
                    .iov_len(buffer.capacity());

                if (io_uring_register(errno, container.ringFD, IORING_REGISTER_BUFFERS, IOVECS.address(), 1) == -1) {
                    throw new IllegalStateException("Failed to register buffers: " + strerror(errno.get(0)));
                }
            }

            benchIOURingInner(filePath, fileLength, container, errno, buffer);
            if (benchHashCode(buffer) != REFERENCE_HASHCODE) {
                throw new IllegalStateException();
            }

            for (var i = 0; i < WARMUP_ITERS; i++) {
                benchIOURingInner(filePath, fileLength, container, errno, buffer);
            }

            var t = System.nanoTime();
            for (var i = 0; i < BENCH_ITERS; i++) {
                benchIOURingInner(filePath, fileLength, container, errno, buffer);
            }
            t = System.nanoTime() - t;
            System.out.println("io_uring:\n\t" + (t / BENCH_ITERS));

            if (io_uring_register(errno, container.ringFD, IORING_UNREGISTER_BUFFERS, NULL, 0) == -1) {
                System.err.println("Failed to unregister buffers: " + strerror(errno.get(0)));
            }
        } finally {
            memAlignedFree(buffer);
        }
    }

    private static void benchIOURingInner(String filePath, int fileLength, IOURingContainer container, IntBuffer errno, ByteBuffer buffer) {
        var fileFD = open(errno, filePath, O_RDONLY, 0);
        if (fileFD < 0) {
            throw new IllegalStateException("Failed to open file: " + strerror(errno.get(0)));
        }
        container.registerFile(fileFD);

        var submissionRing        = container.submissionRing;
        var submissionRingEntries = container.submissionRingEntries;
        var completionRing        = container.completionRing;

        var offset    = 0;
        var submitted = 0;
        while (true) {
            // submit
            {
                if (submitted == QUEUE_DEPTH) {
                    container.enter(IORING_ENTER_SQ_WAIT, errno);
                }

                var tail     = submissionRing.getTail();
                var tailInit = tail;
                while (offset < fileLength && submitted < QUEUE_DEPTH) {
                    var bytesToRead = min(fileLength - offset, BLOCK_SIZE);

                    var addr = memAddress(buffer) + offset;

                    var index = submissionRing.getIndex(tail);
                    submissionRingEntries.get(index)
                        .flags((byte)(IOSQE_FIXED_FILE | IOSQE_ASYNC))
                        .fd(0)
                        .off(offset)
                        .opcode(IORING_OP_READ)
                        .buf_index((short)0)
                        .addr(addr)
                        .len(bytesToRead)
                        .user_data(addr);

                    submissionRing.setIndex(index, index);

                    offset += bytesToRead;
                    tail++;
                    submitted++;
                }

                if (tailInit < tail) {
                    submissionRing.updateTail(tail);
                    if (submissionRing.needsWakeup()) {
                        container.enter(IORING_ENTER_SQ_WAKEUP, errno);
                    }
                } else if (submitted == 0) {
                    break;
                }
            }

            // reap
            {
                var head     = completionRing.getHead();
                var headInit = head;
                while (submitted != 0) {
                    // atomic_load_acquire(cqring->tail)
                    if (head == (int)VH_JAVA_INT.getAcquire(completionRing.tail, 0L)) {
                        //Thread.yield();
                        break;
                    }

                    var cqe = completionRing.getEntry(head);

                    var result = cqe.res(); // result of read(2) call
                    if (result < 0) {
                        throw new IllegalStateException("Submission " + head + " failed: " + abs(cqe.res()));
                    }

                    head++;
                    submitted--;
                }

                if (headInit < head) {
                    // atomic_store_release(cqring->head, head);
                    VH_JAVA_INT.setRelease(completionRing.head, 0L, head);
                }
            }
        }

        // TODO: why super slow?
        /*if (io_uring_register(container.ringFD, IORING_UNREGISTER_FILES, NULL, 0) == -1) {
            throw new IllegalStateException("Failed to unregister file: " + strerr(getErrno()));
        }*/
        if (close(errno, fileFD) != 0) {
            System.err.println("Failed to close file fd: " + strerror(errno.get(0)));
        }
    }

}