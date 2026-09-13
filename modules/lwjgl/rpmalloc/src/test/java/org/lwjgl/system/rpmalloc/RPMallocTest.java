/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 */
package org.lwjgl.system.rpmalloc;

import org.testng.annotations.*;

import java.util.concurrent.*;

import static org.lwjgl.system.rpmalloc.RPmalloc.*;

@Test
public class RPMallocTest {

    public void testInit() {
        rpmalloc_initialize(null);

        rpfree(rpmalloc(8));

        rpmalloc_finalize();
    }

    public void testInitThread() {
        rpmalloc_initialize(null);

        var threads = new Thread[8];
        var barrier = new CyclicBarrier(threads.length);

        for (var i = 0; i < threads.length; i++) {
            var t = threads[i] = new Thread(() -> {
                try {
                    barrier.await();
                } catch (Exception _) {
                }

                for (var j = 0; j < 100; j++) {
                    rpmalloc_thread_initialize();
                    rpfree(rpmalloc(8));
                    rpmalloc_thread_finalize();
                }
            });
            t.start();
        }

        for (var thread : threads) {
            try {
                thread.join(0);
            } catch (InterruptedException _) {
            }
        }

        rpmalloc_finalize();
    }

}
