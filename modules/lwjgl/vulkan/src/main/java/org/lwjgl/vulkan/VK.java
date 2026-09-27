/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 */
package org.lwjgl.vulkan;

import org.jspecify.annotations.*;
import org.lwjgl.*;
import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import java.lang.foreign.*;
import java.lang.invoke.*;
import java.util.*;

import static java.lang.Math.*;
import static org.lwjgl.system.APIUtil.*;
import static org.lwjgl.system.MemoryStack.*;
import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;
import static org.lwjgl.vulkan.VK10.*;
import static org.lwjgl.vulkan.VK11.*;

/**
 * This class loads the Vulkan library into the JVM process.
 *
 * <p><b>macOS</b>: Vulkan on macOS is emulated over the Metal API using the <a href="https://github.com/KhronosGroup/MoltenVK">MoltenVK</a> library.
 * The {@code lwjgl-vulkan-natives-macos*} artifact includes a MoltenVK build and LWJGL will try to load it first, if available. Using MoltenVK directly is
 * simple and efficient, but circumvents the Vulkan SDK and the validation layers it provides. During development, it is often very useful to make use of these
 * validation layers, to verify correct API usage and avoid common pitfalls. In order to do that on macOS, LWJGL must be forced to load the Vulkan Loader
 * library ({@code libvulkan.1.dylib}) instead of MoltenVK. There are two options:</p>
 * <ol>
 *     <li>
 *     Set {@link Configuration#VULKAN_LIBRARY_NAME} to {@code libvulkan.1.dylib}. Depending on the Vulkan SDK installation, this file may not be in the
 *     library path and an absolute path must be used instead.
 *     </li>
 *     <li>
 *     Remove the {@code lwjgl-vulkan-natives} artifact from the class/module-path. LWJGL will fall back to loading {@code libvulkan.1.dylib} (if it is in the
 *     library path).
 *     </li>
 * </ol>
 *
 * <p>Note that when using the Vulkan Loader the Vulkan implementation will be provided by the MoltenVK build shipped with the Vulkan SDK. That build may be
 * different from the one bundled with LWJGL.</p>
 *
 * @see Configuration#VULKAN_LIBRARY_NAME
 * @see Configuration#VULKAN_EXPLICIT_INIT
 */
public final class VK {

    static final class LazyInit {
        static final FFMConfig BINDER_CONFIG = ffmConfigBuilder(MethodHandles.lookup()).build();
    }

    static final FFMConfig LIBRARY_CONFIG = LazyInit.BINDER_CONFIG;

    public static final Binding BINDING = ffmGenerate(Binding.class, LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("vk")
    public interface Binding {

        @FFMPointer long GetInstanceProcAddr(MemorySegment functionAddress, @FFMNullable @FFMPointer long instance, @FFMNullable @FFMPointer long name);
    }

    private static @Nullable FunctionProvider functionProvider;

    private static @Nullable GlobalCommands globalCommands;

    static {
        if (!Configuration.VULKAN_EXPLICIT_INIT.get(false)) {
            create();
        }
    }

    private VK() { }

    /**
     * Loads the Vulkan shared library, using the default library name.
     *
     * @see #create(String)
     */
    public static void create() {
        var VK = switch (Platform.get()) {
            case FREEBSD, LINUX -> Library.loadNative(VK.class, "org.lwjgl.vulkan", Configuration.VULKAN_LIBRARY_NAME, "libvulkan.so.1");
            case WINDOWS -> Library.loadNative(VK.class, "org.lwjgl.vulkan", Configuration.VULKAN_LIBRARY_NAME, "vulkan-1");
            case MACOSX -> {
                var override = Configuration.VULKAN_LIBRARY_NAME.get();
                if (override != null) {
                    // use the override without a fallback
                    yield Library.loadNative(VK.class, "org.lwjgl.vulkan", override);
                } else {
                    try {
                        // no override, try to use the bundled implementation (if available)
                        yield Library.loadNative(VK.class, "org.lwjgl.vulkan", "MoltenVK", true);
                    } catch (Throwable _) {
                        // TODO: print if found but loading failed (print in verbose debugloader mode?)
                        // TODO: must print all suppressed exceptions
                        // fallback to the Vulkan loader
                        yield Library.loadNative(VK.class, "org.lwjgl.vulkan", "libvulkan.1.dylib");
                    }
                }
            }
        };
        create(VK);
        // Avoid "unloaded signature classes" when calling VK functions that accept VkAllocationCallbacks, which is usually null.
        VkAllocationCallbacks.createSafe(NULL);
    }

    /**
     * Loads the Vulkan shared library, using the specified library name.
     *
     * <p>The {@link FunctionProvider} instance created by this method can only be used to retrieve global commands and commands exposed statically by the
     * Vulkan shared library.</p>
     *
     * @param libName the shared library name
     *
     * @see #create(FunctionProvider)
     */
    public static void create(String libName) {
        create(Library.loadNative(VK.class, "org.lwjgl.vulkan", libName));
    }

    /**
     * Initializes Vulkan with the specified {@link FunctionProvider}. This method can be used to implement custom Vulkan library loading.
     *
     * @param functionProvider the provider of Vulkan function addresses
     */
    public static void create(FunctionProvider functionProvider) {
        if (VK.functionProvider != null) {
            throw new IllegalStateException("Vulkan has already been created.");
        }

        VK.functionProvider = functionProvider;
        globalCommands = new GlobalCommands(functionProvider);
    }

    /** Unloads the Vulkan shared library. */
    public static void destroy() {
        if (functionProvider == null) {
            return;
        }

        if (functionProvider instanceof NativeResource resource) {
            resource.free();
        }
        functionProvider = null;
        globalCommands = null;
    }

    private static <T> T check(@Nullable T t) {
        if (t == null) {
            throw new IllegalStateException("Vulkan library has not been loaded.");
        }
        return t;
    }

    /** Returns the {@link FunctionProvider} for the Vulkan shared library. */
    public static FunctionProvider getFunctionProvider() {
        return check(functionProvider);
    }

    /**
     * Returns a {@code uint32_t}, which is the version of Vulkan supported by instance-level functionality, encoded as described in the
     * <a target="_blank" href="https://www.khronos.org/registry/vulkan/specs/1.3-extensions/html/vkspec.html#extendingvulkan-coreversions-versionnumbers">
     * Version Numbers</a> section.
     *
     * <p>This method can be called before creating a Vulkan instance. The returned value can be used to set the {@link VkApplicationInfo}{@code ::apiVersion}
     * member.</p>
     */
    public static int getInstanceVersionSupported() {
        var EnumerateInstanceVersion = getGlobalCommands().vkEnumerateInstanceVersion;
        if (EnumerateInstanceVersion.address() != NULL) {
            try (var stack = stackPush()) {
                var pi = stack.callocInt(1);
                if (vkEnumerateInstanceVersion(pi) == VK_SUCCESS) {
                    return pi.get(0);
                }
            }
        }
        return VK_API_VERSION_1_0;
    }

    static class GlobalCommands {

        final MemorySegment vkGetInstanceProcAddr;

        final MemorySegment vkCreateInstance;
        final MemorySegment vkEnumerateInstanceExtensionProperties;
        final MemorySegment vkEnumerateInstanceLayerProperties;
        final MemorySegment vkEnumerateInstanceVersion;

        GlobalCommands(FunctionProvider library) {
            vkGetInstanceProcAddr = MemorySegment.ofAddress(library.getFunctionAddress("vkGetInstanceProcAddr"));
            if (vkGetInstanceProcAddr.address() == NULL) {
                throw new IllegalArgumentException("A critical function is missing. Make sure that Vulkan is available.");
            }

            vkCreateInstance = getFunctionAddress("vkCreateInstance");
            vkEnumerateInstanceExtensionProperties = getFunctionAddress("vkEnumerateInstanceExtensionProperties");
            vkEnumerateInstanceLayerProperties = getFunctionAddress("vkEnumerateInstanceLayerProperties");
            vkEnumerateInstanceVersion = getFunctionAddress("vkEnumerateInstanceVersion", false);
        }

        private MemorySegment getFunctionAddress(String name) { return getFunctionAddress(name, true); }
        private MemorySegment getFunctionAddress(String name, boolean required) {
            try (var stack = stackPush()) {
                var address = BINDING.GetInstanceProcAddr(vkGetInstanceProcAddr, NULL, memAddress(stack.ASCII(name)));
                if (address == NULL && required) {
                    throw new IllegalArgumentException("A critical function is missing. Make sure that Vulkan is available.");
                }
                return MemorySegment.ofAddress(address);
            }
        }
    }

    /** Returns the Vulkan global commands. */
    static GlobalCommands getGlobalCommands() { return check(globalCommands); }

    static Set<String> getEnabledExtensionSet(int apiVersion, @Nullable PointerBuffer extensionNames) {
        Set<String> enabledExtensions = new HashSet<>(16);

        var majorVersion = VK_VERSION_MAJOR(apiVersion);
        var minorVersion = VK_VERSION_MINOR(apiVersion);

        int[] VK_VERSIONS = {
            4 // Vulkan 1.0 to 1.4
        };

        if (VK_VERSIONS.length < majorVersion) {
            printUnsupportedVersion(majorVersion, minorVersion);
        }

        var maxMajor = min(majorVersion, VK_VERSIONS.length);
        for (var M = 1; M <= maxMajor; M++) {
            var maxMinor = VK_VERSIONS[M - 1];
            if (M == majorVersion) {
                if (maxMinor < minorVersion) {
                    printUnsupportedVersion(majorVersion, minorVersion);
                }
                maxMinor = min(minorVersion, maxMinor);
            }
            for (var m = 0; m <= maxMinor; m++) {
                enabledExtensions.add("Vulkan" + M + m);
            }
        }

        if (extensionNames != null) {
            for (var i = extensionNames.position(); i < extensionNames.limit(); i++) {
                enabledExtensions.add(extensionNames.getStringUTF8(i));
            }
        }

        return enabledExtensions;
    }

    private static void printUnsupportedVersion(int majorVersion, int minorVersion) {
        apiLog("[Vulkan] Detected unsupported Vulkan version: " + majorVersion + '.' + minorVersion);
    }

}