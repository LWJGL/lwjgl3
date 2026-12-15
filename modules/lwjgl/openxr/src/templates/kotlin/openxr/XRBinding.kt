/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 */
package openxr

import org.lwjgl.generator.*
import org.lwjgl.generator.JavaImport.*
import openxr.XRFunctionType.*

private val NativeClass.capName: String
    get() = if (templateName.startsWith(prefix)) {
        if (prefix == "XR")
            "OpenXR${templateName.substring(2)}"
        else
            templateName
    } else {
        "${prefixTemplate}_$templateName"
    }

private enum class XRFunctionType {
    PROC,
    GLOBAL,
    INSTANCE
}

private val Func.type: XRFunctionType
    get() = when {
        name == "xrGetInstanceProcAddr"                 -> PROC // dlsym/GetProcAddress
        parameters[0].nativeType !is WrappedPointerType -> GLOBAL // xrGetInstanceProcAddr: XR_NULL_HANDLE
        else                                            -> INSTANCE // xrGetDeviceProcAddr: instance handle
    }

private val Func.isInstanceFunction get() = type === INSTANCE && !has<Macro>()

private val EXTENSION_NAME = "[A-Za-z0-9_]+".toRegex()

private fun getFunctionDependencyExpression(func: Func) = func.get<DependsOn>()
    .reference
    .let { expression ->
        if (EXTENSION_NAME.matches(expression))
            "ext.contains(\"$expression\")"
        else
            expression
    }

val XR_BINDING_INSTANCE = Generator.register(object : APIBinding(Module.OPENXR, "XRCapabilities", APICapabilities.PARAM_CAPABILITIES, ffmConfigExpression = "XR.LIBRARY_CONFIG") {

    override fun shouldCheckFunctionAddress(function: Func): Boolean = function.nativeClass.templateName != "XR10"

    override fun functionAddress(function: Func): JavaExpr {
        val caps = if (function.has<Capabilities>()) {
            JavaExpr.Raw(function.get<Capabilities>().expression)
        } else {
            val handle = function.getParams { it.nativeType is WrappedPointerType }.first()
            JavaExpr.Ref(handle.name).call("capabilities")
        }
        return caps.field(function.name)
    }

    private fun JavaWriter.checkExtensionFunctions(nativeClass: NativeClass, commands: Map<String, Int>) {
        val capName = nativeClass.capName

        print("""
    private static boolean check_${nativeClass.templateName}(FunctionProvider provider, MemorySegment[] caps, java.util.Set<String> ext) {
        if (!ext.contains("$capName")) {
            return false;
        }""")

        val dependencies = nativeClass.functions
            .filter { it.isInstanceFunction && it.has<DependsOn>() }
            .map(::getFunctionDependencyExpression)
            .foldIndexed(LinkedHashMap<String, Int>()) { index, map, expression ->
                if (!map.containsKey(expression)) {
                    map[expression] = index
                }
                map
            }
        if (dependencies.isNotEmpty()) {
            println()
            dependencies.forEach { (expression, index) ->
                print("\n$t${t}var flag$index = $expression ? 0 : Integer.MIN_VALUE;")
            }
        }

        print("\n\n$t${t}return ")
        printFunctionCheck(nativeClass, "XR", capName, commands, dependencies, ::getFunctionDependencyExpression) { it.isInstanceFunction }
        println(';')
        println("$t}")
    }

    override val baseImports = capabilityImports(FOREIGN)

    override fun JavaWriter.generateJava() {
        println("@SuppressWarnings(\"SimplifiableIfStatement\")")
        println("public class XRCapabilities {")

        val classes = super.getClasses("XR")

        val instanceCommands = LinkedHashMap<String, Int>()
        classes.asSequence()
            .filter { it.hasNativeFunctions }
            .forEach {
                val functions = it.functions
                    .filter { cmd ->
                        if (cmd.isInstanceFunction) {
                            if (!instanceCommands.contains(cmd.name)) {
                                instanceCommands[cmd.name] = instanceCommands.size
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

        println(
            """
    /** The OpenXR API version number. */
    public final long apiVersion;
"""
        )

        classes
            .forEach {
                println(it.getCapabilityJavadoc())
                println("${t}public final boolean ${it.capName};")
            }

        print(
            """
    XRCapabilities(FunctionProvider provider, long apiVersion, Set<String> ext) {
        this.apiVersion = apiVersion;

        var caps = new MemorySegment[${instanceCommands.size}];
        Arrays.fill(caps, MemorySegment.NULL);
"""
        )

        classes.forEach {
            val capName = it.capName
            if (it.functions.any { func -> func.isInstanceFunction }) {
                print("\n$t$t$capName = check_${it.templateName}(provider, caps, ext);")
            } else {
                print("\n$t$t$capName = ext.contains(\"$capName\");")
            }
        }

        println()
        instanceCommands.forEach { (it, index) ->
            print("\n$t$t$it = caps[$index];")
        }

        print(
            """
    }
""")

        for (extension in classes) {
            if (extension.functions.any { it.isInstanceFunction }) {
                checkExtensionFunctions(extension, instanceCommands)
            }
        }

        println("\n}")
    }

})

// DSL Extensions

val GlobalCommand = Capabilities("XR.getGlobalCommands()")

fun String.nativeClassXR(
    templateName: String,
    type: String,
    prefix: String = "XR",
    prefixMethod: String = prefix.lowercase(),
    postfix: String = "",
    init: (NativeClass.() -> Unit)? = null
): NativeClass {
    check(type == "instance")
    return nativeClass(
        Module.OPENXR,
        templateName,
        prefix = prefix,
        prefixMethod = prefixMethod,
        postfix = postfix,
        binding = XR_BINDING_INSTANCE,
        init = init
    )
}