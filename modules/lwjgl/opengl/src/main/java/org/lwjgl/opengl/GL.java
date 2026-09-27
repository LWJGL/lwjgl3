/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 */
package org.lwjgl.opengl;

import org.jspecify.annotations.*;
import org.lwjgl.*;
import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;
import org.lwjgl.system.windows.*;

import java.lang.foreign.*;
import java.lang.invoke.*;
import java.nio.*;
import java.util.*;
import java.util.function.*;

import static java.lang.Math.*;
import static org.lwjgl.opengl.GL32C.*;
import static org.lwjgl.opengl.GLX.*;
import static org.lwjgl.opengl.GLX11.*;
import static org.lwjgl.opengl.WGL.*;
import static org.lwjgl.system.APIUtil.*;
import static org.lwjgl.system.Checks.*;
import static org.lwjgl.system.MemoryStack.*;
import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;
import static org.lwjgl.system.windows.WindowsUtil.*;

/**
 * This class must be used before any OpenGL function is called. It has the following responsibilities:
 * <ul>
 * <li>Loads the OpenGL native library into the JVM process.</li>
 * <li>Creates instances of {@link GLCapabilities} classes. A {@code GLCapabilities} instance contains flags for functionality that is available in an OpenGL
 * context. Internally, it also contains function pointers that are only valid in that specific OpenGL context.</li>
 * <li>Maintains thread-local state for {@code GLCapabilities} instances, corresponding to OpenGL contexts that are current in those threads.</li>
 * </ul>
 *
 * <h3>Library lifecycle</h3>
 * <p>The OpenGL library is loaded automatically when this class is initialized. Set the {@link Configuration#OPENGL_EXPLICIT_INIT} option to override this
 * behavior. Manual loading/unloading can be achieved with the {@link #create} and {@link #destroy} functions. The name of the library loaded can be overridden
 * with the {@link Configuration#OPENGL_LIBRARY_NAME} option. The maximum OpenGL version loaded can be set with the {@link Configuration#OPENGL_MAXVERSION}
 * option. This can be useful to ensure that no functionality above a specific version is used during development.</p>
 *
 * <h3>GLCapabilities creation</h3>
 * <p>Instances of {@code GLCapabilities} can be created with the {@link #createCapabilities} method. An OpenGL context must be current in the current thread
 * before it is called. Calling this method is expensive, so the {@code GLCapabilities} instance should be associated with the OpenGL context and reused as
 * necessary.</p>
 *
 * <h3>Thread-local state</h3>
 * <p>Before a function for a given OpenGL context can be called, the corresponding {@code GLCapabilities} instance must be passed to the
 * {@link #setCapabilities} method. The user is also responsible for clearing the current {@code GLCapabilities} instance when the context is destroyed or made
 * current in another thread.</p>
 *
 * <p>Note that the {@link #createCapabilities} method implicitly calls {@link #setCapabilities} with the newly created instance.</p>
 */
public final class GL {

    static final class LazyInit {
        static final FFMConfig BINDER_CONFIG = ffmConfigBuilder(MethodHandles.lookup()).build();
    }

    static final FFMConfig LIBRARY_CONFIG = LazyInit.BINDER_CONFIG
        .withSymbolLookup(name -> Optional.of(apiGetFunctionAddress(getFunctionProvider(), name)));

    public static final Binding BINDING = ffmGenerate(Binding.class, LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("gl")
    public interface Binding {
        @FFMNoPrefix @FFMPointer long getProcAddress(MemorySegment functionAddress, @FFMNullable @FFMPointer long functionName);

        int GetError(MemorySegment functionAddress);
        void GetIntegerv(MemorySegment functionAddress, @FFMUnsigned int pname, @FFMNullable @FFMPointer long params);
        @FFMPointer long GetString(MemorySegment functionAddress, @FFMUnsigned int name);
        @FFMPointer long GetStringi(MemorySegment functionAddress, @FFMUnsigned int name, @FFMUnsigned int index);

        @FFMNoPrefix @FFMPointer long wglGetExtensionsStringARB(MemorySegment functionAddress, @FFMNullable @FFMPointer long hdc);
        @FFMNoPrefix @FFMPointer long wglGetExtensionsStringEXT(MemorySegment functionAddress);

        @FFMPointer long XGetClientString(MemorySegment functionAddress, @FFMNullable @FFMPointer long display, int name);
        @FFMPointer long XQueryExtensionsString(MemorySegment functionAddress, @FFMNullable @FFMPointer long display, int screen);
    }

    private static final @Nullable APIVersion MAX_VERSION;

    private static @Nullable FunctionProvider functionProvider;

    private static final ThreadLocal<@Nullable GLCapabilities> capabilitiesTLS = new ThreadLocal<>();

    private static @Nullable WGLCapabilities capabilitiesWGL;

    private static @Nullable GLXCapabilities capabilitiesGLXClient;
    private static @Nullable GLXCapabilities capabilitiesGLX;

    static {
        Library.loadSystem(System::load, System::loadLibrary, GL.class, "org.lwjgl.opengl", Platform.mapLibraryNameBundled("lwjgl_opengl"));

        MAX_VERSION = apiParseVersion(Configuration.OPENGL_MAXVERSION);

        if (!Configuration.OPENGL_EXPLICIT_INIT.get(false)) {
            create();
        }
    }

    private GL() { }

    /** Ensures that the lwjgl_opengl shared library has been loaded. */
    static void initialize() {
        // intentionally empty to trigger static initializer
    }

    /** Loads the OpenGL native library, using the default library name. */
    public static void create() {
        SharedLibrary GL = null;

        var contextAPI = Configuration.OPENGL_CONTEXT_API.get();

        var tryEGL = "EGL".equals(contextAPI) || (contextAPI == null && isWayland());
        if (tryEGL) {
            GL = loadEGL();
        } else if ("OSMesa".equals(contextAPI)) {
            GL = loadOSMesa();
        }

        if (GL == null) {
            GL = loadNative();
            if (GL == null && !"native".equals(contextAPI)) {
                if (!tryEGL) {
                    GL = loadEGL();
                }
                if (GL == null && !"OSMesa".equals(contextAPI)) {
                    GL = loadOSMesa();
                }
            }
        }

        if (GL == null) {
            throw new IllegalStateException("There is no OpenGL context management API available.");
        }

        create(GL);
    }

    private static boolean isWayland() {
        return switch (Platform.get()) {
            // The following matches the test GLFW does to enable the Wayland backend.
            case FREEBSD, LINUX -> "wayland".equals(System.getenv("XDG_SESSION_TYPE")) && System.getenv("WAYLAND_DISPLAY") != null;
            default -> false;
        };
    }

    private static @Nullable SharedLibrary loadNative() {
        try {
            return Library.loadNative(GL.class, "org.lwjgl.opengl", Configuration.OPENGL_LIBRARY_NAME, Configuration.OPENGL_LIBRARY_NAME_DEFAULTS());
        } catch (Throwable _) {
            apiLog("[GL] Failed to initialize context management based on native OpenGL platform API");
            return null;
        }
    }

    private static @Nullable SharedLibrary loadEGL() {
        try {
            return Library.loadNative(GL.class, "org.lwjgl.opengl", Configuration.EGL_LIBRARY_NAME, Configuration.EGL_LIBRARY_NAME_DEFAULTS());
        } catch (Throwable _) {
            apiLog("[GL] Failed to initialize context management based on EGL");
            return null;
        }
    }

    private static @Nullable SharedLibrary loadOSMesa() {
        try {
            return Library.loadNative(GL.class, "org.lwjgl.opengl", Configuration.OPENGL_OSMESA_LIBRARY_NAME, Configuration.OPENGL_OSMESA_LIBRARY_NAME_DEFAULTS());
        } catch (Throwable _) {
            apiLog("[GL] Failed to initialize context management based on OSMesa");
            return null;
        }
    }

    /**
     * Loads the OpenGL native library, using the specified library name.
     *
     * @param libName the native library name
     */
    public static void create(String libName) {
        create(Library.loadNative(GL.class, "org.lwjgl.opengl", libName));
    }

    private static void create(SharedLibrary OPENGL) {
        try {
            create((FunctionProvider)new SharedLibrary.Delegate(OPENGL) {
                private final MemorySegment GetProcAddress;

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

                    this.GetProcAddress = GetProcAddress == NULL ? MemorySegment.NULL : MemorySegment.ofAddress(GetProcAddress);
                }

                @Override
                public long getFunctionAddress(ByteBuffer functionName) {
                    var address = GetProcAddress == MemorySegment.NULL ? NULL : BINDING.getProcAddress(GetProcAddress, memAddress(functionName));
                    if (address == NULL) {
                        address = library.getFunctionAddress(functionName);
                        if (address == NULL && DEBUG_FUNCTIONS) {
                            apiLogMissing("GL", functionName);
                        }
                    }

                    return address;
                }
            });
        } catch (RuntimeException e) {
            OPENGL.free();
            throw e;
        }
    }

    /**
     * Initializes OpenGL with the specified {@link FunctionProvider}. This method can be used to implement custom OpenGL library loading.
     *
     * @param functionProvider the provider of OpenGL function addresses
     */
    public static void create(FunctionProvider functionProvider) {
        if (GL.functionProvider != null) {
            throw new IllegalStateException("OpenGL library has already been loaded.");
        }

        GL.functionProvider = functionProvider;
        ThreadLocalUtil.setFunctionMissingAddresses(GLCapabilities.ADDRESS_BUFFER_SIZE);
    }

    /** Unloads the OpenGL native library. */
    public static void destroy() {
        if (functionProvider == null) {
            return;
        }

        ThreadLocalUtil.setFunctionMissingAddresses(0);

        capabilitiesWGL = null;
        capabilitiesGLX = null;

        if (functionProvider instanceof NativeResource resource) {
            resource.free();
        }
        functionProvider = null;
    }

    /** Returns the {@link FunctionProvider} for the OpenGL native library. */
    public static @Nullable FunctionProvider getFunctionProvider() {
        return functionProvider;
    }

    /**
     * Sets the {@link GLCapabilities} of the OpenGL context that is current in the current thread.
     *
     * <p>This {@code GLCapabilities} instance will be used by any OpenGL call in the current thread, until {@code setCapabilities} is called again with a
     * different value.</p>
     */
    public static void setCapabilities(@Nullable GLCapabilities caps) {
        capabilitiesTLS.set(caps);
        ThreadLocalUtil.setCapabilities(caps == null ? NULL : memAddress(caps.addresses));
    }

    /**
     * Returns the {@link GLCapabilities} of the OpenGL context that is current in the current thread.
     *
     * @throws IllegalStateException if {@link #setCapabilities} has never been called in the current thread or was last called with a {@code null} value
     */
    public static GLCapabilities getCapabilities() {
        return checkCapabilities(capabilitiesTLS.get());
    }

    private static GLCapabilities checkCapabilities(@Nullable GLCapabilities caps) {
        if (CHECKS && caps == null) {
            throw new IllegalStateException(
                """
                No GLCapabilities instance set for the current thread. Possible solutions:
                \ta) Call GL.createCapabilities() after making a context current in the current thread.
                \tb) Call GL.setCapabilities() if a GLCapabilities instance already exists for the current context."""
            );
        }
        //noinspection ConstantConditions
        return caps;
    }

    /**
     * Returns the WGL capabilities.
     *
     * <p>This method may only be used on Windows.</p>
     */
    public static WGLCapabilities getCapabilitiesWGL() {
        if (capabilitiesWGL == null) {
            capabilitiesWGL = createCapabilitiesWGLDummy();
        }

        return capabilitiesWGL;
    }

    /** Returns the GLX client capabilities. */
    static GLXCapabilities getCapabilitiesGLXClient() {
        if (capabilitiesGLXClient == null) {
            capabilitiesGLXClient = initCapabilitiesGLX(true);
        }

        return capabilitiesGLXClient;
    }

    /**
     * Returns the GLX capabilities.
     *
     * <p>This method may only be used on Linux.</p>
     */
    public static GLXCapabilities getCapabilitiesGLX() {
        if (capabilitiesGLX == null) {
            capabilitiesGLX = initCapabilitiesGLX(false);
        }

        return capabilitiesGLX;
    }

    private static GLXCapabilities initCapabilitiesGLX(boolean client) {
        var display = Xlib.$.XOpenDisplay(NULL);
        try {
            return createCapabilitiesGLX(display, client ? -1 : Xlib.$.XDefaultScreen(display));
        } finally {
            Xlib.$.XCloseDisplay(display);
        }
    }

    /**
     * Creates a new {@link GLCapabilities} instance for the OpenGL context that is current in the current thread.
     *
     * <p>Depending on the current context, the instance returned may or may not contain the deprecated functionality removed since OpenGL version 3.1.</p>
     *
     * <p>This method calls {@link #setCapabilities(GLCapabilities)} with the new instance before returning.</p>
     *
     * @return the GLCapabilities instance
     */
    public static GLCapabilities createCapabilities() {
        return createCapabilities(null);
    }

    /**
     * Creates a new {@link GLCapabilities} instance for the OpenGL context that is current in the current thread.
     *
     * <p>Depending on the current context, the instance returned may or may not contain the deprecated functionality removed since OpenGL version 3.1.</p>
     *
     * <p>This method calls {@link #setCapabilities(GLCapabilities)} with the new instance before returning.</p>
     *
     * @param bufferFactory a function that allocates a {@link PointerBuffer} given a size. The buffer must be filled with zeroes. If {@code null}, LWJGL will
     *                      allocate a GC-managed buffer internally.
     *
     * @return the GLCapabilities instance
     */
    public static GLCapabilities createCapabilities(@Nullable IntFunction<PointerBuffer> bufferFactory) {
        return createCapabilities(false, bufferFactory);
    }

    /**
     * Creates a new {@link GLCapabilities} instance for the OpenGL context that is current in the current thread.
     *
     * <p>Depending on the current context, the instance returned may or may not contain the deprecated functionality removed since OpenGL version 3.1. The
     * {@code forwardCompatible} flag will force LWJGL to not load the deprecated functions, even if the current context exposes them.</p>
     *
     * <p>This method calls {@link #setCapabilities(GLCapabilities)} with the new instance before returning.</p>
     *
     * @param forwardCompatible if true, LWJGL will create forward compatible capabilities
     *
     * @return the GLCapabilities instance
     */
    public static GLCapabilities createCapabilities(boolean forwardCompatible) {
        return createCapabilities(forwardCompatible, null);
    }

    /**
     * Creates a new {@link GLCapabilities} instance for the OpenGL context that is current in the current thread.
     *
     * <p>Depending on the current context, the instance returned may or may not contain the deprecated functionality removed since OpenGL version 3.1. The
     * {@code forwardCompatible} flag will force LWJGL to not load the deprecated functions, even if the current context exposes them.</p>
     *
     * <p>This method calls {@link #setCapabilities(GLCapabilities)} with the new instance before returning.</p>
     *
     * @param forwardCompatible if true, LWJGL will create forward compatible capabilities
     * @param bufferFactory     a function that allocates a {@link PointerBuffer} given a size. If {@code null}, LWJGL will allocate a GC-managed buffer
     *                          internally.
     *
     * @return the GLCapabilities instance
     */
    @SuppressWarnings("AssignmentToMethodParameter")
    public static GLCapabilities createCapabilities(boolean forwardCompatible, @Nullable IntFunction<PointerBuffer> bufferFactory) {
        var functionProvider = GL.functionProvider;
        if (functionProvider == null) {
            throw new IllegalStateException("OpenGL library has not been loaded.");
        }

        // We don't have a current ContextCapabilities when this method is called
        // so we have to use the native bindings directly.
        var GetError    = functionProvider.getFunctionSegment("glGetError");
        var GetString   = functionProvider.getFunctionSegment("glGetString");
        var GetIntegerv = functionProvider.getFunctionSegment("glGetIntegerv");

        if (GetError == MemorySegment.NULL || GetString == MemorySegment.NULL || GetIntegerv == MemorySegment.NULL) {
            throw new IllegalStateException("Core OpenGL functions could not be found. Make sure that the OpenGL library has been loaded correctly.");
        }

        var errorCode = BINDING.GetError(GetError);
        if (errorCode != GL_NO_ERROR) {
            apiLog(String.format("An OpenGL context was in an error state before the creation of its capabilities instance. Error: 0x%X", errorCode));
        }

        int majorVersion;
        int minorVersion;

        try (var stack = stackPush()) {
            var version = stack.ints(0);

            // Try the 3.0+ version query first
            BINDING.GetIntegerv(GetIntegerv, GL_MAJOR_VERSION, memAddress(version));
            if (BINDING.GetError(GetError) == GL_NO_ERROR && 3 <= (majorVersion = version.get(0))) {
                // We're on an 3.0+ context.
                BINDING.GetIntegerv(GetIntegerv, GL_MINOR_VERSION, memAddress(version));
                minorVersion = version.get(0);
            } else {
                // Fallback to the string query.
                var versionString = memUTF8Safe(BINDING.GetString(GetString, GL_VERSION));
                if (versionString == null || BINDING.GetError(GetError) != GL_NO_ERROR) {
                    throw new IllegalStateException("There is no OpenGL context current in the current thread.");
                }

                var apiVersion = apiParseVersion(versionString);

                majorVersion = apiVersion.major();
                minorVersion = apiVersion.minor();
            }
        }

        if (majorVersion < 1 || (majorVersion == 1 && minorVersion < 1)) {
            throw new IllegalStateException("OpenGL 1.1 is required.");
        }

        int[] GL_VERSIONS = {
            5, // OpenGL 1.1 to 1.5
            1, // OpenGL 2.0 to 2.1
            3, // OpenGL 3.0 to 3.3
            6, // OpenGL 4.0 to 4.6
        };

        Set<String> supportedExtensions = new HashSet<>(512);

        var maxMajor = min(majorVersion, GL_VERSIONS.length);
        if (MAX_VERSION != null) {
            maxMajor = min(MAX_VERSION.major(), maxMajor);
        }
        for (var M = 1; M <= maxMajor; M++) {
            var maxMinor = GL_VERSIONS[M - 1];
            if (M == majorVersion) {
                maxMinor = min(minorVersion, maxMinor);
            }
            if (MAX_VERSION != null && M == MAX_VERSION.major()) {
                maxMinor = min(MAX_VERSION.minor(), maxMinor);
            }

            for (var m = M == 1 ? 1 : 0; m <= maxMinor; m++) {
                supportedExtensions.add("OpenGL" + M + m);
            }
        }

        if (majorVersion < 3) {
            // Parse EXTENSIONS string
            var extensionsString = memASCIISafe(BINDING.GetString(GetString, GL_EXTENSIONS));
            if (extensionsString != null) {
                var tokenizer = new StringTokenizer(extensionsString);
                while (tokenizer.hasMoreTokens()) {
                    supportedExtensions.add(tokenizer.nextToken());
                }
            }
        } else {
            // Use indexed EXTENSIONS
            try (var stack = stackPush()) {
                var pi = stack.ints(0);

                BINDING.GetIntegerv(GetIntegerv, GL_NUM_EXTENSIONS, memAddress(pi));
                var extensionCount = pi.get(0);

                var GetStringi = apiGetFunctionAddress(functionProvider, "glGetStringi");
                for (var i = 0; i < extensionCount; i++) {
                    supportedExtensions.add(memASCII(BINDING.GetStringi(GetStringi, GL_EXTENSIONS, i)));
                }

                // In real drivers, we may encounter the following weird scenarios:
                // - 3.1 context without GL_ARB_compatibility but with deprecated functionality exposed and working.
                // - Core or forward-compatible context with GL_ARB_compatibility exposed, but not working when used.
                // We ignore these and go by the spec.

                // Force forwardCompatible to true if the context is a forward-compatible context.
                BINDING.GetIntegerv(GetIntegerv, GL_CONTEXT_FLAGS, memAddress(pi));
                if ((pi.get(0) & GL_CONTEXT_FLAG_FORWARD_COMPATIBLE_BIT) != 0) {
                    forwardCompatible = true;
                } else {
                    // Force forwardCompatible to true if the context is a core profile context.
                    if ((3 < majorVersion || 1 <= minorVersion)) { // OpenGL 3.1+
                        if (3 < majorVersion || 2 <= minorVersion) { // OpenGL 3.2+
                            BINDING.GetIntegerv(GetIntegerv, GL_CONTEXT_PROFILE_MASK, memAddress(pi));
                            if ((pi.get(0) & GL_CONTEXT_CORE_PROFILE_BIT) != 0) {
                                forwardCompatible = true;
                            }
                        } else {
                            forwardCompatible = !supportedExtensions.contains("GL_ARB_compatibility");
                        }
                    }
                }
            }
        }
        apiFilterExtensions(supportedExtensions, Configuration.OPENGL_EXTENSION_FILTER);

        var caps = new GLCapabilities(functionProvider, supportedExtensions, forwardCompatible, bufferFactory == null
            ? BufferUtils::createPointerBuffer
            : bufferFactory);

        setCapabilities(caps);

        return caps;
    }

    /** Creates a dummy context and retrieves the WGL capabilities. */
    private static WGLCapabilities createCapabilitiesWGLDummy() {
        var hdc = wglGetCurrentDC(); // just use the current context if one exists
        if (hdc != NULL) {
            return createCapabilitiesWGL(hdc);
        }

        var classAtom = (short)0;
        var hwnd      = NULL;
        var hglrc     = NULL;
        try (var stack = stackPush()) {
            // The Win32 bindings capture GetLastError in this state and the WGL bindings write it to pi.
            var state = stack.calloc(Linker.Option.captureStateLayout());

            var pi = memIntBuffer(state.address() + CAPTURE_STATE_OFFSET_GetLastError, 1);

            var wc = WNDCLASSEX.$.allocate(stack)
                .cbSize((int)WNDCLASSEX.$.layout().byteSize())
                .style(Win32.CS_HREDRAW | Win32.CS_VREDRAW)
                .lpfnWndProc(Win32.USER32.getFunctionAddress("DefWindowProcW"))
                .hInstance(WindowsLibrary.HINSTANCE)
                .lpszClassName(memAddress(stack.UTF16("WGL")));

            classAtom = User32.$.RegisterClassEx(state, wc);
            if (classAtom == 0) {
                windowsThrowException("Failed to register WGL window class", pi);
            }

            hwnd = User32.$.CreateWindowEx(
                state,
                0, classAtom & 0xFFFF, NULL,
                Win32.WS_OVERLAPPEDWINDOW | Win32.WS_CLIPCHILDREN | Win32.WS_CLIPSIBLINGS,
                0, 0, 1, 1,
                NULL, NULL, NULL, NULL
            );
            if (hwnd == NULL) {
                windowsThrowException("Failed to create WGL window", pi);
            }

            hdc = check(User32.$.GetDC(hwnd));

            var pfdSize = (int)PIXELFORMATDESCRIPTOR.$.layout().byteSize();

            var pfd = PIXELFORMATDESCRIPTOR.$.allocate(stack)
                .nSize((short)pfdSize)
                .nVersion((short)1)
                .dwFlags(Win32.PFD_SUPPORT_OPENGL); // we don't care about anything else

            var pixelFormat = GDI32.$.ChoosePixelFormat(state, hdc, pfd);
            if (pixelFormat == 0) {
                windowsThrowException("Failed to choose an OpenGL-compatible pixel format", pi);
            }

            if (GDI32.$.DescribePixelFormat(state, hdc, pixelFormat, pfdSize, pfd) == 0) {
                windowsThrowException("Failed to obtain pixel format information", pi);
            }

            if (!GDI32.$.SetPixelFormat(state, hdc, pixelFormat, pfd)) {
                windowsThrowException("Failed to set the pixel format", pi);
            }

            hglrc = check(wglCreateContext(null, hdc));
            if (!wglMakeCurrent(pi, hdc, hglrc)) {
                windowsThrowException("Failed to make context current", pi);
            }

            return createCapabilitiesWGL(hdc);
        } finally {
            if (hglrc != NULL) {
                wglMakeCurrent(null, NULL, NULL);
                wglDeleteContext(null, hglrc);
            }

            if (hwnd != NULL) {
                User32.$.DestroyWindow(hwnd);
            }

            if (classAtom != 0) {
                User32.$.UnregisterClass(classAtom & 0xFFFF, WindowsLibrary.HINSTANCE);
            }
        }
    }

    /**
     * Creates a {@link WGLCapabilities} instance for the context that is current in the current thread.
     *
     * <p>This method may only be used on Windows.</p>
     */
    public static WGLCapabilities createCapabilitiesWGL() {
        var hdc = wglGetCurrentDC();
        if (hdc == NULL) {
            throw new IllegalStateException("Failed to retrieve the device context of the current OpenGL context");
        }

        return createCapabilitiesWGL(hdc);
    }

    /**
     * Creates a {@link WGLCapabilities} instance for the specified device context.
     *
     * @param hdc the device context handle ({@code HDC})
     */
    private static WGLCapabilities createCapabilitiesWGL(long hdc) {
        var functionProvider = GL.functionProvider;
        if (functionProvider == null) {
            throw new IllegalStateException("OpenGL library has not been loaded.");
        }

        String extensionsString = null;

        var wglGetExtensionsString = functionProvider.getFunctionSegment("wglGetExtensionsStringARB");
        if (wglGetExtensionsString != MemorySegment.NULL) {
            extensionsString = memASCII(BINDING.wglGetExtensionsStringARB(wglGetExtensionsString, hdc));
        } else {
            wglGetExtensionsString = functionProvider.getFunctionSegment("wglGetExtensionsStringEXT");
            if (wglGetExtensionsString != MemorySegment.NULL) {
                extensionsString = memASCII(BINDING.wglGetExtensionsStringEXT(wglGetExtensionsString));
            }
        }

        Set<String> supportedExtensions = new HashSet<>(32);

        if (extensionsString != null) {
            var tokenizer = new StringTokenizer(extensionsString);
            while (tokenizer.hasMoreTokens()) {
                supportedExtensions.add(tokenizer.nextToken());
            }
        }

        apiFilterExtensions(supportedExtensions, Configuration.OPENGL_EXTENSION_FILTER);

        return new WGLCapabilities(functionProvider, supportedExtensions);
    }

    /**
     * Creates a {@link GLXCapabilities} instance for the default screen of the specified X connection.
     *
     * <p>This method may only be used on Linux.</p>
     *
     * @param display the X connection handle ({@code DISPLAY})
     */
    public static GLXCapabilities createCapabilitiesGLX(long display) {
        return createCapabilitiesGLX(display, Xlib.$.XDefaultScreen(display));
    }

    /**
     * Creates a {@link GLXCapabilities} instance for the specified screen of the specified X connection.
     *
     * <p>This method may only be used on Linux.</p>
     *
     * @param display the X connection handle ({@code DISPLAY})
     * @param screen  the screen index
     */
    public static GLXCapabilities createCapabilitiesGLX(long display, int screen) {
        var functionProvider = GL.functionProvider;
        if (functionProvider == null) {
            throw new IllegalStateException("OpenGL library has not been loaded.");
        }

        int majorVersion;
        int minorVersion;

        try (var stack = stackPush()) {
            var piMajor = stack.ints(0);
            var piMinor = stack.ints(0);

            if (!glXQueryVersion(display, piMajor, piMinor)) {
                throw new IllegalStateException("Failed to query GLX version");
            }

            majorVersion = piMajor.get(0);
            minorVersion = piMinor.get(0);
            if (majorVersion != 1) {
                throw new IllegalStateException("Invalid GLX major version: " + majorVersion);
            }
        }

        Set<String> supportedExtensions = new HashSet<>(32);

        int[][] GLX_VERSIONS = {
            {1, 2, 3, 4}
        };

        for (var major = 1; major <= GLX_VERSIONS.length; major++) {
            var minors = GLX_VERSIONS[major - 1];
            for (var minor : minors) {
                if (major < majorVersion || (major == majorVersion && minor <= minorVersion)) {
                    supportedExtensions.add("GLX" + major + minor);
                }
            }
        }

        if (1 <= minorVersion) {
            String extensionsString;

            if (screen == -1) {
                var glXGetClientString = functionProvider.getFunctionSegment("glXGetClientString");
                extensionsString = memASCIISafe(BINDING.XGetClientString(glXGetClientString, display, GLX_EXTENSIONS));
            } else {
                var glXQueryExtensionsString = functionProvider.getFunctionSegment("glXQueryExtensionsString");
                extensionsString = memASCIISafe(BINDING.XQueryExtensionsString(glXQueryExtensionsString, display, screen));
            }

            if (extensionsString != null) {
                var tokenizer = new StringTokenizer(extensionsString);
                while (tokenizer.hasMoreTokens()) {
                    supportedExtensions.add(tokenizer.nextToken());
                }
            }
        }

        apiFilterExtensions(supportedExtensions, Configuration.OPENGL_EXTENSION_FILTER);

        return new GLXCapabilities(functionProvider, supportedExtensions);
    }

    /** The Win32 libraries and constants that {@link #createCapabilitiesWGLDummy} uses to create a window with an OpenGL pixel format. */
    private static final class Win32 {
        static final SharedLibrary USER32 = Library.loadNative(GL.class, "org.lwjgl.opengl", "user32");
        static final SharedLibrary GDI32  = Library.loadNative(GL.class, "org.lwjgl.opengl", "gdi32");

        static final int
            CS_VREDRAW          = 0x0001,
            CS_HREDRAW          = 0x0002,
            WS_OVERLAPPEDWINDOW = 0x00CF0000,
            WS_CLIPCHILDREN     = 0x02000000,
            WS_CLIPSIBLINGS     = 0x04000000,
            PFD_SUPPORT_OPENGL  = 0x00000020;
    }

    @FFMDefinition("""
    typedef struct tagWNDCLASSEXW {
        UINT      cbSize;
        UINT      style;
        WNDPROC   lpfnWndProc;
        int       cbClsExtra;
        int       cbWndExtra;
        HINSTANCE hInstance;
        HICON     hIcon;
        HCURSOR   hCursor;
        HBRUSH    hbrBackground;
        LPCWSTR   lpszMenuName;
        LPCWSTR   lpszClassName;
        HICON     hIconSm;
    } WNDCLASSEXW;""")
    private interface WNDCLASSEX {
        StructBinder<WNDCLASSEX> $ = ffmStruct(WNDCLASSEX.class, LazyInit.BINDER_CONFIG)
            .m("cbSize", unsigned_int)
            .m("style", unsigned_int)
            .m("lpfnWndProc", opaque.p())
            .m("cbClsExtra", cint)
            .m("cbWndExtra", cint)
            .m("hInstance", opaque.p())
            .m("hIcon", opaque.p())
            .m("hCursor", opaque.p())
            .m("hbrBackground", opaque.p())
            .m("lpszMenuName", opaque.p())
            .m("lpszClassName", opaque.p())
            .m("hIconSm", opaque.p())
            .build();

        WNDCLASSEX cbSize(int cbSize);
        WNDCLASSEX style(int style);
        WNDCLASSEX lpfnWndProc(@FFMPointer long lpfnWndProc);
        WNDCLASSEX hInstance(@FFMPointer long hInstance);
        WNDCLASSEX lpszClassName(@FFMPointer long lpszClassName);
    }

    @FFMDefinition("""
    typedef struct tagPIXELFORMATDESCRIPTOR {
        WORD  nSize;
        WORD  nVersion;
        DWORD dwFlags;
        BYTE  iPixelType;
        BYTE  cColorBits;
        BYTE  cRedBits;
        BYTE  cRedShift;
        BYTE  cGreenBits;
        BYTE  cGreenShift;
        BYTE  cBlueBits;
        BYTE  cBlueShift;
        BYTE  cAlphaBits;
        BYTE  cAlphaShift;
        BYTE  cAccumBits;
        BYTE  cAccumRedBits;
        BYTE  cAccumGreenBits;
        BYTE  cAccumBlueBits;
        BYTE  cAccumAlphaBits;
        BYTE  cDepthBits;
        BYTE  cStencilBits;
        BYTE  cAuxBuffers;
        BYTE  iLayerType;
        BYTE  bReserved;
        DWORD dwLayerMask;
        DWORD dwVisibleMask;
        DWORD dwDamageMask;
    } PIXELFORMATDESCRIPTOR;""")
    private interface PIXELFORMATDESCRIPTOR {
        StructBinder<PIXELFORMATDESCRIPTOR> $ = ffmStruct(PIXELFORMATDESCRIPTOR.class, LazyInit.BINDER_CONFIG)
            .m("nSize", uint16_t)
            .m("nVersion", uint16_t)
            .m("dwFlags", uint32_t)
            .m("iPixelType", uint8_t)
            .m("cColorBits", uint8_t)
            .m("cRedBits", uint8_t)
            .m("cRedShift", uint8_t)
            .m("cGreenBits", uint8_t)
            .m("cGreenShift", uint8_t)
            .m("cBlueBits", uint8_t)
            .m("cBlueShift", uint8_t)
            .m("cAlphaBits", uint8_t)
            .m("cAlphaShift", uint8_t)
            .m("cAccumBits", uint8_t)
            .m("cAccumRedBits", uint8_t)
            .m("cAccumGreenBits", uint8_t)
            .m("cAccumBlueBits", uint8_t)
            .m("cAccumAlphaBits", uint8_t)
            .m("cDepthBits", uint8_t)
            .m("cStencilBits", uint8_t)
            .m("cAuxBuffers", uint8_t)
            .m("iLayerType", uint8_t)
            .m("bReserved", uint8_t)
            .m("dwLayerMask", uint32_t)
            .m("dwVisibleMask", uint32_t)
            .m("dwDamageMask", uint32_t)
            .build();

        PIXELFORMATDESCRIPTOR nSize(short nSize);
        PIXELFORMATDESCRIPTOR nVersion(short nVersion);
        PIXELFORMATDESCRIPTOR dwFlags(int dwFlags);
    }

    private interface User32 {
        User32 $ = ffmGenerate(User32.class, apiGetFFMConfig(Win32.USER32, LazyInit.BINDER_CONFIG));

        @FFMName("RegisterClassExW") short RegisterClassEx(@FFMCaptureCallState("GetLastError") MemorySegment lastError, WNDCLASSEX lpwcx);
        @FFMName("UnregisterClassW") @FFMBooleanInt boolean UnregisterClass(@FFMPointer long lpClassName, @FFMNullable @FFMPointer long hInstance);
        @FFMName("CreateWindowExW") @FFMPointer long CreateWindowEx(
            @FFMCaptureCallState("GetLastError") MemorySegment lastError,
            int dwExStyle,
            @FFMPointer long lpClassName,
            @FFMNullable @FFMPointer long lpWindowName,
            int dwStyle,
            int X,
            int Y,
            int nWidth,
            int nHeight,
            @FFMNullable @FFMPointer long hWndParent,
            @FFMNullable @FFMPointer long hMenu,
            @FFMNullable @FFMPointer long hInstance,
            @FFMNullable @FFMPointer long lpParam
        );
        @FFMBooleanInt boolean DestroyWindow(@FFMPointer long hWnd);
        @FFMPointer long GetDC(@FFMNullable @FFMPointer long hWnd);
    }

    private interface GDI32 {
        GDI32 $ = ffmGenerate(GDI32.class, apiGetFFMConfig(Win32.GDI32, LazyInit.BINDER_CONFIG));

        int ChoosePixelFormat(@FFMCaptureCallState("GetLastError") MemorySegment lastError, @FFMPointer long hdc, PIXELFORMATDESCRIPTOR ppfd);
        int DescribePixelFormat(@FFMCaptureCallState("GetLastError") MemorySegment lastError, @FFMPointer long hdc, int iPixelFormat, @FFMUnsigned int nBytes, PIXELFORMATDESCRIPTOR ppfd);
        @FFMBooleanInt boolean SetPixelFormat(@FFMCaptureCallState("GetLastError") MemorySegment lastError, @FFMPointer long hdc, int format, PIXELFORMATDESCRIPTOR ppfd);
    }

    /** The Xlib functions that the GLX capabilities need. */
    private interface Xlib {
        SharedLibrary X11 = Library.loadNative(GL.class, "org.lwjgl.opengl", null, "libX11.so.6", "libX11.so");

        Xlib $ = ffmGenerate(Xlib.class, apiGetFFMConfig(X11, LazyInit.BINDER_CONFIG));

        @FFMPointer long XOpenDisplay(@FFMNullable @FFMPointer long display_name);
        int XCloseDisplay(@FFMPointer long display);
        int XDefaultScreen(@FFMPointer long display);
    }
}
