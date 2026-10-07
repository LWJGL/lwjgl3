/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 */
package org.lwjgl.system;

import org.jspecify.annotations.*;
import org.lwjgl.system.MemoryUtil.*;

import java.io.*;
import java.util.function.*;

/**
 * This class can be used to programmatically set the LWJGL runtime configuration. It is an alternative to using system properties.
 *
 * <p>Care must be taken when setting <em>static</em> options. Such options are only read once or cached in {@code static final} fields. They must be
 * configured through this class before touching any other LWJGL class.</p>
 */
public class Configuration<T> {

    /**
     * Takes priority over {@code java.library.path}.
     *
     * <p>It may contain one or more directory paths, separated by {@link File#pathSeparator}.</p>
     *
     * <p style="font-family: monospace">
     * Property: <b>org.lwjgl.librarypath</b>
     * <br>&nbsp; &nbsp;Usage: Dynamic<br>
     */
    public static final Configuration<String> LIBRARY_PATH = new Configuration<>("org.lwjgl.librarypath", StateInit.STRING);

    /**
     * Sets the mapping algorithm used to resolve the <b>name</b> of bundled shared libraries.
     *
     * <p>Supported values:</p>
     * <ul>
     * <li><em>default</em> - Maps {@code <libname>} to {@code <libname>}.</li>
     * <li><em>legacy</em> - alias for <em>default</em>.</li>
     * <li><em>&lt;classpath&gt;</em> - A class that implements the {@link Function Function&lt;String, String&gt;} interface. It will be instantiated using reflection.</li>
     * </ul>
     *
     * <p>When set programmatically, it can also be a {@link Function Function&lt;String, String&gt;} instance.</p>
     *
     * <p style="font-family: monospace">
     * Property: <b>org.lwjgl.system.bundledLibrary.nameMapper</b><br>
     * &nbsp; &nbsp; Type: String or a {@link Function Function&lt;String, String&gt;} instance<br>
     * &nbsp; &nbsp;Usage: Static</p>
     */
    public static final Configuration<Object> BUNDLED_LIBRARY_NAME_MAPPER =
        new Configuration<>("org.lwjgl.system.bundledLibrary.nameMapper", StateInit.STRING);

    /**
     * Sets the mapping algorithm used to resolve bundled shared libraries in the <b>classpath/modulepath</b>.
     *
     * <p>Supported values:</p>
     * <ul>
     * <li><em>default</em> - Maps {@code <libpath>} to {@code <arch>/<libpath>}.</li>
     * <li><em>legacy</em> - Maps {@code <libpath>} to {@code <libpath>}.</li>
     * <li><em>&lt;classpath&gt;</em> - A class that implements the {@link Function Function&lt;String, String&gt;} interface. It will be instantiated using reflection.</li>
     * </ul>
     *
     * <p>When set programmatically, it can also be a {@link Function Function&lt;String, String&gt;} instance.</p>
     *
     * <p style="font-family: monospace">
     * Property: <b>org.lwjgl.system.bundledLibrary.nameMapper</b><br>
     * &nbsp; &nbsp; Type: String or a {@link Function Function&lt;String, String&gt;} instance<br>
     * &nbsp; &nbsp;Usage: Static</p>
     */
    public static final Configuration<Object> BUNDLED_LIBRARY_PATH_MAPPER =
        new Configuration<>("org.lwjgl.system.bundledLibrary.pathMapper", StateInit.STRING);

    /**
     * Changes the temporary directory name created by LWJGL when extracting shared libraries from JAR files.
     *
     * <p>If this option is not set, it defaults to {@code lwjgl_<user name>}.</p>
     *
     * <p style="font-family: monospace">
     * Property: <b>org.lwjgl.system.SharedLibraryExtractDirectory</b>
     * <br>&nbsp; &nbsp;Usage: Dynamic<br>
     */
    public static final Configuration<String> SHARED_LIBRARY_EXTRACT_DIRECTORY = new Configuration<>(
        "org.lwjgl.system.SharedLibraryExtractDirectory",
        StateInit.STRING
    );

    /**
     * Changes the path where LWJGL extracts shared libraries from JAR files.
     *
     * <p>If this option is not set, LWJGL will try the following paths and the first successful will be used:</p>
     * <ul>
     * <li>{@code System.getProperty("java.io.tmpdir")}/extractDir/version/arch/</li>
     * <li>&lt;working directory&gt;/.extractDir/version/arch/</li>
     * <li>{@code System.getProperty("user.home")}/.extractDir/version/arch/</li>
     * <li>{@code Files.createTempDirectory("lwjgl", "")}</li>
     * </ul>
     *
     * <p>where:</p>
     *
     * <pre>{@code
     * extractDir = Configuration.SHARED_LIBRARY_EXTRACT_DIRECTORY
     * version = Version.getVersion().replace(' ', '-')
     * }</pre>
     *
     * <p style="font-family: monospace">
     * Property: <b>org.lwjgl.system.SharedLibraryExtractPath</b>
     * <br>&nbsp; &nbsp;Usage: Dynamic</p>
     */
    public static final Configuration<String> SHARED_LIBRARY_EXTRACT_PATH = new Configuration<>(
        "org.lwjgl.system.SharedLibraryExtractPath",
        StateInit.STRING
    );

    /**
     * When enabled, shared libraries found as regular files (not inside a JAR file) in the classpath will first be copied to the
     * {@link #SHARED_LIBRARY_EXTRACT_PATH}, then loaded from there.
     *
     * <p style="font-family: monospace">
     * Property: <b>org.lwjgl.system.SharedLibraryExtractForce</b>
     * <br>&nbsp; &nbsp;Usage: Dynamic</p>
     */
    public static final Configuration<Boolean> SHARED_LIBRARY_EXTRACT_FORCE = new Configuration<>(
        "org.lwjgl.system.SharedLibraryExtractForce",
        StateInit.BOOLEAN
    );

    /**
     * EXPERIMENTAL: Emulates {@link System#loadLibrary} behavior in {@link Library#loadNative(Class, String, String, boolean) Library.loadNative}.
     *
     * <p style="font-family: monospace">
     * Property: <b>org.lwjgl.system.EmulateSystemLoadLibrary</b>
     * <br>&nbsp; &nbsp;Usage: Dynamic</p>
     */
    public static final Configuration<Boolean> EMULATE_SYSTEM_LOADLIBRARY = new Configuration<>(
        "org.lwjgl.system.EmulateSystemLoadLibrary",
        StateInit.BOOLEAN
    );

    /**
     * Can be used to override the LWJGL library name.
     *
     * <p>It can be an absolute path.</p>
     *
     * <p style="font-family: monospace">
     * Property: <b>org.lwjgl.libname</b>
     * <br>&nbsp; &nbsp;Usage: Dynamic</p>
     */
    public static final Configuration<String> LIBRARY_NAME = new Configuration<>("org.lwjgl.libname", StateInit.STRING);

    /**
     * Overrides the default {@link MemoryUtil} backend.
     *
     * <p>Supported values:</p>
     * <ul>
     * <li><em>unsafe</em> - A backend implementation based on {@code jdk.internal.misc.Unsafe}. This is the default backend on JDK 25+ when the JVM is
     * launched with {@code --add-exports java.base/jdk.internal.misc=ALL-UNNAMED} (or {@code =org.lwjgl} when the module path is used).</li>
     * <li><em>legacy</em> - A backend implementation based on {@code sun.misc.Unsafe}. This is the default backend on JDK 8-24 and on JDK 25+ if
     * {@code jdk.internal.misc} is not exported. On JDK 25+ the JVM must be launched with {@code --add-modules jdk.unsupported}.</li>
     * <li><em>ffm</em> - A backend implementation based on {@code java.lang.foreign} that does not use {@code Unsafe}. May be used on JDK 25+ when no other
     * backend is available. Performance with this backend may be negatively impacted.</li>
     * <li><em>&lt;classpath&gt;</em> - A class that implements the {@link MemoryBackend MemoryBackend} interface. It will be instantiated using
     * reflection.</li>
     * </ul>
     *
     * <p>When set programmatically, it can also be a {@code MemoryBackend} instance.</p>
     *
     * <p style="font-family: monospace">
     * Property: <b>org.lwjgl.system.memoryBackend</b><br>
     * &nbsp; &nbsp; Type: String or a {@code MemoryBackend} instance<br>
     * &nbsp; &nbsp;Usage: Static</p>
     */
    public static final Configuration<Object> MEMORY_BACKEND = new Configuration<>("org.lwjgl.system.memoryBackend", StateInit.STRING);

    /**
     * Sets the allocator used for the {@link MemoryUtil} explicit memory management API
     * ({@link MemoryUtil#memAlloc memAlloc}/{@link MemoryUtil#memFree memFree}/etc).
     *
     * <p>Supported values:</p>
     * <ul>
     * <li><em>jemalloc</em> - The allocator provided by the jemalloc library.</li>
     * <li><em>mimalloc</em> - The allocator provided by the mimalloc library.</li>
     * <li><em>rpmalloc</em> - The allocator provided by the rpmalloc library.</li>
     * <li><em>system</em> - The default system memory allocator</li>
     * <li><em>&lt;classpath&gt;</em> - A class that implements the {@link MemoryAllocator MemoryAllocator} interface. It will be instantiated using reflection.</li>
     * </ul>
     *
     * <p>When set programmatically, it can also be a {@link MemoryAllocator MemoryAllocator} instance.</p>
     *
     * <p style="font-family: monospace">
     * Property: <b>org.lwjgl.system.allocator</b><br>
     * &nbsp; &nbsp; Type: String or a {@link MemoryAllocator} instance<br>
     * &nbsp; &nbsp;Usage: Static</p>
     */
    public static final Configuration<Object> MEMORY_ALLOCATOR = new Configuration<>("org.lwjgl.system.allocator", StateInit.STRING);

    /**
     * Sets the stack size, in kilobytes, that will be used in the default {@link MemoryStack} constructor.
     *
     * <p>This value is also used for the LWJGL-managed, thread-local, {@link MemoryStack} instances. If this option is not set, it defaults to 64.</p>
     *
     * <p style="font-family: monospace">
     * Property: <b>org.lwjgl.system.stackSize</b>
     * <br>&nbsp; &nbsp;Usage: Static</p>
     */
    public static final Configuration<Integer> STACK_SIZE = new Configuration<>("org.lwjgl.system.stackSize", StateInit.INT);

    /**
     * Sets the size of arrays cached in thread-local storage to minimize allocations while decoding text.
     *
     * <p>The memory cost for the cache is up to two arrays per thread that does text decoding. When the text length is up to this value, a cached array will
     * be used. When the text length is longer than this value, a new array buffer will be allocated.</p>
     *
     * <p>If this option is not set, it defaults to 8192. Setting the value to 0 will disable the array cache.</p>
     *
     * <p style="font-family: monospace">
     * Property: <b>org.lwjgl.system.arrayTLCSize</b>
     * <br>&nbsp; &nbsp;Usage: Static</p>
     */
    public static final Configuration<Integer> ARRAY_TLC_SIZE = new Configuration<>("org.lwjgl.system.arrayTLCSize", StateInit.INT);

    /**
     * Overrides the number of functions in the {@code JNINativeInterface_} struct.
     *
     * <p>This is only necessary when LWJGL runs on a JVM with a newer, unsupported JNI version, that has introduced new JNI functions. The function count
     * must be accurate in order to use the OpenGL, OpenGL ES, or OpenAL bindings.</p>
     *
     * <p>The currently known values are:</p>
     * <ul>
     *     <li>229 for Java 8</li>
     *     <li>230 for Java 9 to Java 18</li>
     *     <li>231 for Java 19 to Java 20</li>
     *     <li>232 for Java 21 to Java 23</li>
     *     <li>233 for Java 24 or higher</li>
     * </ul>
     *
     * <p style="font-family: monospace">
     * Property: <b>org.lwjgl.system.JNINativeInterfaceSize</b>
     * <br>&nbsp; &nbsp;Usage: Static</p>
     */
    public static final Configuration<Integer> JNI_NATIVE_INTERFACE_FUNCTION_COUNT = new Configuration<>("org.lwjgl.system.JNINativeInterfaceSize", StateInit.INT);

    /**
     * Set to true to disable LWJGL's basic checks.
     *
     * <p>These are trivial checks that LWJGL performs to avoid JVM crashes, very useful during development. Their performance impact is usually minimal, but
     * they may be disabled for release builds.</p>
     *
     * <p style="font-family: monospace">
     * Property: <b>org.lwjgl.util.NoChecks</b>
     * <br>&nbsp; &nbsp;Usage: Static</p>
     */
    public static final Configuration<Boolean> DISABLE_CHECKS = new Configuration<>("org.lwjgl.util.NoChecks", StateInit.BOOLEAN);

    /**
     * Set to true to disable LWJGL's function lookup checks.
     *
     * <p>These checks ensure that required functions are not missing from dynamically loaded shared libraries. This setting is useful when a trusted
     * incompatible library must be loaded.</p>
     *
     * <p style="font-family: monospace">
     * Property: <b>org.lwjgl.util.NoFunctionChecks</b>
     * <br>&nbsp; &nbsp;Usage: Dynamic</p>
     */
    public static final Configuration<Boolean> DISABLE_FUNCTION_CHECKS = new Configuration<>("org.lwjgl.util.NoFunctionChecks", StateInit.BOOLEAN);

    /**
     * Set to true to disable LWJGL's shared library hash checks.
     *
     * <p>LWJGL compares the shared library hash stored in the classpath, with the hash of the actual library loaded at runtime. These checks print a simple
     * warning when there's a hash mismatch, to help diagnose installation/classpath issues. It is not a security feature.</p>
     *
     * <p>If this option is not set, it defaults to the value of {@link #DISABLE_CHECKS}.</p>
     *
     * <p style="font-family: monospace">
     * Property: <b>org.lwjgl.util.NoLibraryChecks</b>
     * <br>&nbsp; &nbsp;Usage: Dynamic</p>
     */
    public static final Configuration<Boolean> DISABLE_HASH_CHECKS = new Configuration<>("org.lwjgl.util.NoHashChecks", StateInit.BOOLEAN);

    /**
     * Set to true to enable LWJGL's debug mode.
     *
     * <p>Information messages will be printed to the {@link APIUtil#DEBUG_STREAM} and extra runtime checks will be performed (some potentially expensive,
     * performance-wise).</p>
     *
     * <p style="font-family: monospace">
     * Property: <b>org.lwjgl.util.Debug</b>
     * <br>&nbsp; &nbsp;Usage: Static</p>
     */
    public static final Configuration<Boolean> DEBUG = new Configuration<>("org.lwjgl.util.Debug", StateInit.BOOLEAN);

    /**
     * When enabled, {@code SharedLibraryLoader} exceptions will be printed to the {@link #DEBUG_STREAM}.
     *
     * <p>This option requires {@link #DEBUG} to be enabled.</p>
     *
     * <p style="font-family: monospace">
     * Property: <b>org.lwjgl.util.DebugLoader</b>
     * <br>&nbsp; &nbsp;Usage: Static</p>
     */
    public static final Configuration<Boolean> DEBUG_LOADER = new Configuration<>("org.lwjgl.util.DebugLoader", StateInit.BOOLEAN);

    /**
     * When enabled, enables debug output in the bindings generator.
     *
     * <p>Output will be printed to the {@link #DEBUG_STREAM}. This option requires {@link #DEBUG} to be enabled.</p>
     *
     * <p style="font-family: monospace">
     * Property: <b>org.lwjgl.util.DebugGenerator</b>
     * <br> &nbsp; &nbsp;Usage: Dynamic</p>
     */
    public static final Configuration<Boolean> DEBUG_GENERATOR = new Configuration<>("org.lwjgl.util.DebugGenerator", StateInit.BOOLEAN);

    /**
     * Can be set to override the default {@link APIUtil#DEBUG_STREAM}.
     *
     * <p>It must be the name of a class that implements the {@link Supplier Supplier&lt;PrintStream&gt;} interface. The class will be instantiated using
     * reflection and the result of {@link Supplier#get get} will become the {@code #DEBUG_STREAM} used by LWJGL.</p>
     *
     * <p>When set programmatically, it can also be a {@link PrintStream} instance.</p>
     *
     * <p style="font-family: monospace">
     * Property: <b>org.lwjgl.util.DebugStream</b>
     * <br>&nbsp; &nbsp; Type: String or a {@link PrintStream} instance
     * <br>&nbsp; &nbsp;Usage: Static</p>
     */
    public static final Configuration<Object> DEBUG_STREAM = new Configuration<>("org.lwjgl.util.DebugStream", StateInit.STRING);

    /**
     * Set to true to enable LWJGL's debug mode for the {@link MemoryUtil} explicit memory management API
     * ({@link MemoryUtil#memAlloc memAlloc}/{@link MemoryUtil#memFree memFree}/etc).
     *
     * <p>All memory allocations through that API will be tracked and leaks will be reported on JVM exit. The {@code memReport} methods can also be used.</p>
     *
     * <p>When this option is enabled, a stacktrace is generated on every allocation, which may negatively impact performance. If this becomes a serious issue,
     * the JVM option {@code -XX:MaxJavaStackTraceDepth=d} (where {@code d >= 6}) can be used to reduce the overhead.</p>
     *
     * <p style="font-family: monospace">
     * Property: <b>org.lwjgl.util.DebugAllocator</b>
     * <br>&nbsp; &nbsp;Usage: Static</p>
     */
    public static final Configuration<Boolean> DEBUG_MEMORY_ALLOCATOR = new Configuration<>("org.lwjgl.util.DebugAllocator", StateInit.BOOLEAN);

    /**
     * Set to false to disable tracking of internal memory allocations, in native shared libraries that have been set up to use the LWJGL memory allocator.
     *
     * <p>If this option is not set, it defaults to true.</p>
     *
     * <p style="font-family: monospace">
     * Property: <b>org.lwjgl.util.DebugAllocator.internal</b>
     * <br>&nbsp; &nbsp;Usage: Static</p>
     */
    public static final Configuration<Boolean> DEBUG_MEMORY_ALLOCATOR_INTERNAL = new Configuration<>("org.lwjgl.util.DebugAllocator.internal", StateInit.BOOLEAN);

    /**
     * Set to true to skip stacktrace generation on each tracked allocation.
     *
     * <p>When enabled, this option dramatically reduces the performance overhead of memory leak detection. After a leak is detected, disable this option and
     * rerun the application to get the offending allocation's stacktrace.</p>
     *
     * <p>This option can also be dynamically toggled on and off, to limit the performance impact in specific portions of the application that are prime
     * suspects for memory leaks.</p>
     *
     * <p>When reporting memory allocation aggregates, with
     * {@link MemoryUtil#memReport(MemoryAllocationReport, MemoryAllocationReport.Aggregate, boolean) memReport} and the options
     * {@link MemoryAllocationReport.Aggregate#GROUP_BY_METHOD GROUP_BY_METHOD} or
     * {@link MemoryAllocationReport.Aggregate#GROUP_BY_STACKTRACE GROUP_BY_STACKTRACE}, memory allocations without an associated stacktrace will not be
     * included.</p>
     *
     * <p style="font-family: monospace">
     * Property: <b>org.lwjgl.util.DebugAllocator.fast</b>
     * <br>&nbsp; &nbsp;Usage: Dynamic</p>
     */
    public static final Configuration<Boolean> DEBUG_MEMORY_ALLOCATOR_FAST = new Configuration<>("org.lwjgl.util.DebugAllocator.fast", StateInit.BOOLEAN);

    /**
     * Set to true to enable LWJGL's debug mode for the {@link MemoryStack}.
     *
     * <p>When using the stack, each frame should be popped in the same method that pushed it. If this symmetry is broken, this mode will report it
     * immediately.</p>
     *
     * <p>When this option is enabled, a stacktrace is generated on every push or pop to the stack, which may negatively impact performance. If this becomes a
     * serious issue, the JVM option {@code -XX:MaxJavaStackTraceDepth=d} (where {@code d >= 5}) can be used to reduce the overhead.</p>
     *
     * <p style="font-family: monospace">
     * Property: <b>org.lwjgl.util.DebugStack</b>
     * <br>&nbsp; &nbsp;Usage: Static</p>
     */
    public static final Configuration<Boolean> DEBUG_STACK = new Configuration<>("org.lwjgl.util.DebugStack", StateInit.BOOLEAN);

    /**
     * When enabled, a warning message will be output to {@link #DEBUG_STREAM} when LWJGL fails to retrieve a function pointer.
     *
     * <p>This option may generate a lot of output and false negatives for functions in unused classes.</p>
     *
     * <p>This option requires {@link #DEBUG} to be enabled.</p>
     *
     * <p style="font-family: monospace">
     * Property: <b>org.lwjgl.util.DebugFunctions</b>
     * <br>&nbsp; &nbsp;Usage: Static</p>
     */
    public static final Configuration<Boolean> DEBUG_FUNCTIONS = new Configuration<>("org.lwjgl.util.DebugFunctions", StateInit.BOOLEAN);

    // -- FFM INTEROP OPTIONS

    /**
     * Can be set to override the default nullable annotation used by the bindings generator.
     *
     * <p>Supported values:</p>
     * <ul>
     * <li><em>auto</em> - LWJGL will try calling {@link Class#forName(String) Class.forName} with a list of popular nullable annotation classes. The first one
     * available will become the default nullable annotation.</li>
     * <li><em>none</em> - No nullable annotation will be set by default. If necessary, the {@code FFMConfig} builder can be used to configure a nullable
     * annotation per binding.</li>
     * <li><em>&lt;classpath&gt;</em> - An annotation class.</li>
     * </ul>
     *
     * <p>If this option is not set, it defaults to {@code auto}. When set programmatically, it can also be an
     * {@link java.lang.annotation.Annotation Annotation} {@code class}.</p>
     *
     * <p>The configured nullable annotation must also satisfy the following requirements:</p>
     * <ul>
     *     <li>It must have a {@link java.lang.annotation.RetentionPolicy#RUNTIME RUNTIME} {@link java.lang.annotation.Retention Retention} policy.</li>
     *     <li>It must {@link java.lang.annotation.Target Target} either {@link java.lang.annotation.ElementType#TYPE_USE TYPE_USE} or both
     *     {@link java.lang.annotation.ElementType#METHOD METHOD} and {@link java.lang.annotation.ElementType#PARAMETER PARAMETER}.</li>
     * </ul>
     *
     * <p style="font-family: monospace">
     * Property: <b>org.lwjgl.system.ffm.nullable</b><br>
     * &nbsp; &nbsp; Type: String<br>
     * &nbsp; &nbsp;Usage: Static</p>
     */
    public static final Configuration<Object> FFM_DEFAULT_NULLABLE_ANNOTATION = new Configuration<>("org.lwjgl.system.ffm.nullable", StateInit.STRING);

    /**
     * Enables compatibility with Clang's small integer calling convention before version 24. Defaults to {@code false} on Linux x64 (GCC)
     * and {@code true} on FreeBSD x64. Other platforms ignore this option.
     *
     * <p>This option applies on all supported JDKs. When enabled, LWJGL uses canonical unsigned layouts when available and promotes the
     * arguments otherwise. When disabled, LWJGL uses signed byte and short layouts to avoid redundant caller-side zero-extension.</p>
     *
     * <p>Set this to {@code true} before using LWJGL if any native library expects the caller to zero-extend unsigned 8-bit and 16-bit arguments.
     * This includes libraries built with {@code -msmall-int-abi-compat=clang-23}. The setting applies to all LWJGL FFM downcalls.
     * GCC and Clang 24 or later in their default modes accept either setting.</p>
     *
     * <p style="font-family: monospace">
     * Property: <b>org.lwjgl.system.ffm.clangSmallIntABICompat</b>
     * <br>&nbsp; &nbsp;Usage: Static</p>
     *
     * @see org.lwjgl.system.ffm.FFMUnsigned
     */
    public static final Configuration<Boolean> FFM_CLANG_SMALLINT_ABI_COMPAT = new Configuration<>("org.lwjgl.system.ffm.clangSmallIntABICompat", StateInit.BOOLEAN);

    /**
     * Enables compatibility with MSVC's calling convention for homogeneous floating-point aggregates (HFAs) on Windows ARM64.
     * Defaults to {@code true}. Other platforms ignore this option.
     *
     * <p>MSVC passes and returns aggregates containing anonymous struct or union members as ordinary aggregates, even when they otherwise
     * qualify as HFAs. Set this to {@code false} before using LWJGL for libraries that follow the AAPCS64 HFA rules, such as those built
     * with Clang. The setting applies to all LWJGL FFM downcalls and upcalls.</p>
     *
     * <p style="font-family: monospace">
     * Property: <b>org.lwjgl.system.ffm.msvcHFAABICompat</b>
     * <br>&nbsp; &nbsp;Usage: Static</p>
     *
     * @see org.lwjgl.system.ffm.FFMByValue
     */
    public static final Configuration<Boolean> FFM_MSVC_HFA_ABI_COMPAT = new Configuration<>("org.lwjgl.system.ffm.msvcHFAABICompat", StateInit.BOOLEAN);

    /**
     * Can be set to override the default {@code Arena} type used to allocate upcalls.
     *
     * <p>Supported values:</p>
     * <ul>
     * <li><em>auto</em> - Creates a GC managed arena for each upcall. Upcalls can be used and freed from any thread, but resource release timing depends on
     * overall GC activity, like managed NIO buffers.</li>
     * <li><em>confined</em> - Creates a thread-confined arena for each upcall. Upcalls can be used and freed only from the thread that created them, but
     * resource release happens immediately when the upcall is freed.</li>
     * <li><em>shared</em> - Creates a thread-shared arena for each upcall. Upcalls can be used and freed from any thread, resource release happens immediately
     * when the upcall is freed, but the upcall allocation and release process is very expensive.</li>
     * </ul>
     *
     * <p>If this option is not set, it defaults to {@code auto}, which should be acceptable for most existing LWJGL applications that do not instantiate
     * upcalls in excessive numbers.</p>
     *
     * <p>For new applications, it is recommended to use the {@code ffmScoped*} methods when creating upcalls. Within the scope of such a call, LWJGL will use
     * the specified arena to allocate upcalls and this option becomes irrelevant.</p>
     *
     * <p>All arena types require explicit callback cleanup, including {@code auto}. When supplying an arena, free each callback before closing the arena.
     * Closing the arena releases the native stubs but leaves the callbacks registered with LWJGL.</p>
     *
     * <p style="font-family: monospace">
     * Property: <b>org.lwjgl.system.ffm.upcall.arena</b><br>
     * &nbsp; &nbsp; Type: String<br>
     * &nbsp; &nbsp;Usage: Static</p>
     */
    public static final Configuration<String> FFM_UPCALL_ARENA = new Configuration<>("org.lwjgl.system.ffm.upcall.arena", StateInit.STRING);

    /**
     * When set to true, uncaught exceptions from upcalls will be caught and passed to {@link #FFM_UPCALL_EXCEPTION_HANDLER}.
     *
     * <p>If this option is not set, it defaults to true.</p>
     *
     * <p>Uncaught exceptions in FFM upcalls will terminate the JVM, but this option may be disabled when creating upcalls that handle exceptions
     * internally.</p>
     *
     * <p style="font-family: monospace">
     * Property: <b>org.lwjgl.system.fmm.upcall.exception.catch</b>
     * <br>&nbsp; &nbsp;Usage: Dynamic</p>
     */
    public static final Configuration<Boolean> FFM_UPCALL_EXCEPTION_CATCH = new Configuration<>("org.lwjgl.system.ffm.upcall.exception.catch", StateInit.BOOLEAN);

    /**
     * Can be set to override the exception handler used for uncaught exceptions from upcalls.
     *
     * <p>Supported values:</p>
     * <ul>
     * <li><em>default</em> - Prints a warning message and the exception stacktrace to {@link APIUtil#DEBUG_STREAM}.</li>
     * <li><em>&lt;classpath&gt;</em> - A class that implements the {@link Consumer Consumer&lt;Throwable&gt;} interface. It will be instantiated using reflection.</li>
     * </ul>
     *
     * <p>When set programmatically, it can also be a {@link Consumer Consumer&lt;Throwable&gt;} instance.</p>
     *
     * <p style="font-family: monospace">
     * Property: <b>org.lwjgl.system.ffm.upcall.exception.handler</b><br>
     * &nbsp; &nbsp; Type: String or a {@link Consumer Consumer&lt;Throwable&gt;} instance<br>
     * &nbsp; &nbsp;Usage: Dynamic</p>
     */
    public static final Configuration<Object> FFM_UPCALL_EXCEPTION_HANDLER = new Configuration<>("org.lwjgl.system.ffm.upcall.exception.handler", StateInit.STRING);

    // -- Library name overrides

    /** Similar to {@link #LIBRARY_NAME} for the AssImp library (<b>org.lwjgl.assimp.libname</b>). */
    public static final Configuration<String> ASSIMP_LIBRARY_NAME                = new Configuration<>("org.lwjgl.assimp.libname", StateInit.STRING);
    /** Similar to {@link #LIBRARY_NAME} for the Draco library (<b>org.lwjgl.assimp.draco.libname</b>). */
    public static final Configuration<String> ASSIMP_DRACO_LIBRARY_NAME          = new Configuration<>("org.lwjgl.assimp.draco.libname", StateInit.STRING);
    /** Similar to {@link #LIBRARY_NAME} for the BGFX library (<b>org.lwjgl.bgfx.libname</b>). */
    public static final Configuration<String> BGFX_LIBRARY_NAME                  = new Configuration<>("org.lwjgl.bgfx.libname", StateInit.STRING);
    /** Similar to {@link #LIBRARY_NAME} for the EGL library (<b>org.lwjgl.egl.libname</b>). */
    public static final Configuration<String> EGL_LIBRARY_NAME                   = new Configuration<>("org.lwjgl.egl.libname", StateInit.STRING);
    /** Similar to {@link #LIBRARY_NAME} for the FMOD Core library (<b>org.lwjgl.fmod.libname</b>). */
    public static final Configuration<String> FMOD_LIBRARY_NAME                  = new Configuration<>("org.lwjgl.fmod.libname", StateInit.STRING);
    /** Similar to {@link #LIBRARY_NAME} for the FMOD Studio library (<b>org.lwjgl.fmod.studio.libname</b>). */
    public static final Configuration<String> FMOD_STUDIO_LIBRARY_NAME           = new Configuration<>("org.lwjgl.fmod.studio.libname", StateInit.STRING);
    /** Similar to {@link #LIBRARY_NAME} for the FMOD FSBank library (<b>org.lwjgl.fmod.fsbank.libname</b>). */
    public static final Configuration<String> FMOD_FSBANK_LIBRARY_NAME           = new Configuration<>("org.lwjgl.fmod.fsbank.libname", StateInit.STRING);
    /** Similar to {@link #LIBRARY_NAME} for the FreeType library (<b>org.lwjgl.freetype.libname</b>). */
    public static final Configuration<String> FREETYPE_LIBRARY_NAME              = new Configuration<>("org.lwjgl.freetype.libname", StateInit.STRING);
    /** Similar to {@link #LIBRARY_NAME} for the GLFW library (<b>org.lwjgl.glfw.libname</b>). */
    public static final Configuration<String> GLFW_LIBRARY_NAME                  = new Configuration<>("org.lwjgl.glfw.libname", StateInit.STRING);
    /**
     * Similar to {@link #LIBRARY_NAME} for the HarfBuzz library (<b>org.lwjgl.harfbuzz.libname</b>).
     *
     * <p>The default LWJGL HarfBuzz build does not include FreeType support and the {@code hb_ft_*} functions will not be available. However, LWJGL's FreeType
     * build includes HarfBuzz and exports its full API. When working with both HarfBuzz and FreeType, the HarfBuzz bindings can be made to use FreeType's
     * shared library, with one of the following ways:</p>
     *
     *  <ul>
     *  <li>launch the JVM with {@code -Dorg.lwjgl.harfbuzz.libname=freetype}</li>
     *  <li>run {@code Configuration.HARFBUZZ_LIBRARY_NAME.set("freetype")}</li>
     *  <li>run {@code Configuration.HARFBUZZ_LIBRARY_NAME.set(FreeType.getLibrary())} - recommended</li>
     *  </ul>
     *
     * <p>The {@code org.lwjgl.harfbuzz.natives} module is not necessary when enabling the above.</p>
     *
     * <p style="font-family: monospace">
     * Property: <b>org.lwjgl.harfbuzz.libname</b><br>
     * &nbsp; &nbsp; Type: String or a {@link SharedLibrary} instance<br>
     * &nbsp; &nbsp;Usage: Dynamic</p>
     */
    public static final Configuration<Object> HARFBUZZ_LIBRARY_NAME              = new Configuration<>("org.lwjgl.harfbuzz.libname", StateInit.STRING);
    /** Similar to {@link #LIBRARY_NAME} for the HarfBuzz gpu library (<b>org.lwjgl.harfbuzz.gpu.libname</b>). */
    public static final Configuration<String> HARFBUZZ_GPU_LIBRARY_NAME          = new Configuration<>("org.lwjgl.harfbuzz.gpu.libname", StateInit.STRING);
    /** Similar to {@link #LIBRARY_NAME} for the HarfBuzz raster library (<b>org.lwjgl.harfbuzz.raster.libname</b>). */
    public static final Configuration<String> HARFBUZZ_RASTER_LIBRARY_NAME       = new Configuration<>("org.lwjgl.harfbuzz.raster.libname", StateInit.STRING);
    /** Similar to {@link #LIBRARY_NAME} for the HarfBuzz vector library (<b>org.lwjgl.harfbuzz.vector.libname</b>). */
    public static final Configuration<String> HARFBUZZ_VECTOR_LIBRARY_NAME       = new Configuration<>("org.lwjgl.harfbuzz.vector.libname", StateInit.STRING);
    /** Similar to {@link #LIBRARY_NAME} for the hwloc library (<b>org.lwjgl.hwloc.libname</b>). */
    public static final Configuration<String> HWLOC_LIBRARY_NAME                 = new Configuration<>("org.lwjgl.hwloc.libname", StateInit.STRING);
    /** Similar to {@link #LIBRARY_NAME} for the jawt library (<b>org.lwjgl.system.jawt.libname</b>). */
    public static final Configuration<String> JAWT_LIBRARY_NAME                  = new Configuration<>("org.lwjgl.system.jawt.libname", StateInit.STRING);
    /** Similar to {@link #LIBRARY_NAME} for the jemalloc library (<b>org.lwjgl.system.jemalloc.libname</b>). */
    public static final Configuration<String> JEMALLOC_LIBRARY_NAME              = new Configuration<>("org.lwjgl.system.jemalloc.libname", StateInit.STRING);
    /** Similar to {@link #LIBRARY_NAME} for the KTX library (<b>org.lwjgl.ktx.libname</b>). */
    public static final Configuration<String> KTX_LIBRARY_NAME                   = new Configuration<>("org.lwjgl.ktx.libname", StateInit.STRING);
    /** Similar to {@link #LIBRARY_NAME} for the LLVM library (<b>org.lwjgl.llvm.libname</b>). */
    public static final Configuration<String> LLVM_LIBRARY_NAME                  = new Configuration<>("org.lwjgl.llvm.libname", StateInit.STRING);
    /** Similar to {@link #LIBRARY_NAME} for the LLVM/Clang Library (<b>org.lwjgl.llvm.clang.libname</b>). */
    public static final Configuration<String> LLVM_CLANG_LIBRARY_NAME            = new Configuration<>("org.lwjgl.llvm.clang.libname", StateInit.STRING);
    /** Similar to {@link #LIBRARY_NAME} for the LLVM/LTO library (<b>org.lwjgl.llvm.clang.libname</b>). */
    public static final Configuration<String> LLVM_LTO_LIBRARY_NAME              = new Configuration<>("org.lwjgl.llvm.lto.libname", StateInit.STRING);
    /** Similar to {@link #LIBRARY_NAME} for the LMDB library (<b>org.lwjgl.lmdb.libname</b>). */
    public static final Configuration<String> LMDB_LIBRARY_NAME                  = new Configuration<>("org.lwjgl.lmdb.libname", StateInit.STRING);
    /** Similar to {@link #LIBRARY_NAME} for the LZ4 library (<b>org.lwjgl.lz4.libname</b>). */
    public static final Configuration<String> LZ4_LIBRARY_NAME                   = new Configuration<>("org.lwjgl.lz4.libname", StateInit.STRING);
    /** Similar to {@link #LIBRARY_NAME} for the meshoptimizer library (<b>org.lwjgl.meshoptimizer.libname</b>). */
    public static final Configuration<String> MESHOPTIMIZER_LIBRARY_NAME         = new Configuration<>("org.lwjgl.meshoptimizer.libname", StateInit.STRING);
    /** Similar to {@link #LIBRARY_NAME} for the mimalloc library (<b>org.lwjgl.system.mimalloc.libname</b>). */
    public static final Configuration<String> MIMALLOC_LIBRARY_NAME              = new Configuration<>("org.lwjgl.system.mimalloc.libname", StateInit.STRING);
    /** Similar to {@link #LIBRARY_NAME} for the msdfgen library (<b>org.lwjgl.msdfgen.libname</b>). */
    public static final Configuration<String> MSDFGEN_LIBRARY_NAME               = new Configuration<>("org.lwjgl.msdfgen.libname", StateInit.STRING);
    /** Similar to {@link #LIBRARY_NAME} for the nanovg library (<b>org.lwjgl.nanovg.libname</b>). */
    public static final Configuration<String> NANOVG_LIBRARY_NAME                = new Configuration<>("org.lwjgl.nanovg.libname", StateInit.STRING);
    /** Similar to {@link #LIBRARY_NAME} for the nfd library (<b>org.lwjgl.nfd.libname</b>). */
    public static final Configuration<String> NFD_LIBRARY_NAME                   = new Configuration<>("org.lwjgl.nfd.libname", StateInit.STRING);
    /** Similar to {@link #LIBRARY_NAME} for the nuklear library (<b>org.lwjgl.nuklear.libname</b>). */
    public static final Configuration<String> NUKLEAR_LIBRARY_NAME               = new Configuration<>("org.lwjgl.nuklear.libname", StateInit.STRING);
    /** Similar to {@link #LIBRARY_NAME} for the ODBC library (<b>org.lwjgl.odbc.libname</b>). */
    public static final Configuration<String> ODBC_LIBRARY_NAME                  = new Configuration<>("org.lwjgl.odbc.libname", StateInit.STRING);
    /** Similar to {@link #LIBRARY_NAME} for the OpenAL library (<b>org.lwjgl.openal.libname</b>). */
    public static final Configuration<String> OPENAL_LIBRARY_NAME                = new Configuration<>("org.lwjgl.openal.libname", StateInit.STRING);
    /** Similar to {@link #LIBRARY_NAME} for the OpenCL library (<b>org.lwjgl.opencl.libname</b>). */
    public static final Configuration<String> OPENCL_LIBRARY_NAME                = new Configuration<>("org.lwjgl.opencl.libname", StateInit.STRING);
    /** Similar to {@link #LIBRARY_NAME} for the OpenGL library (<b>org.lwjgl.opengl.libname</b>). */
    public static final Configuration<String> OPENGL_LIBRARY_NAME                = new Configuration<>("org.lwjgl.opengl.libname", StateInit.STRING);
    /** Similar to {@link #LIBRARY_NAME} for the OpenGL ES library (<b>org.lwjgl.opengles.libname</b>). */
    public static final Configuration<String> OPENGLES_LIBRARY_NAME              = new Configuration<>("org.lwjgl.opengles.libname", StateInit.STRING);
    /** Similar to {@link #LIBRARY_NAME} for the OSMesa library (<b>org.lwjgl.opengl.osmesa.libname</b>). */
    public static final Configuration<String> OPENGL_OSMESA_LIBRARY_NAME         = new Configuration<>("org.lwjgl.opengl.osmesa.libname", StateInit.STRING);
    /** Similar to {@link #LIBRARY_NAME} for the OpenXR library (<b>org.lwjgl.openxr.libname</b>). */
    public static final Configuration<String> OPENXR_LIBRARY_NAME                = new Configuration<>("org.lwjgl.openxr.libname", StateInit.STRING);
    /** Similar to {@link #LIBRARY_NAME} for the Opus library (<b>org.lwjgl.opus.libname</b>). */
    public static final Configuration<String> OPUS_LIBRARY_NAME                  = new Configuration<>("org.lwjgl.opus.libname", StateInit.STRING);
    /** Similar to {@link #LIBRARY_NAME} for the par library (<b>org.lwjgl.par.libname</b>). */
    public static final Configuration<String> PAR_LIBRARY_NAME                   = new Configuration<>("org.lwjgl.par.libname", StateInit.STRING);
    /** Similar to {@link #LIBRARY_NAME} for the remotery library (<b>org.lwjgl.remotery.libname</b>). */
    public static final Configuration<String> REMOTERY_LIBRARY_NAME              = new Configuration<>("org.lwjgl.remotery.libname", StateInit.STRING);
    /** Similar to {@link #LIBRARY_NAME} for the RenderDoc library (<b>org.lwjgl.renderdoc.libname</b>). */
    public static final Configuration<String> RENDERDOC_LIBRARY_NAME             = new Configuration<>("org.lwjgl.renderdoc.libname", StateInit.STRING);
    /** Similar to {@link #LIBRARY_NAME} for the rpmalloc library (<b>org.lwjgl.rpmalloc.libname</b>). */
    public static final Configuration<String> RPMALLOC_LIBRARY_NAME              = new Configuration<>("org.lwjgl.rpmalloc.libname", StateInit.STRING);
    /** Similar to {@link #LIBRARY_NAME} for the SDL library (<b>org.lwjgl.sdl.libname</b>). */
    public static final Configuration<String> SDL_LIBRARY_NAME                   = new Configuration<>("org.lwjgl.sdl.libname", StateInit.STRING);
    /** Similar to {@link #LIBRARY_NAME} for the Shaderc libshaderc library (<b>org.lwjgl.shaderc.libname</b>). */
    public static final Configuration<String> SHADERC_LIBRARY_NAME               = new Configuration<>("org.lwjgl.shaderc.libname", StateInit.STRING);
    /**
     * Similar to {@link #LIBRARY_NAME} for the glslang library (<b>org.lwjgl.shaderc.glslang.libname</b>).
     *
     * <p>The Shaderc shared library provided by LWJGL is built with the glslang API exposed. This option can be set to use the glslang bindings with a
     * third-party shared library.</p>
     */
    public static final Configuration<String> GLSLANG_LIBRARY_NAME               = new Configuration<>("org.lwjgl.shaderc.glslang.libname", StateInit.STRING);
    /**
     * Similar to {@link #LIBRARY_NAME} for the glslang default resource limits library (<b>org.lwjgl.shaderc.glslang_resource.libname</b>).
     *
     * <p>The Shaderc shared library provided by LWJGL is built with the glslang API exposed. This option can be set to use the glslang bindings with a
     * third-party shared library.</p>
     */
    public static final Configuration<String> GLSLANG_RESOURCE_LIBRARY_NAME      = new Configuration<>("org.lwjgl.shaderc.glslang_resource.libname", StateInit.STRING);
    /**
     * Similar to {@link #LIBRARY_NAME} for the SPIRV Tools library (<b>org.lwjgl.shaderc.spirv_tools.libname</b>).
     *
     * <p>The Shaderc shared library provided by LWJGL is built with the SPIRV Tools API exposed. This option can be set to use the SPIRV Tools bindings with a
     * third-party shared library.</p>
     */
    public static final Configuration<String> SPIRV_TOOLS_LIBRARY_NAME           = new Configuration<>("org.lwjgl.shaderc.spirv_tools.libname", StateInit.STRING);
    /**
     * Similar to {@link #LIBRARY_NAME} for the SPIRV Tools Optimizer library (<b>org.lwjgl.shaderc.spirv_tools_optimizer.libname</b>).
     *
     * <p>The Shaderc shared library provided by LWJGL is built with the SPIRV Tools API exposed. This option can be set to use the SPIRV Tools bindings with a
     * third-party shared library.</p>
     */
    public static final Configuration<String> SPIRV_TOOLS_OPTIMIZER_LIBRARY_NAME = new Configuration<>("org.lwjgl.shaderc.spirv_tools_optimizer.libname", StateInit.STRING);
    /** Similar to {@link #LIBRARY_NAME} for the spng library (<b>org.lwjgl.spng.libname</b>). */
    public static final Configuration<String> SPNG_LIBRARY_NAME                  = new Configuration<>("org.lwjgl.spng.libname", StateInit.STRING);
    /** Similar to {@link #LIBRARY_NAME} for the SPIRV-Cross library (<b>org.lwjgl.spvc.libname</b>). */
    public static final Configuration<String> SPVC_LIBRARY_NAME                  = new Configuration<>("org.lwjgl.spvc.libname", StateInit.STRING);
    /** Similar to {@link #LIBRARY_NAME} for the stb library (<b>org.lwjgl.stb.libname</b>). */
    public static final Configuration<String> STB_LIBRARY_NAME                   = new Configuration<>("org.lwjgl.stb.libname", StateInit.STRING);
    /** Similar to {@link #LIBRARY_NAME} for the tinyexr library (<b>org.lwjgl.tinyexr.libname</b>). */
    public static final Configuration<String> TINYEXR_LIBRARY_NAME               = new Configuration<>("org.lwjgl.tinyexr.libname", StateInit.STRING);
    /** Similar to {@link #LIBRARY_NAME} for the tinyfd library (<b>org.lwjgl.tinyfd.libname</b>). */
    public static final Configuration<String> TINYFD_LIBRARY_NAME                = new Configuration<>("org.lwjgl.tinyfd.libname", StateInit.STRING);
    /** Similar to {@link #LIBRARY_NAME} for the vma library (<b>org.lwjgl.vma.libname</b>). */
    public static final Configuration<String> VMA_LIBRARY_NAME                   = new Configuration<>("org.lwjgl.vma.libname", StateInit.STRING);
    /** Similar to {@link #LIBRARY_NAME} for the Vulkan library (<b>org.lwjgl.vulkan.libname</b>). */
    public static final Configuration<String> VULKAN_LIBRARY_NAME                = new Configuration<>("org.lwjgl.vulkan.libname", StateInit.STRING);
    /** Similar to {@link #LIBRARY_NAME} for the xxhash library (<b>org.lwjgl.xxhash.libname</b>). */
    public static final Configuration<String> XXHASH_LIBRARY_NAME                = new Configuration<>("org.lwjgl.xxhash.libname", StateInit.STRING);
    /** Similar to {@link #LIBRARY_NAME} for the yoga library (<b>org.lwjgl.yoga.libname</b>). */
    public static final Configuration<String> YOGA_LIBRARY_NAME                  = new Configuration<>("org.lwjgl.yoga.libname", StateInit.STRING);
    /** Similar to {@link #LIBRARY_NAME} for the zstd library (<b>org.lwjgl.zstd.libname</b>). */
    public static final Configuration<String> ZSTD_LIBRARY_NAME                  = new Configuration<>("org.lwjgl.zstd.libname", StateInit.STRING);

    // -- EGL

    /**
     * Set this property to false to disable automatic initialization of the EGL library.
     *
     * <p>By default, LWJGL will automatically initialize the EGL library when it is first accessed.</p>
     *
     * <p style="font-family: monospace">
     * Property: <b>org.lwjgl.egl.explicitInit</b>
     * <br>&nbsp; &nbsp;Usage: Static</p>
     */
    public static final Configuration<Boolean> EGL_EXPLICIT_INIT = new Configuration<>("org.lwjgl.egl.explicitInit", StateInit.BOOLEAN);

    /** Returns the default EGL library names for the current platform. */
    public static String[] EGL_LIBRARY_NAME_DEFAULTS() {
        return switch (Platform.get()) {
            case FREEBSD, LINUX -> new String[] {"libEGL.so.1"};
            case MACOSX -> new String[] {"EGL"};
            case WINDOWS -> new String[] {"libEGL", "EGL"};
        };
    }

    /** Similar to {@link #OPENGL_EXTENSION_FILTER} for the EGL library (<b>org.lwjgl.egl.extensionFilter</b>). */
    public static final Configuration<Object> EGL_EXTENSION_FILTER = new Configuration<>("org.lwjgl.egl.extensionFilter", StateInit.STRING);

    // -- GLFW

    /**
     * macOS only: Set this property to false to disable first thread detection on {@code glfwInit}.
     *
     * <p>By default, LWJGL will check if {@code glfwInit} is called on the first thread of the process. If not, an {@link IllegalStateException} will be
     * thrown.</p>
     *
     * <p>The JVM can be launched with {@code -XstartOnFirstThread} to make the main thread the first thread of the process.</p>
     *
     * <p style="font-family: monospace">
     * Property: <b>org.lwjgl.glfw.checkThread0</b>
     * <br>&nbsp; &nbsp;Usage: Dynamic</p>
     */
    public static final Configuration<Boolean> GLFW_CHECK_THREAD0 = new Configuration<>("org.lwjgl.glfw.checkThread0", StateInit.BOOLEAN);

    // -- NativeFileDialog

    /**
     * Set to true to enable NativeFileDialog's XDG Desktop Portal backend on Linux.
     *
     * <p style="font-family: monospace">
     * Property: <b>org.lwjgl.nfd.linux.portal</b>
     * <br>&nbsp; &nbsp;Usage: Static</p>
     */
    public static final Configuration<Boolean> NFD_LINUX_PORTAL = new Configuration<>("org.lwjgl.nfd.linux.portal", StateInit.BOOLEAN);

    // -- OPENAL

    /** Similar to {@link #EGL_EXPLICIT_INIT} for the OpenAL library (<b>org.lwjgl.openal.explicitInit</b>). */
    public static final Configuration<Boolean> OPENAL_EXPLICIT_INIT = new Configuration<>("org.lwjgl.openal.explicitInit", StateInit.BOOLEAN);

    /** Similar to {@link #OPENGL_EXTENSION_FILTER} for the OpenAL library (<b>org.lwjgl.openal.extensionFilter</b>). */
    public static final Configuration<Object> OPENAL_EXTENSION_FILTER = new Configuration<>("org.lwjgl.openal.extensionFilter", StateInit.STRING);

    // -- OPENCL

    /** Similar to {@link #EGL_EXPLICIT_INIT} for the OpenCL library (<b>org.lwjgl.opencl.explicitInit</b>). */
    public static final Configuration<Boolean> OPENCL_EXPLICIT_INIT = new Configuration<>("org.lwjgl.opencl.explicitInit", StateInit.BOOLEAN);

    /** Similar to {@link #OPENGL_EXTENSION_FILTER} for the OpenCL library (<b>org.lwjgl.opencl.extensionFilter</b>). */
    public static final Configuration<Object> OPENCL_EXTENSION_FILTER = new Configuration<>("org.lwjgl.opencl.extensionFilter", StateInit.STRING);

    // -- OPENGL

    /** Similar to {@link #EGL_EXPLICIT_INIT} for the OpenGL library (<b>org.lwjgl.opengl.explicitInit</b>). */
    public static final Configuration<Boolean> OPENGL_EXPLICIT_INIT = new Configuration<>("org.lwjgl.opengl.explicitInit", StateInit.BOOLEAN);

    /** Returns the default OpenGL library names for the current platform. */
    public static String[] OPENGL_LIBRARY_NAME_DEFAULTS() {
        return switch (Platform.get()) {
            case FREEBSD, LINUX -> new String[] {"libGLX.so.0", "libGL.so.1", "libGL.so"};
            case MACOSX -> new String[] {"/System/Library/Frameworks/OpenGL.framework/Versions/Current/OpenGL"};
            case WINDOWS -> new String[] {"opengl32"};
        };
    }

    /** Returns the default OSMEsa library names for the current platform. */
    public static String[] OPENGL_OSMESA_LIBRARY_NAME_DEFAULTS() {
        return switch (Platform.get()) {
            case FREEBSD, LINUX -> new String[] {"libOSMesa.so.8", "libOSMesa.so.6", "libOSMesa.so"};
            case MACOSX -> new String[] {"libOSMesa.8.dylib"};
            case WINDOWS -> new String[] {"libOSMesa", "OSMesa"};
        };
    }

    /**
     * Can be used to limit the maximum available OpenGL version.
     *
     * <p>This can be useful to ensure that an application has not accidentally used features only available in a higher OpenGL version. When set
     * programmatically, it can also be an {@link APIUtil.APIVersion} instance.</p>
     *
     * <p style="font-family: monospace">
     * Property: <b>org.lwjgl.opengl.maxVersion</b>
     * <br>&nbsp; &nbsp; Type: String (M.n) or an {@link APIUtil.APIVersion} instance
     * <br>&nbsp; &nbsp;Usage:
     * Static</p>
     */
    public static final Configuration<Object> OPENGL_MAXVERSION = new Configuration<>("org.lwjgl.opengl.maxVersion", StateInit.STRING);

    /**
     * Can be used to disable specific extensions.
     *
     * <p>This can be useful to ensure that an application behaves correctly with or without an extension. Supported values:</p>
     * <ul>
     * <li><em>comma-delimited string</em> - A list of extension names to disable.</li>
     * <li><em>&lt;classpath&gt;</em> - A class that implements the {@link Predicate Predicate&lt;String&gt;} interface. It will be instantiated using reflection.</li>
     * </ul>
     *
     * <p>When set programmatically, it can also be:</p>
     * <ul>
     * <li><em>a {@link java.util.List List&lt;String&gt;} instance</em> - A list of extension names to disable.</li>
     * <li><em>a {@link Predicate}&lt;String&gt; instance</em> - A predicate that accepts an extension name and returns true if it should be disabled.</li>
     * </ul>
     */
    public static final Configuration<Object> OPENGL_EXTENSION_FILTER = new Configuration<>("org.lwjgl.opengl.extensionFilter", StateInit.STRING);

    /**
     * Defines the API that manages OpenGL contexts.
     *
     * <p>Supported values:</p>
     * <ul>
     * <li><em>native</em> - context management is provided by the native platform.<br>
     * <li><em>EGL</em> - context management is provided by EGL.</li>
     * <li><em>OSMesa</em> - context management is provided by OSMesa.</li>
     * </ul>
     *
     * <p>If this option is not set, LWJGL will attempt to use the native platform API. If the native platform API is not available, it will attempt to use EGL
     * and then OSMesa.</p>
     *
     * <p>If this option is not set and Wayland is detected ({@code XDG_SESSION_TYPE == "wayland"} and {@code WAYLAND_DISPLAY} is defined) on Linux and
     * FreeBSD, then EGL becomes the default choice.</p>
     *
     * <p style="font-family: monospace">
     * Property: <b>org.lwjgl.opengl.contextAPI</b><br>
     * &nbsp; &nbsp; Type: String<br>
     * &nbsp; &nbsp;Usage: Dynamic</p>
     */
    public static final Configuration<String> OPENGL_CONTEXT_API = new Configuration<>("org.lwjgl.opengl.contextAPI", StateInit.STRING);

    // -- OPENGL ES

    /** Similar to {@link #EGL_EXPLICIT_INIT} for the OpenGL ES library (<b>org.lwjgl.opengles.explicitInit</b>). */
    public static final Configuration<Boolean> OPENGLES_EXPLICIT_INIT = new Configuration<>("org.lwjgl.opengles.explicitInit", StateInit.BOOLEAN);

    /** Returns the default OpenGL ES library names for the current platform. */
    public static String[] OPENGLES_LIBRARY_NAME_DEFAULTS() {
        return switch (Platform.get()) {
            case FREEBSD, LINUX -> new String[] {"libGLESv2.so.2"};
            case MACOSX -> new String[] {"GLESv2"};
            case WINDOWS -> new String[] {"libGLESv2", "GLESv2"};
        };
    }

    /** Similar to {@link #OPENGL_MAXVERSION} for the OpenGL ES library (<b>org.lwjgl.opengles.maxVersion</b>). */
    public static final Configuration<Object> OPENGLES_MAXVERSION = new Configuration<>("org.lwjgl.opengles.maxVersion", StateInit.STRING);

    /** Similar to {@link #OPENGL_EXTENSION_FILTER} for the OpenGL ES library (<b>org.lwjgl.opengles.extensionFilter</b>). */
    public static final Configuration<Object> OPENGLES_EXTENSION_FILTER = new Configuration<>("org.lwjgl.opengles.extensionFilter", StateInit.STRING);

    /**
     * Defines the API that manages OpenGL ES contexts.
     *
     * <p>Supported values:</p>
     * <ul>
     * <li><em>EGL</em> - context management is provided by EGL.</li>
     * <li><em>native</em> - context management is provided by the native platform.<br>
     * <li><em>OSMesa</em> - context management is provided by OSMesa.<br>
     * </ul>
     *
     * <p>If this option is not set, LWJGL will first attempt to use EGL. If EGL is not available, it will attempt to use the native platform API and then
     * OSMesa.</p>
     *
     * <p style="font-family: monospace">
     * Property: <b>org.lwjgl.opengl.contextAPI</b><br>
     * &nbsp; &nbsp; Type: String<br>
     * &nbsp; &nbsp;Usage: Dynamic</p>
     */
    public static final Configuration<String> OPENGLES_CONTEXT_API = new Configuration<>("org.lwjgl.opengles.contextAPI", StateInit.STRING);

    // -- OpenXR

    /** Similar to {@link #EGL_EXPLICIT_INIT} for the OpenXR library (<b>org.lwjgl.openxr.explicitInit</b>). */
    public static final Configuration<Boolean> OPENXR_EXPLICIT_INIT = new Configuration<>("org.lwjgl.openxr.explicitInit", StateInit.BOOLEAN);

    // -- VULKAN

    /** Similar to {@link #EGL_EXPLICIT_INIT} for the Vulkan library (<b>org.lwjgl.vulkan.explicitInit</b>). */
    public static final Configuration<Boolean> VULKAN_EXPLICIT_INIT = new Configuration<>("org.lwjgl.vulkan.explicitInit", StateInit.BOOLEAN);

    // -------------------------------------------------------------------

    private interface StateInit<T> extends Function<String, @Nullable T> {
        StateInit<Boolean> BOOLEAN = property -> {
            var value = System.getProperty(property);
            return value == null ? null : Boolean.parseBoolean(value);
        };

        StateInit<Integer> INT = Integer::getInteger;

        StateInit<String> STRING = System::getProperty;
    }

    private final String property;

    private volatile @Nullable T state;

    Configuration(String property, StateInit<? extends T> init) {
        this.property = property;
        this.state = init.apply(property);
    }

    public String getProperty() {
        return property;
    }

    /**
     * Sets the option value.
     *
     * @param value the value to set
     */
    public void set(@Nullable T value) {
        this.state = value;
    }

    /**
     * Returns the option value.
     *
     * <p>If the option value has not been set, null will be returned.</p>
     */
    public @Nullable T get() {
        return state;
    }

    /**
     * Returns the option value.
     *
     * <p>If the option value has not been set, the specified default value will be returned.</p>
     *
     * @param defaultValue the default value
     */
    public T get(T defaultValue) {
        var state = this.state;
        if (state == null) {
            state = defaultValue;
        }

        return state;
    }

}
