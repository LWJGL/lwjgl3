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
 * <p>On macOS, the Vulkan natives include <a href="https://github.com/KhronosGroup/MoltenVK">MoltenVK</a>. The ARM64 artifact also includes
 * <a href="https://www.lunarg.com/products/kosmickrisp/">KosmicKrisp</a>. Both implement Vulkan over Metal. On macOS 26 or later with an ARM64 JVM,
 * LWJGL tries KosmicKrisp first, then MoltenVK. On other Macs it tries MoltenVK only. If no bundled implementation loads, LWJGL tries the Vulkan Loader.</p>
 *
 * <p>To select a specific implementation, set {@link Configuration#VULKAN_LIBRARY_NAME} to {@code MoltenVK} or {@code vulkan_kosmickrisp} before
 * initializing Vulkan. An explicit library name disables fallback.</p>
 *
 * <p>Loading either implementation directly bypasses the Vulkan SDK's validation layers. To use validation layers on macOS, load the Vulkan Loader
 * ({@code libvulkan.1.dylib}) in one of the following ways.</p>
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
 * <p>The Vulkan Loader discovers installed drivers independently of LWJGL's bundled implementations.</p>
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
        var override = Configuration.VULKAN_LIBRARY_NAME.get();
        if (override != null) {
            create(override);
        } else {
            switch (Platform.get()) {
                case FREEBSD, LINUX -> create("libvulkan.so.1");
                case WINDOWS -> create("vulkan-1");
                case MACOSX -> createMacOS(bundledLibraries(Platform.getArchitecture(), System.getProperty("os.version", "")));
            }
        }
        // Avoid "unloaded signature classes" when calling VK functions that accept VkAllocationCallbacks, which is usually null.
        VkAllocationCallbacks.createSafe(NULL);
    }

    private static String[] bundledLibraries(Platform.Architecture arch, String version) {
        if (arch == Platform.Architecture.ARM64) {
            var dot = version.indexOf('.');
            try {
                if (26 <= Integer.parseInt(version, 0, dot == -1 ? version.length() : dot, 10)) {
                    return new String[] {"vulkan_kosmickrisp", "MoltenVK"};
                }
            } catch (NumberFormatException _) {
                // Unknown macOS version. Use the driver that supports older systems.
            }
        }
        return new String[] {"MoltenVK"};
    }

    private static void createMacOS(String... drivers) {
        var library = Library.loadNative(VK.class, "org.lwjgl.vulkan", true,
            () -> Library.loadNative(VK.class, "org.lwjgl.vulkan", "libvulkan.1.dylib"), drivers);

        try {
            createFromLibrary(library);
        } catch (IllegalArgumentException e) {
            // A driver built only for use through the Vulkan Loader may lack global commands.
            var name = library.getName();
            apiLogMore("Failed to initialize " + name + ": " + e.getMessage());

            if (name.endsWith("libvulkan_kosmickrisp.dylib")) {
                createMacOS("MoltenVK");
            } else if (name.endsWith("libMoltenVK.dylib")) {
                create("libvulkan.1.dylib");
            } else {
                throw e;
            }
        }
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
        var bundled = Platform.get() == Platform.MACOSX && switch (libName) {
            case "MoltenVK", "libMoltenVK.dylib", "vulkan_kosmickrisp", "libvulkan_kosmickrisp.dylib" -> true;
            default -> false;
        };
        createFromLibrary(Library.loadNative(VK.class, "org.lwjgl.vulkan", libName, bundled));
    }

    private static void createFromLibrary(SharedLibrary library) {
        try {
            create(library);
        } catch (Throwable t) {
            library.free();
            throw t;
        }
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

        globalCommands = new GlobalCommands(functionProvider);
        VK.functionProvider = functionProvider;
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