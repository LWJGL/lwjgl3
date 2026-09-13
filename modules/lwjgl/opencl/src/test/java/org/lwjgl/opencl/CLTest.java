/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 */
package org.lwjgl.opencl;

import org.jspecify.annotations.*;
import org.lwjgl.*;
import org.lwjgl.system.*;
import org.testng.*;
import org.testng.annotations.*;

import java.nio.*;
import java.util.concurrent.*;

import static org.lwjgl.opencl.CL11.*;
import static org.lwjgl.system.MemoryStack.*;
import static org.lwjgl.system.MemoryUtil.*;
import static org.testng.Assert.*;

@Test(singleThreaded = true)
public class CLTest {

    private static @Nullable CLContextCallback CONTEXT_CALLBACK;

    @BeforeClass
    private void createCL() {
        Configuration.OPENCL_EXPLICIT_INIT.set(true);
        try {
            testLifecycle();
        } catch (Throwable t) {
            throw new SkipException("Skipped because OpenCL initialization failed [" + t.getMessage() + "]");
        }
    }

    public void testLifecycle() {
        try {
            CL.create();

            try (var stack = stackPush()) {
                var pi = stack.mallocInt(1);
                checkCLError(clGetPlatformIDs(null, pi));
                assertNotEquals(pi.get(0), 0);

                var platforms = stack.mallocPointer(pi.get(0));
                checkCLError(clGetPlatformIDs(platforms, null));

                for (var i = 0; i < platforms.capacity(); i++) {
                    var platform = platforms.get(0);

                    checkCLError(clGetDeviceIDs(platform, CL_DEVICE_TYPE_ALL, null, pi));
                    assertNotEquals(pi.get(0), 0);
                }
            }
        } finally {
            CL.destroy();
        }
    }

    private interface ContextTest {
        void test(long platform, PointerBuffer ctxProps, long device);
    }

    private static void contextTest(ContextTest test) {
        CONTEXT_CALLBACK = CLContextCallback.create((errinfo, _, _, _) -> {
            System.err.println("[LWJGL] cl_context_callback");
            System.err.println("\tInfo: " + memUTF8(errinfo));
        });

        try {
            CL.create();

            try (var stack = stackPush()) {
                var pi = stack.mallocInt(1);
                checkCLError(clGetPlatformIDs(null, pi));

                var platforms = stack.mallocPointer(pi.get(0));
                checkCLError(clGetPlatformIDs(platforms, null));

                for (var i = 0; i < platforms.capacity(); i++) {
                    var platform = platforms.get(0);

                    checkCLError(clGetDeviceIDs(platform, CL_DEVICE_TYPE_ALL, null, pi));

                    var devices = stack.mallocPointer(pi.get(0));
                    checkCLError(clGetDeviceIDs(platform, CL_DEVICE_TYPE_ALL, devices, null));

                    var ctxProps = stack.mallocPointer(3);
                    ctxProps
                        .put(0, CL_CONTEXT_PLATFORM)
                        .put(1, platform)
                        .put(2, 0);

                    for (var j = 0; j < devices.capacity(); j++) {
                        test.test(platform, ctxProps, devices.get(j));
                    }
                }
            }
        } finally {
            CL.destroy();

            CONTEXT_CALLBACK.free();
        }
    }

    public void testContext() {
        contextTest((_, ctxProps, device) -> {
            var errcode_ret = BufferUtils.createIntBuffer(1);

            var context = clCreateContext(ctxProps, device, CONTEXT_CALLBACK, NULL, errcode_ret);
            checkCLError(errcode_ret);
            assertNotEquals(context, NULL);

            var queue = clCreateCommandQueue(context, device, 0, errcode_ret);
            checkCLError(errcode_ret);
            assertNotEquals(queue, NULL);

            var buffer = clCreateBuffer(context, CL_MEM_READ_ONLY, 128, errcode_ret);
            checkCLError(errcode_ret);
            assertNotEquals(buffer, NULL);

            checkCLError(clReleaseCommandQueue(queue));
            checkCLError(clReleaseMemObject(buffer));
            checkCLError(clReleaseContext(context));
        });
    }

    public void testNativeKernel() {
        contextTest((_, ctxProps, device) -> {
            if ((getDeviceInfoLong(device, CL_DEVICE_EXECUTION_CAPABILITIES) & CL_EXEC_NATIVE_KERNEL) == 0) {
                return;
            }

            var errcode_ret = BufferUtils.createIntBuffer(1);

            var context = clCreateContext(ctxProps, device, CONTEXT_CALLBACK, NULL, errcode_ret);
            checkCLError(errcode_ret);

            var queue = clCreateCommandQueue(context, device, 0, errcode_ret);
            checkCLError(errcode_ret);

            // Create a buffer
            var buffer = clCreateBuffer(context, CL_MEM_READ_ONLY, 128, errcode_ret);
            checkCLError(errcode_ret);

            var BUFFER_SIZE = (int)getMemObjectInfoPointer(buffer, CL_MEM_SIZE);
            assertEquals(BUFFER_SIZE, 128);

            // Fill with non-random data
            var bufferContents = BufferUtils.createByteBuffer(BUFFER_SIZE);
            for (var i = 0; i < bufferContents.capacity(); i++) {
                bufferContents.put(i, (byte)i);
            }

            checkCLError(clEnqueueWriteBuffer(queue, buffer, true, 0, bufferContents, null, null));

            // Prepare enqueue arguments

            var args = BufferUtils.createByteBuffer(4 * 2 + POINTER_SIZE);

            // non-random numbers
            args.putInt(0xDEADBEEF);
            args.putInt(1337);

            // a cl_mem object
            var mem_list = BufferUtils.createPointerBuffer(1);
            mem_list.put(0, buffer);

            // offset to where the pointer to global memory for the cl_mem object will be placed
            var args_mem_loc = BufferUtils.createPointerBuffer(1);
            args_mem_loc.put(0, args); // current args position
            args.clear();

            // A cl_event will be stored here that will let us know when the native kernel has been called.
            var eventOut = BufferUtils.createPointerBuffer(1);

            CLNativeKernel kernel;
            checkCLError(
                clEnqueueNativeKernel(queue, kernel = CLNativeKernel.create(argAddress -> {
                    var arguments = memByteBuffer(argAddress, 4 * 2 + POINTER_SIZE);

                    assertEquals(arguments.getInt(0), 0xDEADBEEF);
                    assertEquals(arguments.getInt(4), 1337);

                    var memAddress = PointerBuffer.get(arguments, 8);
                    assertTrue(memAddress != NULL);
                    assertTrue(memAddress != buffer);

                    var kernelBuffer = memByteBuffer(memAddress, BUFFER_SIZE);
                    for (var i = 0; i < kernelBuffer.capacity(); i++) {
                        assertEquals(kernelBuffer.get(i), i);
                    }
                }), args, mem_list, args_mem_loc, null, eventOut)
            );

            var e = eventOut.get(0);
            assertNotEquals(e, NULL);

            var             latch = new CountDownLatch(1);
            CLEventCallback eventCallback;
            checkCLError(
                clSetEventCallback(e, CL_COMPLETE, eventCallback = CLEventCallback.create(
                    (_, _, _) -> latch.countDown()
                ), NULL)
            );

            try {
                latch.await();
                kernel.free();
            } catch (InterruptedException exc) {
                exc.printStackTrace();
            }

            checkCLError(clReleaseEvent(e));
            eventCallback.free();
            checkCLError(clReleaseCommandQueue(queue));
            checkCLError(clReleaseContext(context));
        });
    }

    public void testMemObjectDestructor() {
        contextTest((_, ctxProps, device) -> {
            var errcode_ret = BufferUtils.createIntBuffer(1);

            var context = clCreateContext(ctxProps, device, CONTEXT_CALLBACK, NULL, errcode_ret);
            checkCLError(errcode_ret);

            var buffer = clCreateBuffer(context, CL_MEM_READ_ONLY, 128, errcode_ret);
            checkCLError(errcode_ret);
            assertNotEquals(buffer, NULL);

            var eventLatch = new CountDownLatch(1);

            CLMemObjectDestructorCallback memDestructorCallback;
            checkCLError(
                clSetMemObjectDestructorCallback(buffer, memDestructorCallback = CLMemObjectDestructorCallback.create(
                    (_, _) -> eventLatch.countDown()
                ), NULL)
            );
            assertEquals(getMemObjectInfoInt(buffer, CL_MEM_REFERENCE_COUNT), 1);

            checkCLError(clRetainMemObject(buffer));
            assertEquals(getMemObjectInfoInt(buffer, CL_MEM_REFERENCE_COUNT), 2);

            checkCLError(clReleaseMemObject(buffer));
            assertEquals(getMemObjectInfoInt(buffer, CL_MEM_REFERENCE_COUNT), 1);
            assertEquals(eventLatch.getCount(), 1L);

            checkCLError(clReleaseMemObject(buffer));

            try {
                if (!eventLatch.await(100, TimeUnit.MILLISECONDS)) {
                    throw new IllegalStateException("MemObjectDestructor callback failed.");
                }
            } catch (InterruptedException exc) {
                exc.printStackTrace();
            } finally {
                memDestructorCallback.free();
            }

            checkCLError(clReleaseContext(context));
        });
    }

    public void testEventCallback() {
        contextTest((_, ctxProps, device) -> {
            var errcode_ret = BufferUtils.createIntBuffer(1);

            var context = clCreateContext(ctxProps, device, CONTEXT_CALLBACK, NULL, errcode_ret);
            checkCLError(errcode_ret);
            assertNotEquals(context, NULL);

            var e = clCreateUserEvent(context, errcode_ret);
            checkCLError(errcode_ret);
            assertNotEquals(e, NULL);

            var eventLatch = new CountDownLatch(1);

            CLEventCallback eventCallback;
            checkCLError(
                clSetEventCallback(e, CL_COMPLETE, eventCallback = CLEventCallback.create((event, event_command_exec_status, user_data) -> {
                    assertEquals(event, e);
                    assertEquals(event_command_exec_status, CL_COMPLETE);
                    assertEquals(user_data, 0xDEADBEEFL);

                    eventLatch.countDown();
                }), 0xDEADBEEFL)
            );

            checkCLError(clSetUserEventStatus(e, CL_COMPLETE));

            try {
                if (!eventLatch.await(100, TimeUnit.MILLISECONDS)) {
                    throw new IllegalStateException("Event callback failed.");
                }
            } catch (InterruptedException exc) {
                exc.printStackTrace();
            }

            checkCLError(clReleaseEvent(e));
            eventCallback.free();
            checkCLError(clReleaseContext(context));
        });
    }

    public void testSubBuffer() {
        contextTest((_, ctxProps, device) -> {
            var errcode_ret = BufferUtils.createIntBuffer(1);

            var context = clCreateContext(ctxProps, device, CONTEXT_CALLBACK, NULL, errcode_ret);
            checkCLError(errcode_ret);
            assertNotEquals(context, NULL);

            var buffer = clCreateBuffer(context, CL_MEM_READ_ONLY, 128, errcode_ret);
            checkCLError(errcode_ret);
            assertNotEquals(buffer, NULL);

            long subbuffer;
            try (var bufferRegion = CLBufferRegion.malloc()) {
                bufferRegion.origin(0);
                bufferRegion.size(64);

                subbuffer = nclCreateSubBuffer(buffer, CL_MEM_READ_ONLY, CL_BUFFER_CREATE_TYPE_REGION, bufferRegion.address(), memAddress(errcode_ret));
                checkCLError(errcode_ret);
            }
            assertNotEquals(subbuffer, NULL);

            checkCLError(clReleaseMemObject(buffer));
            checkCLError(clReleaseMemObject(subbuffer));
            checkCLError(clReleaseContext(context));
        });
    }

    private static void checkCLError(IntBuffer errcode) {
        checkCLError(errcode.get(errcode.position()));
    }

    private static void checkCLError(int errcode) {
        if (errcode != CL_SUCCESS) {
            throw new RuntimeException(String.format("OpenCL error [%d]", errcode));
        }
    }

    private static long getDeviceInfoLong(long cl_device_id, int param_name) {
        try (var stack = stackPush()) {
            var pl = stack.mallocLong(1);
            checkCLError(clGetDeviceInfo(cl_device_id, param_name, pl, null));
            return pl.get(0);
        }
    }

    private static long getMemObjectInfoPointer(long cl_mem, int param_name) {
        try (var stack = stackPush()) {
            var pp = stack.mallocPointer(1);
            checkCLError(clGetMemObjectInfo(cl_mem, param_name, pp, null));
            return pp.get(0);
        }
    }

    public static long getMemObjectInfoInt(long cl_mem, int param_name) {
        try (var stack = stackPush()) {
            var pi = stack.mallocInt(1);
            checkCLError(clGetMemObjectInfo(cl_mem, param_name, pi, null));
            return pi.get(0);
        }
    }

}