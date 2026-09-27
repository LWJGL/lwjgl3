/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 */
package org.lwjgl.opengles;

import org.jspecify.annotations.*;
import org.lwjgl.*;
import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import java.lang.foreign.*;
import java.lang.invoke.*;
import java.nio.*;
import java.util.*;
import java.util.function.*;

import static java.lang.Math.*;
import static org.lwjgl.opengles.GLES30.*;
import static org.lwjgl.system.APIUtil.*;
import static org.lwjgl.system.Checks.*;
import static org.lwjgl.system.MemoryStack.*;
import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

/**
 * This class must be used before any OpenGL ES function is called. It has the following responsibilities:
 * <ul>
 * <li>Loads the OpenGL ES native library into the JVM process.</li>
 * <li>Creates instances of {@link GLESCapabilities} classes. A {@code GLESCapabilities} instance contains flags for functionality that is available in an
 * OpenGL ES context. Internally, it also contains function pointers that are only valid in that specific OpenGL ES context.</li>
 * <li>Maintains thread-local state for {@code GLESCapabilities} instances, corresponding to OpenGL ES contexts that are current in those threads.</li>
 * </ul>
 *
 * <h3>Library lifecycle</h3>
 * <p>The OpenGL ES library is loaded automatically when this class is initialized. Set the {@link Configuration#OPENGLES_EXPLICIT_INIT} option to override
 * this behavior. Manual loading/unloading can be achieved with the {@link #create} and {@link #destroy} functions. The name of the library loaded can
 * be overridden with the {@link Configuration#OPENGLES_LIBRARY_NAME} option. The maximum OpenGL ES version loaded can be set with the
 * {@link Configuration#OPENGLES_MAXVERSION} option. This can be useful to ensure that no functionality above a specific version is used during development.</p>
 *
 * <h3>GLESCapabilities creation</h3>
 * <p>Instances of {@code GLESCapabilities} can be created with the {@link #createCapabilities} method. An OpenGL ES context must be current in the current
 * thread before it is called. Calling this method is expensive, so the {@code GLESCapabilities} instance should be associated with the OpenGL ES context and
 * reused as necessary.</p>
 *
 * <h3>Thread-local state</h3>
 * <p>Before a function for a given OpenGL ES context can be called, the corresponding {@code GLESCapabilities} instance must be passed to the {@link
 * #setCapabilities} method. The user is also responsible for clearing the current {@code GLESCapabilities} instance when the context is destroyed or made
 * current in another thread.</p>
 *
 * <p>Note that the {@link #createCapabilities} method implicitly calls {@link #setCapabilities} with the newly created instance.</p>
 */
public final class GLES {

    static final class LazyInit {
        static final FFMConfig BINDER_CONFIG = ffmConfigBuilder(MethodHandles.lookup()).build();
    }

    static final FFMConfig LIBRARY_CONFIG = LazyInit.BINDER_CONFIG;

    public static final Binding BINDING = ffmGenerate(Binding.class, LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("gl")
    public interface Binding {

        @FFMNoPrefix
        @FFMPointer long getProcAddress(MemorySegment functionAddress, @FFMNullable @FFMPointer long functionName);

        int GetError(MemorySegment functionAddress);

        void GetIntegerv(MemorySegment functionAddress, @FFMUnsigned int pname, @FFMNullable @FFMPointer long params);

        @FFMPointer long GetString(MemorySegment functionAddress, @FFMUnsigned int name);

        @FFMPointer long GetStringi(MemorySegment functionAddress, @FFMUnsigned int name, @FFMUnsigned int index);
    }

    private static final @Nullable APIVersion MAX_VERSION;

    private static @Nullable FunctionProvider functionProvider;

    private static final ThreadLocal<@Nullable GLESCapabilities> capabilitiesTLS = new ThreadLocal<>();

    static {
        Library.loadSystem(System::load, System::loadLibrary, GLES.class, "org.lwjgl.opengles", Platform.mapLibraryNameBundled("lwjgl_opengles"));

        MAX_VERSION = apiParseVersion(Configuration.OPENGLES_MAXVERSION);

        if (!Configuration.OPENGLES_EXPLICIT_INIT.get(false)) {
            create();
        }
    }

    private GLES() { }

    /** Ensures that the lwjgl_opengles shared library has been loaded. */
    static void initialize() {
        // intentionally empty to trigger static initializer
    }

    /** Loads the OpenGL ES native library, using the default library name. */
    public static void create() {
        create(Library.loadNative(GLES.class, "org.lwjgl.opengles", Configuration.OPENGLES_LIBRARY_NAME, Configuration.OPENGLES_LIBRARY_NAME_DEFAULTS()));
    }

    /**
     * Loads the OpenGL ES native library, using the specified library name.
     *
     * @param libName the native library name
     */
    public static void create(String libName) {
        create(Library.loadNative(GLES.class, "org.lwjgl.opengles", libName));
    }

    private static @Nullable SharedLibrary getContextProvider() {
        var contextAPI = Configuration.OPENGLES_CONTEXT_API.get();

        SharedLibrary GL = switch (contextAPI) {
            case "native" -> loadNative();
            case "OSMesa" -> loadOSMesa();
            case null, default -> null;
        };

        if (GL == null) {
            GL = loadEGL();
            if (GL == null && !"EGL".equals(contextAPI)) {
                if (!"native".equals(contextAPI)) {
                    GL = loadNative();
                }
                if (GL == null && !"OSMesa".equals(contextAPI)) {
                    GL = loadOSMesa();
                }
            }
        }

        return GL == null ? null : new SharedLibrary.Delegate(GL) {
            private final long GetProcAddress;

            {
                var GetProcAddress = switch (Platform.get()) {
                    case FREEBSD, LINUX -> {
                        var address = library.getFunctionAddress("glXGetProcAddress");
                        if (address == NULL) {
                            address = library.getFunctionAddress("glXGetProcAddressARB");
                        }
                        yield address;
                    }
                    case WINDOWS -> library.getFunctionAddress("wglGetProcAddress");
                    default -> NULL;
                };
                if (GetProcAddress == NULL) {
                    GetProcAddress = library.getFunctionAddress("eglGetProcAddress");
                }
                if (GetProcAddress == NULL) {
                    GetProcAddress = library.getFunctionAddress("OSMesaGetProcAddress");
                }

                this.GetProcAddress = GetProcAddress;
            }

            @Override
            public long getFunctionAddress(ByteBuffer functionName) {
                var address = GetProcAddress == NULL ? NULL : BINDING.getProcAddress(MemorySegment.ofAddress(GetProcAddress), memAddress(functionName));
                if (address == NULL) {
                    address = library.getFunctionAddress(functionName);
                }
                return address;
            }
        };
    }

    private static @Nullable SharedLibrary loadEGL() {
        try {
            return Library.loadNative(GLES.class, "org.lwjgl.opengles", Configuration.EGL_LIBRARY_NAME, Configuration.EGL_LIBRARY_NAME_DEFAULTS());
        } catch (Throwable _) {
            apiLog("[GLES] Failed to initialize context management based on EGL");
            return null;
        }
    }

    private static @Nullable SharedLibrary loadNative() {
        try {
            return Library.loadNative(GLES.class, "org.lwjgl.opengles", Configuration.OPENGL_LIBRARY_NAME, Configuration.OPENGL_LIBRARY_NAME_DEFAULTS());
        } catch (Throwable _) {
            apiLog("[GLES] Failed to initialize context management based on native OpenGL platform API");
            return null;
        }
    }

    private static @Nullable SharedLibrary loadOSMesa() {
        try {
            return Library.loadNative(GLES.class, "org.lwjgl.opengles", Configuration.OPENGL_OSMESA_LIBRARY_NAME, Configuration.OPENGL_OSMESA_LIBRARY_NAME_DEFAULTS());
        } catch (Throwable _) {
            apiLog("[GLES] Failed to initialize context management based on OSMesa");
            return null;
        }
    }

    private static void create(SharedLibrary GLES) {
        var contextProvider = getContextProvider();
        if (contextProvider == null) {
            GLES.free();
            throw new IllegalStateException("There is no OpenGL ES context management API available.");
        }

        SharedLibrary provider = new SharedLibrary.Delegate(GLES) {
            @Override
            public long getFunctionAddress(ByteBuffer functionName) {
                var address = contextProvider.getFunctionAddress(functionName);
                if (address == NULL) {
                    address = library.getFunctionAddress(functionName);
                    if (address == NULL && DEBUG_FUNCTIONS) {
                        apiLogMissing("GLES", functionName);
                    }
                }

                return address;
            }

            @Override
            public void free() {
                super.free();
                contextProvider.free();
            }
        };

        try {
            create((FunctionProvider)provider);
        } catch (RuntimeException e) {
            provider.free();
            throw e;
        }
    }

    /**
     * Initializes OpenGL ES with the specified {@link FunctionProvider}. This method can be used to implement custom OpenGL ES library loading.
     *
     * @param functionProvider the provider of OpenGL ES function addresses
     */
    public static void create(FunctionProvider functionProvider) {
        if (GLES.functionProvider != null) {
            throw new IllegalStateException("OpenGL ES has already been created.");
        }

        GLES.functionProvider = functionProvider;
        ThreadLocalUtil.setFunctionMissingAddresses(GLESCapabilities.ADDRESS_BUFFER_SIZE);
    }
    /** Unloads the OpenGL ES native library. */
    public static void destroy() {
        if (functionProvider == null) {
            return;
        }

        ThreadLocalUtil.setFunctionMissingAddresses(0);

        if (functionProvider instanceof NativeResource resource) {
            resource.free();
        }
        functionProvider = null;
    }

    /** Returns the {@link FunctionProvider} for the OpenGL ES native library. */
    public static @Nullable FunctionProvider getFunctionProvider() {
        return functionProvider;
    }

    /**
     * Sets the {@link GLESCapabilities} of the OpenGL ES context that is current in the current thread.
     *
     * <p>This {@code GLESCapabilities} instance will be used by any OpenGL ES call in the current thread, until {@code setCapabilities} is called again with
     * a different value.</p>
     */
    public static void setCapabilities(@Nullable GLESCapabilities caps) {
        capabilitiesTLS.set(caps);
        ThreadLocalUtil.setCapabilities(caps == null ? NULL : memAddress(caps.addresses));
    }

    /**
     * Returns the {@link GLESCapabilities} of the OpenGL ES context that is current in the current thread.
     *
     * @throws IllegalStateException if {@link #setCapabilities} has never been called in the current thread or was last called with a {@code null} value
     */
    public static GLESCapabilities getCapabilities() {
        return checkCapabilities(capabilitiesTLS.get());
    }

    private static GLESCapabilities checkCapabilities(@Nullable GLESCapabilities caps) {
        if (caps == null) {
            throw new IllegalStateException(
                """
                No GLESCapabilities instance set for the current thread. Possible solutions:
                \ta) Call GLES.createCapabilities() after making a context current in the current thread.
                \tb) Call GLES.setCapabilities() if a GLESCapabilities instance already exists for the current context."""
            );
        }
        return caps;
    }

    /**
     * Creates a new {@link GLESCapabilities} instance for the OpenGL ES context that is current in the current thread.
     *
     * <p>This method calls {@link #setCapabilities(GLESCapabilities)} with the new instance before returning.</p>
     *
     * @return the {@code GLESCapabilities} instance
     *
     * @throws IllegalStateException if no OpenGL ES context is current in the current thread
     */
    public static GLESCapabilities createCapabilities() {
        return createCapabilities(null);
    }

    /**
     * Creates a new {@link GLESCapabilities} instance for the OpenGL ES context that is current in the current thread.
     *
     * <p>This method calls {@link #setCapabilities(GLESCapabilities)} with the new instance before returning.</p>
     *
     * @param bufferFactory a function that allocates a {@link PointerBuffer} given a size. The buffer must be filled with zeroes. If {@code null}, LWJGL will
     *                      allocate a GC-managed buffer internally.
     *
     * @return the {@code GLESCapabilities} instance
     *
     * @throws IllegalStateException if no OpenGL ES context is current in the current thread
     */
    public static GLESCapabilities createCapabilities(@Nullable IntFunction<PointerBuffer> bufferFactory) {
        var functionProvider = GLES.functionProvider;
        if (functionProvider == null) {
            throw new IllegalStateException("OpenGL ES library not been loaded.");
        }

        // We don't have a current GLESCapabilities when this method is called
        // so we have to use the native bindings directly.
        var GetError    = functionProvider.getFunctionAddress("glGetError");
        var GetString   = functionProvider.getFunctionAddress("glGetString");
        var GetIntegerv = functionProvider.getFunctionAddress("glGetIntegerv");

        if (GetError == NULL || GetString == NULL || GetIntegerv == NULL) {
            throw new IllegalStateException(
                "Core OpenGL ES functions could not be found. Make sure that the OpenGL ES library has been loaded correctly."
            );
        }

        var errorCode = BINDING.GetError(MemorySegment.ofAddress(GetError));
        if (errorCode != GL_NO_ERROR) {
            apiLog(String.format("An OpenGL ES context was in an error state before the creation of its capabilities instance. Error: [0x%X]", errorCode));
        }

        int majorVersion;
        int minorVersion;

        try (var stack = stackPush()) {
            var pi = stack.ints(0);

            // Try the 3.0+ version query first
            BINDING.GetIntegerv(MemorySegment.ofAddress(GetIntegerv), GL_MAJOR_VERSION, memAddress(pi));
            if (BINDING.GetError(MemorySegment.ofAddress(GetError)) == GL_NO_ERROR && 3 <= (majorVersion = pi.get(0))) {
                // We're on an 3.0+ context.
                BINDING.GetIntegerv(MemorySegment.ofAddress(GetIntegerv), GL_MINOR_VERSION, memAddress(pi));
                minorVersion = pi.get(0);
            } else {
                // Fallback to the string query.
                var versionString = memUTF8Safe(BINDING.GetString(MemorySegment.ofAddress(GetString), GL_VERSION));
                if (versionString == null || BINDING.GetError(MemorySegment.ofAddress(GetError)) != GL_NO_ERROR) {
                    throw new IllegalStateException("There is no OpenGL ES context current in the current thread.");
                }

                var version = apiParseVersion(versionString);

                majorVersion = version.major();
                minorVersion = version.minor();
            }
        }

        if (majorVersion < 2) {
            throw new IllegalStateException("OpenGL ES 2.0 is required.");
        }

        int[] GL_VERSIONS = {
            -1, // OpenGL ES 1.0 not supported
            0, // OpenGL ES 2.0
            2 // OpenGL ES 3.0 to 3.2
        };

        Set<String> supportedExtensions = new HashSet<>(128);

        var maxMajor = min(majorVersion, GL_VERSIONS.length);
        if (MAX_VERSION != null) {
            maxMajor = min(MAX_VERSION.major(), maxMajor);
        }
        for (var M = 2; M <= maxMajor; M++) {
            var maxMinor = GL_VERSIONS[M - 1];
            if (M == majorVersion) {
                maxMinor = min(minorVersion, maxMinor);
            }
            if (MAX_VERSION != null && M == MAX_VERSION.major()) {
                maxMinor = min(MAX_VERSION.minor(), maxMinor);
            }

            for (var m = 0; m <= maxMinor; m++) {
                supportedExtensions.add("GLES" + M + m);
            }
        }

        if (majorVersion < 3) {
            // Parse EXTENSIONS string
            var extensionsString = memASCIISafe(BINDING.GetString(MemorySegment.ofAddress(GetString), GL_EXTENSIONS));
            if (extensionsString != null) {
                var tokenizer = new StringTokenizer(extensionsString);
                while (tokenizer.hasMoreTokens()) {
                    supportedExtensions.add(tokenizer.nextToken());
                }
            }
        } else {
            // Use indexed EXTENSIONS
            int extensionCount;

            try (var stack = stackPush()) {
                var pi = stack.ints(0);

                BINDING.GetIntegerv(MemorySegment.ofAddress(GetIntegerv), GL_NUM_EXTENSIONS, memAddress(pi));
                extensionCount = pi.get(0);
            }

            var GetStringi = apiGetFunctionAddress(functionProvider, "glGetStringi");
            for (var i = 0; i < extensionCount; i++) {
                supportedExtensions.add(memASCII(BINDING.GetStringi(GetStringi, GL_EXTENSIONS, i)));
            }
        }
        apiFilterExtensions(supportedExtensions, Configuration.OPENGLES_EXTENSION_FILTER);

        var caps = new GLESCapabilities(functionProvider, supportedExtensions, bufferFactory == null ? BufferUtils::createPointerBuffer : bufferFactory);

        setCapabilities(caps);

        return caps;
    }

}