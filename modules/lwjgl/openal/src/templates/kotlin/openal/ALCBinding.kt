/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 */
package openal

import org.lwjgl.generator.*
import java.io.*

fun NativeClass.capName(core: String) =
    if (templateName.startsWith(prefixTemplate)) {
        if (prefix == core)
            "Open$core${templateName.substring(core.length)}"
        else
            templateName
    } else {
        "${prefixTemplate}_$templateName"
    }

private val NativeClass.isCore: Boolean get() = templateName.startsWith("ALC")

private const val ALC_CAP_CLASS = "ALCCapabilities"

val ALCBinding = Generator.register(object : APIBinding(
    Module.OPENAL,
    ALC_CAP_CLASS,
    APICapabilities.JAVA_CAPABILITIES, ffmConfigExpression = "ALC.LIBRARY_CONFIG"
) {

    private val classes by lazy { super.getClasses("ALC") }

    private val functions by lazy {
        classes.getFunctionPointers {
            it.hasNativeFunctions && it.prefix == "ALC"
        }
    }

    private val functionOrdinals by lazy {
        LinkedHashMap<String, Int>().also { functionOrdinals ->
            classes.asSequence()
                .filter { it.hasNativeFunctions && it.prefix == "ALC" }
                .forEach {
                    it.functions.asSequence()
                        .forEach { cmd ->
                            if (!cmd.has<Macro>() && !functionOrdinals.contains(cmd.name)) {
                                functionOrdinals[cmd.name] = functionOrdinals.size
                            }
                        }
                }
        }
    }

    override fun shouldCheckFunctionAddress(function: Func): Boolean = function.nativeClass.templateName != "ALC10"

    override fun generateFunctionAddress(writer: PrintWriter, function: Func) {
        writer.println("\t\tvar $FUNCTION_ADDRESS = ALC.getICD().${function.name};")
    }

    private fun PrintWriter.checkExtensionFunctions(nativeClass: NativeClass) {
        val capName = nativeClass.capName("ALC")

        print(
            """
    private static boolean check_${nativeClass.templateName}(FunctionProviderLocal provider, long device, PointerBuffer caps, Set<String> ext) {
        if (!ext.contains("$capName")) {
            return false;
        }"""
        )

        printCapabilityCheck(nativeClass, "ALC", capName, "provider, device") { functionOrdinals.getValue(it.name).toString() }
        println("$t}")
    }

    init {
        javaImport(
            "java.lang.foreign.*",
            "java.util.function.IntFunction",
            "org.lwjgl.*",
            "static org.lwjgl.system.Checks.*",
            "static org.lwjgl.system.MemoryUtil.*"
        )

    }

    override fun PrintWriter.generateJava() {
        generateJavaPreamble()
        println("public final class $ALC_CAP_CLASS {")

        val functionSet = LinkedHashSet<String>()
        classes.asSequence()
            .filter { it.hasNativeFunctions && it.prefix == "ALC" }
            .forEach {
                val functions = it.functions.asSequence()
                    .filter { cmd ->
                        if (!cmd.has<Macro>()) {
                            if (functionSet.add(cmd.name)) {
                                return@filter true
                            }
                        }
                        false
                    }
                    .joinToString(",\n$t$t") { cmd -> cmd.name }

                if (functions.isNotEmpty()) {
                    println("\n$t// ${it.templateName}")
                    println("${t}public final MemorySegment")
                    println("$t$t$functions;")
                }
            }

        println()

        classes.forEach {
            println(it.getCapabilityJavadoc())
            println("${t}public final boolean ${it.capName("ALC")};")
        }

        print(
            """
    /** Device handle. */
    final long device;

    /** Off-heap array of the above function addresses. */
    final PointerBuffer addresses;

    $ALC_CAP_CLASS(FunctionProviderLocal provider, long device, Set<String> ext, IntFunction<PointerBuffer> bufferFactory) {
        this.device = device;

        var caps = bufferFactory.apply(${functions.size});
"""
        )

        for (extension in classes) {
            val capName = extension.capName("ALC")
            print(
                if (extension.hasNativeFunctions && extension.prefix == "ALC")
                    "\n$t$t$capName = check_${extension.templateName}(provider, device, caps, ext);"
                else
                    "\n$t$t$capName = ext.contains(\"$capName\");"
            )
        }

        println()
        functionOrdinals.forEach { (it, index) ->
            print("\n$t$t$it = get(caps, $index);")
        }

        print(
            """

        addresses = ThreadLocalUtil.setupAddressBuffer(caps);
    }

    private static MemorySegment get(PointerBuffer caps, int index) {
        var address = caps.get(index);
        return address == NULL ? MemorySegment.NULL : MemorySegment.ofAddress(address);
    }

    /** Returns the buffer of OpenAL function pointers. */
    public PointerBuffer getAddressBuffer() {
        return addresses;
    }
"""
        )

        for (extension in classes) {
            if (extension.hasNativeFunctions && extension.prefix == "ALC") {
                checkExtensionFunctions(extension)
            }
        }

        println("\n}")
    }

})

// DSL Extensions

fun String.nativeClassALC(templateName: String, prefix: String = "ALC", postfix: String = "", init: (NativeClass.() -> Unit)? = null) =
    nativeClass(Module.OPENAL, templateName, prefix = prefix, prefixTemplate = "ALC", postfix = postfix, binding = ALCBinding, init = init)