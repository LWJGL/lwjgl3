/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 */
package org.lwjgl.generator

import java.io.*
import java.lang.reflect.*
import java.nio.*
import java.nio.file.*
import java.nio.file.attribute.*
import java.util.*
import java.util.concurrent.*
import java.util.concurrent.atomic.*
import kotlin.math.*

/*
    A template will be generated in the following cases:

    - The target Java source does not exist.
    - The source template has a later timestamp than the target.
    - Any file in the source package has later timestamp than the target.
    - Any file in the generator itself has later timestamp than the target. (implies re-generation of all templates)

    Example template: <templates>/opengl/templates/ARB_imaging.kt

    - Generator source      -> <generator>/src/main/kotlin/org/lwjgl/generator/
    - Source package        -> <templates>/opengl/
    - Source template       -> <templates>/opengl/templates/ARB_imaging.kt

    - Target source (Java)  -> <module>/src/generated/java/opengl/org/lwjgl/opengl/ARBImaging.java
    - Target source (C)     -> <module>/src/generated/c/opengl/org_lwjgl_opengl_ARBImaging.c
*/
fun main(args: Array<String>) {
    System.setProperty("file.encoding", "UTF8")
    System.setProperty("line.separator", "\n")

    require(args.isNotEmpty()) {
        "Module root path not specified"
    }

    require(Files.isDirectory(Paths.get(args[0]))) {
        "Invalid module root path: ${args[0]}"
    }

    val nativeBuild = System.getProperty("native.output")?.let {
        NativeBuild(
            requireNotNull(System.getProperty("native.platform")) { "Native build platform not specified" },
            requireNotNull(System.getProperty("native.arch")) { "Native build architecture not specified" },
            Paths.get(it)
        )
    }

    Generator(args[0], nativeBuild).apply {
        // We discover templates reflectively.
        // For a package passed to the generate function, we  search for <package>.templates.* class files and run any public static methods that return
        // NativeClass objects.

        // Note: For a Kotlin package X.Y.Z, <Z>Package is the class Kotlin generates that contains all top-level functions/properties in that package.
        // Example: org.lwjgl.opengl -> org.lwjgl.opengl.OpenglPackage (the first letter is capitalized)

        val pool = ForkJoinPool.commonPool()

        // Generate bindings
        try {
            val errors = AtomicInteger()

            Module.entries.let { modules ->
                val latch = CountDownLatch(modules.size)
                modules.forEach {
                    pool.submit {
                        try {
                            this.generateModule(it)
                        } catch (t: Throwable) {
                            errors.incrementAndGet()
                            t.printStackTrace()
                        }
                        latch.countDown()
                    }
                }
                latch.await()
            }

            if (errors.get() != 0)
                throw RuntimeException("Generation failed")

            generateNativeSymbols()

            // Generate utility classes. These are auto-registered during the process above.

            CountDownLatch(3).let { latch ->
                fun submit(work: () -> Unit) {
                    pool.submit {
                        try {
                            work()
                        } catch (t: Throwable) {
                            errors.incrementAndGet()
                            t.printStackTrace()
                        }
                        latch.countDown()
                    }
                }

                fun <T : GeneratorTarget> generateRegistered(typeName: String, targets: Iterable<T>) {
                    targets.forEach {
                        try {
                            generateSimple(it) { target -> target.generateJava() }
                        } catch (e: Exception) {
                            throw RuntimeException("Uncaught exception while generating $typeName: ${it.packageName}.${it.className}", e)
                        }
                    }
                }

                submit { generateRegistered("struct", Generator.structs) }
                submit { generateRegistered("callback", Generator.callbacks) }
                submit { generateRegistered("custom class", Generator.customClasses) }

                latch.await()
            }

            if (errors.get() != 0)
                throw RuntimeException("Generation failed")
        } finally {
            pool.shutdown()
        }
    }
}

/** A native build, for which the generator writes export lists. The Ant build provides its platform, architecture and output directory. */
class NativeBuild(val platform: String, val arch: String, val output: Path) {
    init {
        require(platform in arrayOf("freebsd", "linux", "macos", "windows")) {
            "Unsupported native build platform: $platform"
        }
    }

    /** Native code in a subdirectory, e.g. linux for core.linux, is compiled on the platform with that name only. */
    internal fun compiles(nativeClass: NativeClass) = nativeClass.nativeSubPath.isEmpty() || nativeClass.nativeSubPath == platform
}

class Generator(private val moduleRoot: String, private val nativeBuild: NativeBuild?) {

    companion object {
        // package -> #name -> class#prefix_name
        internal val tokens = ConcurrentHashMap<Module, MutableMap<String, String>>()
        // package -> #name() -> class#prefix_name()
        internal val functions = ConcurrentHashMap<Module, MutableMap<String, String>>()

        internal val structs = ConcurrentLinkedQueue<Struct>()
        internal val structChildren = ConcurrentHashMap<Module, MutableMap<String, MutableList<Struct>>>()

        internal val callbacks = ConcurrentLinkedQueue<CallbackFunction>()
        internal val customClasses = ConcurrentLinkedQueue<GeneratorTarget>()

        /** Registers a struct definition. */
        fun register(struct: Struct): Struct {
            if (struct.module.enabled) {
                structs.add(struct)
                if (struct.parentStruct != null) {
                    structChildren
                        .getOrPut(struct.module) { HashMap() }
                        .getOrPut(struct.parentStruct.nativeName) { ArrayList() }
                        .add(struct)
                }
            }
            return struct
        }

        /** Registers a callback function. */
        fun register(callback: CallbackFunction) {
            if (callback.module.enabled)
                callbacks.add(callback)
        }

        /** Registers a custom class. */
        fun <T : GeneratorTarget> register(customClass: T): T {
            if (customClass.module.enabled)
                customClasses.add(customClass)
            return customClass
        }
    }

    private val exportClasses = ConcurrentHashMap<Module, Collection<NativeClass>>()

    private val GENERATOR_LAST_MODIFIED = sequenceOf(
        Paths.get("modules/generator/src/main/kotlin").lastModified(),
        Paths.get("config/build-bindings.xml").lastModified
    ).fold(0L, ::max)

    private fun methodFilter(method: Method, javaClass: Class<*>) =
    // static
        method.modifiers and Modifier.STATIC != 0 &&
        // returns NativeClass
        method.returnType === javaClass &&
        // has no arguments
        method.parameterTypes.isEmpty()

    private fun apply(packagePath: String, packageName: String, consume: Sequence<Method>.() -> Unit) {
        val packageDirectory = Paths.get(packagePath)
        check(Files.isDirectory(packageDirectory))

        Files.list(packageDirectory)
            .filter { KOTLIN_PATH_MATCHER.matches(it) }
            .sorted()
            .also {
                it.forEach { path ->
                    try {
                        Class
                            .forName("$packageName.${path.fileName.toString().substringBeforeLast('.').upperCaseFirst}Kt")
                            .methods
                            .asSequence()
                            .consume()
                    } catch (_: ClassNotFoundException) {
                        // ignore
                    }
                }
                it.close()
            }
    }

    private val KT = "Kt$".toRegex()
    internal fun generateModule(module: Module) {
        val packageKotlin = module.packageKotlin
        val pathKotlin = "$moduleRoot/${module.path}/src/templates/kotlin/${packageKotlin.replace('.', '/')}"

        val moduleLastModified = Paths.get(pathKotlin).lastModified(maxDepth = 1)
        moduleLastModifiedMap[module] = moduleLastModified

        if (!module.enabled)
            return

        val pathKotlinTemplates = "$pathKotlin/templates"

        // Find the template methods
        val templates = TreeSet<Method> { o1, o2 -> o1.name.compareTo(o2.name) }
        apply(pathKotlinTemplates, "$packageKotlin.templates") {
            this.filterTo(templates) {
                methodFilter(it, NativeClass::class.java)
            }
        }
        if (templates.isEmpty()) {
            println("*WARNING* No templates found in $packageKotlin.templates package.")
            return
        }

        // Get classes with bodies and register tokens/functions
        val packageTokens = LinkedHashMap<String, String>()
        val packageFunctions = LinkedHashMap<String, String>()

        val duplicateTokens = HashSet<String>()
        val duplicateFunctions = HashSet<String>()

        val classes = LinkedHashSet<NativeClass>()
        for (template in templates) {
            val nativeClass = template.invoke(null) as NativeClass? ?: continue

            check(nativeClass.module === module) {
                "NativeClass ${nativeClass.className} has invalid module [${nativeClass.module.name}]. Should be: [${module.name}]"
            }

            if (nativeClass.hasBody) {
                classes.add(nativeClass)
                nativeClass.lmt = max(nativeClass.lmt, nativeClass.getLastModified(pathKotlinTemplates, template.declaringClass.simpleName.replace(KT, ".kt")))
            }
        }

        // Find and run configuration methods
        //runConfiguration(packagePath, packageName)
        apply(pathKotlin, packageKotlin) {
            this
                .filter { methodFilter(it, Void.TYPE) }
                .forEach {
                    it.invoke(null)
                }
        }

        for (nativeClass in classes) {
            // Register tokens/functions for javadoc link references
            nativeClass.registerLinks(
                packageTokens,
                duplicateTokens,
                packageFunctions,
                duplicateFunctions
            )
        }

        packageTokens.keys.removeAll(duplicateTokens)
        packageFunctions.keys.removeAll(duplicateFunctions)

        tokens[module] = packageTokens
        functions[module] = packageFunctions

        for (nativeClass in classes) {
            for (struct in nativeClass.byValueStructs) {
                FFMStruct.register(struct.definition)
            }
        }

        // Core packages share one physical library. Collect all packages before emitting its export lists.
        exportClasses[module] = classes
        classes.forEach { nativeClass ->
            generate(nativeClass, max(moduleLastModified, GENERATOR_LAST_MODIFIED))
        }
    }

    private fun generate(nativeClass: NativeClass, moduleLastModified: Long) {
        val outputJava = Paths
            .get("$moduleRoot/${nativeClass.module.path}/src/generated/java/${nativeClass.packageName.replace('.', '/')}/${nativeClass.className}.java")

        val lmt = max(nativeClass.lmt, moduleLastModified)
        if (lmt < outputJava.lastModified) {
            //println("SKIPPED: ${nativeClass.packageName}.${nativeClass.className}")
            return
        }

        //println("GENERATING: ${nativeClass.packageName}.${nativeClass.className}")

        generateOutput(nativeClass, outputJava, lmt) {
            it.generateJava()
        }

        if (!nativeClass.skipNative) {
            generateNative(nativeClass) {
                generateOutput(nativeClass, it) { out ->
                    out.generateNative()
                }
            }
        } else
            nativeClass.nativeDirectivesWarning()
    }

    internal fun generateSimple(
        target: GeneratorTarget,
        forceSkipNative: Boolean = false,
        version: String = "",
        generate: (GeneratorTarget.(PrintWriter) -> Unit)
    ) {
        val modulePath = "$moduleRoot/${target.module.path}$version"
        val packageKotlin = target.module.packageKotlin
        val pathKotlin = "$modulePath/src/templates/kotlin/${packageKotlin.replace('.', '/')}"

        val outputJava = Paths.get("$modulePath/src/generated/java/${target.packageName.replace('.', '/')}/${target.className}.java")

        val lmt = if (target.sourceFile == null) null else max(
            target.getLastModified(pathKotlin, target.sourceFile),
            max(moduleLastModifiedMap[target.module]!!, GENERATOR_LAST_MODIFIED)
        )

        if (lmt != null && lmt < outputJava.lastModified) {
            //println("SKIPPED: ${target.packageName}.${target.className}")
            return
        }

        //println("GENERATING: ${target.packageName}.${target.className}")

        generateOutput(target, outputJava, lmt) {
            generate(it)
        }

        if (target is GeneratorTargetNative && !target.skipNative && !forceSkipNative) {
            generateNative(target) {
                generateOutput(target, it) { out ->
                    out.generateNative()
                }
            }
        }
    }

    private fun generateNative(target: GeneratorTargetNative, generate: (Path) -> Unit) {
        val targetFile =
            "${target.nativeSubPath.let { if (it.isEmpty()) "" else "$it/" }}${target.nativeFileName}.${if (target.cpp) "cpp" else "c"}"
        generate(Paths.get("$moduleRoot/${target.module.path}/src/generated/c/$targetFile"))
    }

    internal fun generateNativeSymbols() {
        val build = nativeBuild ?: return
        exportClasses.values.flatten().groupBy { it.module.path }.forEach { (path, classes) ->
            val bindings = classes.mapNotNull { it.binding as? SimpleBinding }.filter { it.exportSymbols }
            if (bindings.isEmpty()) return@forEach

            val symbols = TreeSet<String>()
            // Native adapters are exported as function pointers or constant data.
            val data = HashSet<String>()
            classes.forEach { nativeClass ->
                val binding = nativeClass.binding as? SimpleBinding ?: return@forEach
                if (!binding.exportSymbols || !build.compiles(nativeClass)) return@forEach
                if (binding.setupAllocator) symbols.add("lwjgl_setup_malloc")
                nativeClass.functions
                    .filter { it.exportIf(build) }
                    .filter { (it.hasFFM && !it.hasFFMFunctionAddress) || (it.has<Macro>() && it.has<Address>()) }
                    .forEach {
                        symbols.add(it.nativeSymbol)
                        if (it.hasNativeShim) data.add(it.nativeSymbol)
                    }
            }
            bindings.forEach { binding ->
                binding.extraSymbols[build.arch]?.let(symbols::addAll)
            }
            generateNativeSymbols(build, build.output.resolve(path), symbols, data, path == "core")
        }
    }

    private fun generateNativeSymbols(build: NativeBuild, output: Path, symbols: SortedSet<String>, data: Set<String>, retainJNI: Boolean) {
        when (build.platform) {
            "freebsd", "linux" -> generateOutput(symbols, output.resolve("version.script")) { writer ->
                writer.print(HEADER)
                writer.println("{\n${t}global:")
                if (retainJNI) writer.println("$t${t}*org_lwjgl_*;\n$t${t}JNI_On*;")
                forEach { writer.println("$t$t$it;") }
                writer.println("${t}local: *;\n};")
            }
            "macos" -> generateOutput(symbols, output.resolve("exports.list")) { writer ->
                writer.println("""# Copyright LWJGL. All rights reserved.
# License terms: https://www.lwjgl.org/license
# MACHINE GENERATED FILE, DO NOT EDIT""")
                if (retainJNI) writer.println("*org_lwjgl_*\n_JNI_On*")
                forEach { writer.println("_$it") }
            }
            "windows" -> generateOutput(symbols, output.resolve("exports.def")) { writer ->
                writer.println("""; Copyright LWJGL. All rights reserved.
; License terms: https://www.lwjgl.org/license
; MACHINE GENERATED FILE, DO NOT EDIT""")
                writer.println("EXPORTS")
                forEach { writer.println("    $it${if (it in data) " DATA" else ""}") }
            }
        }
    }

}

// File management

private val moduleLastModifiedMap: MutableMap<Module, Long> = ConcurrentHashMap()

internal val Path.lastModified
    get() = if (Files.isRegularFile(this))
        Files.getLastModifiedTime(this).toMillis()
    else
        0L

private val KOTLIN_PATH_MATCHER = FileSystems.getDefault().getPathMatcher("glob:**/*.kt")

internal fun Path.lastModified(
    maxDepth: Int = Int.MAX_VALUE,
    glob: String? = null,
    matcher: PathMatcher = if (glob == null) KOTLIN_PATH_MATCHER else FileSystems.getDefault().getPathMatcher("glob:$glob")
): Long {
    check(Files.isDirectory(this)) {
        "$this is not a directory"
    }

    return Files
        .find(this, maxDepth, { path, _ -> matcher.matches(path) })
        .mapToLong(Path::lastModified)
        .reduce(0L, Math::max)
}

private fun ensurePath(path: Path) {
    val parent = path.parent ?: throw IllegalArgumentException("The given path has no parent directory.")

    if (!Files.isDirectory(parent)) {
        println("\tMKDIR: $parent")
        Files.createDirectories(parent)
    }
}

private fun readFile(file: Path) = Files.newByteChannel(file).use {
    val bytesTotal = it.size().toInt()
    val buffer = ByteBuffer.allocateDirect(bytesTotal)

    var bytesRead = 0
    do {
        bytesRead += it.read(buffer)
    } while (bytesRead < bytesTotal)

    buffer.flip()
}

private fun <T> generateOutput(
    target: T,
    file: Path,
    /** If not null, the file timestamp will be updated if no change occured since last generation. */
    lmt: Long? = null,
    generate: T.(PrintWriter) -> Unit
) {
    // TODO: Add error handling

    ensurePath(file)

    if (Files.isRegularFile(file)) {
        // Generate in-memory
        val baos = ByteArrayOutputStream(4 * 1024)
        PrintWriter(OutputStreamWriter(baos, Charsets.UTF_8)).use {
            target.generate(it)
        }

        // Compare the existing file content with the generated content.
        val before = readFile(file)
        val after = baos.toByteArray()

        fun somethingChanged(before: ByteBuffer, after: ByteArray): Boolean {
            return before.remaining() != after.size || (0 until before.limit()).any { before.get(it) != after[it] }
        }

        if (somethingChanged(before, after)) {
            println("\tUPDATING: $file")
            // Overwrite
            Files.newOutputStream(file).use {
                it.write(after)
            }
        } else if (lmt != null) {
            // Update the file timestamp
            Files.setLastModifiedTime(file, FileTime.fromMillis(lmt + 1))
        }
    } else {
        println("\tWRITING: $file")
        PrintWriter(Files.newBufferedWriter(file, Charsets.UTF_8)).use {
            target.generate(it)
        }
    }
}

/** Returns true if the array was empty. */
internal inline fun <T> Array<out T>.forEachWithMore(apply: (T, Boolean) -> Unit): Boolean {
    for (i in 0..this.lastIndex)
        apply(this[i], 0 < i)
    return this.isEmpty()
}

/** Returns true if the collection was empty. */
internal fun <T> Collection<T>.forEachWithMore(moreOverride: Boolean = false, apply: (T, Boolean) -> Unit): Boolean =
    this.asSequence().forEachWithMore(moreOverride, apply)

/** Returns true if the sequence was empty. */
internal fun <T> Sequence<T>.forEachWithMore(moreOverride: Boolean = false, apply: (T, Boolean) -> Unit): Boolean {
    var more = moreOverride
    for (item in this) {
        apply(item, more)
        if (!more)
            more = true
    }
    return more
}

/** Returns the string with the first letter uppercase. */
internal val String.upperCaseFirst
    get() = if (this.length <= 1)
        this.uppercase()
    else
        "${Character.toUpperCase(this[0])}${this.substring(1)}"
