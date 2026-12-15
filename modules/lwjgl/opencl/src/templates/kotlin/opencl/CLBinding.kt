/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 */
package opencl

import org.lwjgl.generator.*
import org.lwjgl.generator.JavaImport.*

private val NativeClass.capName: String
    get() = if (templateName.startsWith(prefix)) {
        if (prefix == "CL")
            "OpenCL${templateName.substring(2)}"
        else
            templateName
    } else {
        "${prefixTemplate}_$templateName"
    }

private const val CAPABILITIES_CLASS = "CLCapabilities"

private val CLBinding = Generator.register(object : APIBinding(
    Module.OPENCL,
    CAPABILITIES_CLASS,
    APICapabilities.JAVA_CAPABILITIES, ffmConfigExpression = "CL.LIBRARY_CONFIG"
) {

    override fun shouldCheckFunctionAddress(function: Func): Boolean = function.nativeClass.templateName != "CL10"

    override fun functionAddress(function: Func) = JavaExpr.Ref("CL").call("getICD").field(function.name)

    override val baseImports = capabilityImports(FOREIGN, API_UTIL, MEMORY)

    override fun JavaWriter.generateJava() {
        println("public class $CAPABILITIES_CLASS {\n")

        val classes = super.getClasses("CL")

        val addresses = classes.getFunctionPointers()

        println("${t}public final MemorySegment")
        println(addresses.joinToString(",\n$t$t", prefix = "$t$t", postfix = ";\n", transform = Func::name))

        classes.forEach {
            println(it.getCapabilityJavadoc())
            println("${t}public final boolean ${it.capName};")
        }

        // ICD/Platform constructor
        println("\n$t$CAPABILITIES_CLASS(FunctionProvider provider, Set<String> ext) {")
        println(addresses.joinToString(",\n$t$t$t", prefix = "$t${t}this(ext,\n$t$t$t", postfix = "\n$t$t);\n$t}") {
            "getFunctionAddress(provider, ${it.functionAddress})"
        })

        // Device constructor
        println("\n$t$CAPABILITIES_CLASS(CLCapabilities caps, Set<String> ext) {")
        println(addresses.joinToString(",\n$t$t$t", prefix = "$t${t}this(ext,\n$t$t$t", postfix = "\n$t$t);\n$t}") {
            "caps.${it.name}"
        })

        // Common constructor
        println("\n${t}private $CAPABILITIES_CLASS(Set<String> ext, MemorySegment... functions) {")
        println(addresses.mapIndexed { i, function -> "${function.name} = functions[$i];" }.joinToString("\n$t$t", prefix = "$t$t"))
        for (extension in classes) {
            val capName = extension.capName
            print(
                if (extension.functions.any(::isRequiredFunction))
                    "\n$t$t$capName = check_${extension.templateName}(ext);"
                else
                    "\n$t$t$capName = ext.contains(\"$capName\");"
            )
        }
        print("""
    }

    private static MemorySegment getFunctionAddress(FunctionProvider provider, String functionName) {
        var address = provider.getFunctionAddress(functionName);
        return address == NULL ? MemorySegment.NULL : MemorySegment.ofAddress(address);
    }

    private static boolean checkExtension(String extension, boolean supported) {
        if (supported) {
            return true;
        }

        apiLog("[CL] " + extension + " was reported as available but an entry point is missing.");
        return false;
    }
""")

        for (extension in classes.filter { it.functions.any(::isRequiredFunction) }) {
            printExtensionCheck(extension, extension.capName)
        }

        println("\n}")
    }

})

// DSL Extensions

fun String.nativeClassCL(templateName: String, postfix: String = "", init: (NativeClass.() -> Unit)? = null) =
    nativeClass(Module.OPENCL, templateName, prefix = "CL", postfix = postfix, prefixTemplate = "cl", binding = CLBinding, init = init)