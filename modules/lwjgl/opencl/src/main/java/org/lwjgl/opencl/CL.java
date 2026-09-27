/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 */
package org.lwjgl.opencl;

import org.jspecify.annotations.*;
import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import java.lang.foreign.*;
import java.lang.invoke.*;
import java.nio.*;
import java.util.*;

import static java.lang.Math.*;
import static org.lwjgl.opencl.CL10.*;
import static org.lwjgl.system.APIUtil.*;
import static org.lwjgl.system.MemoryStack.*;
import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

/**
 * This class loads the OpenCL library (usually via the ICD loader) into the JVM process.
 *
 * <p>The {@link CLCapabilities} instance returned by {@link #getICD()} contains function pointers for all functionality present in the ICD. This may include
 * multiple platforms with very different capabilities. It should only be used if direct access to the ICD function pointers is required, for customization
 * purposes.</p>
 *
 * <p>Platform capabilities can be created with {@link #createPlatformCapabilities}. Calling this method is expensive, so {@link CLCapabilities} instances
 * should be cached in user code.</p>
 *
 * <p>Device capabilities can be created with {@link #createDeviceCapabilities}. Calling this method is expensive, so {@link CLCapabilities} instances should
 * be cached in user code.</p>
 */
public final class CL {

    static final class LazyInit {
        static final FFMConfig BINDER_CONFIG = ffmConfigBuilder(MethodHandles.lookup()).build();
    }

    static final FFMConfig LIBRARY_CONFIG = LazyInit.BINDER_CONFIG;

    public static final Binding BINDING = ffmGenerate(Binding.class, LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("cl")
    public interface Binding {

        int GetPlatformIDs(MemorySegment functionAddress, @FFMUnsigned int numEntries, @FFMNullable @FFMPointer long platforms, @FFMNullable @FFMPointer long numPlatforms);

        int GetPlatformInfo(MemorySegment functionAddress, @FFMNullable @FFMPointer long platform, @FFMUnsigned int paramName, @FFMUnsigned long paramValueSize, @FFMNullable @FFMPointer long paramValue, @FFMNullable @FFMPointer long paramValueSizeRet);

        @FFMPointer long GetExtensionFunctionAddress(MemorySegment functionAddress, @FFMNullable @FFMPointer long functionName);

        @FFMPointer long GetExtensionFunctionAddressForPlatform(MemorySegment functionAddress, @FFMNullable @FFMPointer long platform, @FFMNullable @FFMPointer long functionName);
    }

    private static @Nullable FunctionProviderLocal functionProvider;

    private static @Nullable CLCapabilities icd;

    static {
        if (!Configuration.OPENCL_EXPLICIT_INIT.get(false)) {
            create();
        }
    }

    private CL() { }

    /** Loads the OpenCL native library, using the default library name. */
    public static void create() {
        var CL = switch (Platform.get()) {
            case FREEBSD, LINUX -> Library.loadNative(CL.class, "org.lwjgl.opencl", Configuration.OPENCL_LIBRARY_NAME,
                "libOpenCL.so.1", "OpenCL");
            case WINDOWS -> Library.loadNative(CL.class, "org.lwjgl.opencl", Configuration.OPENCL_LIBRARY_NAME,
                "OpenCL");
            case MACOSX -> Library.loadNative(CL.class, "org.lwjgl.opencl", Configuration.OPENCL_LIBRARY_NAME,
                "/System/Library/Frameworks/OpenCL.framework/Versions/Current/OpenCL");
        };
        create(CL);
    }

    /**
     * Loads the OpenCL native library, using the specified library name.
     *
     * @param libName the native library name
     */
    public static void create(String libName) {
        create(Library.loadNative(CL.class, "org.lwjgl.opencl", libName));
    }

    private static class SharedLibraryCL extends SharedLibrary.Delegate implements FunctionProviderLocal {

        private final MemorySegment clGetExtensionFunctionAddress;
        private final MemorySegment clGetExtensionFunctionAddressForPlatform;

        // NULL if multiple platforms are available.
        private final long platform;

        SharedLibraryCL(SharedLibrary library) {
            var clGetExtensionFunctionAddress = library.getFunctionSegment("clGetExtensionFunctionAddress");
            var clGetExtensionFunctionAddressForPlatform = library.getFunctionSegment("clGetExtensionFunctionAddressForPlatform");
            if (clGetExtensionFunctionAddress == MemorySegment.NULL && clGetExtensionFunctionAddressForPlatform == MemorySegment.NULL) {
                throw new IllegalStateException("A core OpenCL function is missing. Make sure that OpenCL is available.");
            }

            this.clGetExtensionFunctionAddress = clGetExtensionFunctionAddress;
            this.clGetExtensionFunctionAddressForPlatform = clGetExtensionFunctionAddressForPlatform;

            super(library);

            /*
            We'll use clGetExtensionFunctionAddress, even if it has been deprecated, because clGetExtensionFunctionAddressForPlatform is pointless
            when the ICD is used. clGetExtensionFunctionAddressForPlatform will be used only if there is just 1 platform available and that platform
            supports OpenCL 1.2 or higher.
            */
            var platform = NULL;
            if (clGetExtensionFunctionAddressForPlatform != MemorySegment.NULL) {
                var clGetPlatformIDs = library.getFunctionSegment("clGetPlatformIDs");
                if (clGetPlatformIDs == MemorySegment.NULL) {
                    throw new IllegalStateException("A core OpenCL function is missing. Make sure that OpenCL is available.");
                }

                try (var stack = stackPush()) {
                    var pi = stack.ints(0);
                    BINDING.GetPlatformIDs(clGetPlatformIDs, 0, NULL, memAddress(pi));

                    var platforms = pi.get(0);

                    if (platforms == 1) {
                        var pp = stack.pointers(0);

                        BINDING.GetPlatformIDs(clGetPlatformIDs, 1, memAddress(pp), NULL);
                        var cl_platform_id = pp.get(0);
                        if (supportsOpenCL12(stack, cl_platform_id)) {
                            platform = cl_platform_id;
                        }
                    } else if (clGetExtensionFunctionAddress == MemorySegment.NULL) {
                        throw new IllegalStateException();
                    }
                }
            }
            this.platform = platform;
        }

        private boolean supportsOpenCL12(MemoryStack stack, long platform) {
            var clGetPlatformInfo = library.getFunctionSegment("clGetPlatformInfo");
            if (clGetPlatformInfo == MemorySegment.NULL) {
                return false;
            }

            var pp = stack.mallocPointer(1);

            var errcode = BINDING.GetPlatformInfo(clGetPlatformInfo, platform, CL_PLATFORM_VERSION, 0L, NULL, memAddress(pp));
            if (errcode != CL_SUCCESS) {
                return false;
            }

            var bytes = (int)pp.get(0);

            var version = stack.malloc(bytes);

            errcode = BINDING.GetPlatformInfo(clGetPlatformInfo, platform, CL_PLATFORM_VERSION, (long)bytes, memAddress(version), NULL);
            if (errcode != CL_SUCCESS) {
                return false;
            }

            var apiVersion = apiParseVersion(memASCII(version, bytes - 1));
            return 1 < apiVersion.major() || 2 <= apiVersion.minor();
        }

        @Override
        public long getFunctionAddress(ByteBuffer functionName) {
            var nameEncoded = memAddress(functionName);

            var address = platform == NULL
                ? BINDING.GetExtensionFunctionAddress(clGetExtensionFunctionAddress, nameEncoded)
                : BINDING.GetExtensionFunctionAddressForPlatform(clGetExtensionFunctionAddressForPlatform, platform, nameEncoded);

            if (address == NULL) {
                address = library.getFunctionAddress(functionName);
                if (address == NULL && Checks.DEBUG_FUNCTIONS) {
                    apiLogMissing("CL", functionName);
                }
            }

            return address;
        }

        @Override
        public long getFunctionAddress(long handle, ByteBuffer functionName) {
            var address = BINDING.GetExtensionFunctionAddressForPlatform(clGetExtensionFunctionAddressForPlatform, handle, memAddress(functionName));
            return address != NULL ? address : getFunctionAddress(functionName);
        }
    }

    private static void create(SharedLibrary OPENCL) {
        try {
            create((FunctionProviderLocal)new SharedLibraryCL(OPENCL));
        } catch (RuntimeException e) {
            OPENCL.free();
            throw e;
        }
    }

    /**
     * Initializes OpenCL with the specified {@link FunctionProviderLocal}. This method can be used to implement custom OpenCL library loading.
     *
     * @param functionProvider the provider of OpenCL function addresses
     */
    public static void create(FunctionProviderLocal functionProvider) {
        if (CL.functionProvider != null) {
            throw new IllegalStateException("OpenCL has already been created.");
        }

        CL.functionProvider = functionProvider;

        icd = new CLCapabilities(functionProvider, Collections.emptySet());
    }

    /** Unloads the OpenCL native library. */
    public static void destroy() {
        if (functionProvider == null) {
            return;
        }

        if (functionProvider instanceof NativeResource resource) {
            resource.free();
        }
        functionProvider = null;
        icd = null;
    }

    static <T> T check(@Nullable T t) {
        if (t == null) {
            throw new IllegalStateException("OpenCL library has not been loaded.");
        }
        return t;
    }

    /** Returns the {@link FunctionProviderLocal} for the OpenCL native library. */
    public static FunctionProviderLocal getFunctionProvider() {
        return check(functionProvider);
    }

    /** Returns the {@link CLCapabilities} of the ICD. */
    public static CLCapabilities getICD() {
        return check(icd);
    }

    /**
     * Creates a {@link CLCapabilities} instance for the specified OpenCL platform.
     *
     * <p>This method call is relatively expensive. The result should be cached and reused.</p>
     *
     * @param cl_platform_id the platform to query
     *
     * @return the {@link CLCapabilities instance}
     */
    public static CLCapabilities createPlatformCapabilities(long cl_platform_id) {
        Set<String> supportedExtensions = new HashSet<>(32);

        // Parse PLATFORM_EXTENSIONS string
        addExtensions(getPlatformInfoStringASCII(cl_platform_id, CL_PLATFORM_EXTENSIONS), supportedExtensions);

        // Enumerate devices
        try (var stack = stackPush()) {
            var pi = stack.mallocInt(1);

            checkCLError(nclGetDeviceIDs(cl_platform_id, CL_DEVICE_TYPE_ALL, 0, NULL, memAddress(pi)));
            var num_devices = pi.get(0);
            if (num_devices != 0) {
                var pp = stack.mallocPointer(num_devices);

                checkCLError(nclGetDeviceIDs(cl_platform_id, CL_DEVICE_TYPE_ALL, num_devices, memAddress(pp), NULL));

                // Add device extensions to the set
                for (var i = 0; i < num_devices; i++) {
                    var extensionsString = getDeviceInfoStringASCII(pp.get(i), CL_DEVICE_EXTENSIONS);
                    addExtensions(extensionsString, supportedExtensions);
                }
            }
        }

        // Parse PLATFORM_VERSION string
        var version = apiParseVersion(getPlatformInfoStringASCII(cl_platform_id, CL_PLATFORM_VERSION));
        addCLVersions(version.major(), version.minor(), supportedExtensions);

        apiFilterExtensions(supportedExtensions, Configuration.OPENCL_EXTENSION_FILTER);

        return new CLCapabilities(functionName -> getFunctionProvider().getFunctionAddress(cl_platform_id, functionName), supportedExtensions);
    }

    /**
     * Creates a {@link CLCapabilities} instance for the specified OpenCL device.
     *
     * <p>This method call is relatively expensive. The result should be cached and reused.</p>
     *
     * @param cl_device_id the device to query
     *
     * @return the {@link CLCapabilities instance}
     */
    public static CLCapabilities createDeviceCapabilities(long cl_device_id, CLCapabilities platformCapabilities) {
        Set<String> supportedExtensions = new HashSet<>(32);

        // Parse DEVICE_EXTENSIONS string
        var extensionsString = getDeviceInfoStringASCII(cl_device_id, CL_DEVICE_EXTENSIONS);
        addExtensions(extensionsString, supportedExtensions);

        // Parse DEVICE_VERSION string
        var version = apiParseVersion(getDeviceInfoStringASCII(cl_device_id, CL_DEVICE_VERSION));
        addCLVersions(version.major(), version.minor(), supportedExtensions);

        return new CLCapabilities(platformCapabilities, supportedExtensions);
    }

    private static void addExtensions(String extensionsString, Set<String> supportedExtensions) {
        var tokenizer = new StringTokenizer(extensionsString);
        while (tokenizer.hasMoreTokens()) {
            supportedExtensions.add(tokenizer.nextToken());
        }
    }

    /** Must be called after addExtensions. */
    private static void addCLVersions(int MAJOR, int MINOR, Set<String> supportedExtensions) {
        addCLVersions(
            MAJOR, MINOR, supportedExtensions, "",
            new int[][] {
                {0, 1, 2}, // 10, 11, 12
                {0, 1, 2}, // 20, 21, 22
                {0, 1}     // 30, 31
            }
        );

        // Detect OpenGL interop
        if (supportedExtensions.contains("cl_khr_gl_sharing") || supportedExtensions.contains("cl_APPLE_gl_sharing")) {
            addCLVersions(
                MAJOR, MINOR, supportedExtensions, "GL",
                new int[][] {
                    {0, 2} // 10GL, 12GL
                }
            );
        }
    }

    private static void addCLVersions(int MAJOR, int MINOR, Set<String> supportedExtensions, String postfix, int[][] versions) {
        for (var M = 1; M <= min(MAJOR, versions.length); M++) {
            for (var m : versions[M - 1]) {
                if (M == MAJOR && MINOR < m) {
                    break;
                }

                supportedExtensions.add("OpenCL" + M + m + postfix);
            }
        }
    }

    private static String getPlatformInfoStringASCII(long cl_platform_id, int param_name) {
        try (var stack = stackPush()) {
            var pp = stack.mallocPointer(1);
            checkCLError(clGetPlatformInfo(cl_platform_id, param_name, (ByteBuffer)null, pp));
            var bytes = (int)pp.get(0);

            var buffer = stack.malloc(bytes);
            checkCLError(clGetPlatformInfo(cl_platform_id, param_name, buffer, null));

            return memASCII(buffer, bytes - 1);
        }
    }

    private static String getDeviceInfoStringASCII(long cl_device_id, int param_name) {
        try (var stack = stackPush()) {
            var pp = stack.mallocPointer(1);
            checkCLError(clGetDeviceInfo(cl_device_id, param_name, (ByteBuffer)null, pp));
            var bytes = (int)pp.get(0);

            var buffer = stack.malloc(bytes);
            checkCLError(clGetDeviceInfo(cl_device_id, param_name, buffer, null));

            return memASCII(buffer, bytes - 1);
        }
    }

    private static void checkCLError(int errcode) {
        if (errcode != CL_SUCCESS) {
            throw new RuntimeException(String.format("OpenCL error [%d]", errcode));
        }
    }

}