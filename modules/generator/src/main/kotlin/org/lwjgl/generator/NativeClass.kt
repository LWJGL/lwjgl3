/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 */
package org.lwjgl.generator

import org.lwjgl.generator.JavaImport.*
import java.io.*

const val EXT_FLAG = ""

fun capabilityImports(vararg imports: JavaImport) = listOf(UTIL, SYSTEM, *imports)

enum class APICapabilities {
    NONE,
    JNI_CAPABILITIES,
    JAVA_CAPABILITIES,
    PARAM_CAPABILITIES
}

/**
 * The Generator can be customized with binding-specific overrides using this class. This class must implemented for bindings that are loaded dynamically. It
 * is not necessary for libraries that are static compiled/linked into the LWJGL natives.
 */
abstract class APIBinding(
    module: Module,
    className: String,
    val apiCapabilities: APICapabilities = APICapabilities.NONE,
    val ffmConfigExpression: String? = null
) : GeneratorTarget(module, className) {

    private val _classes: MutableList<NativeClass> = ArrayList()

    fun getClasses(corePrefix: String): List<NativeClass> {
        val classes = ArrayList(_classes)
        classes.sortWith { o1, o2 ->
            // Core functionality first, extensions after
            val isCore1 = o1.templateName.startsWith(corePrefix)
            val isCore2 = o2.templateName.startsWith(corePrefix)

            if (isCore1 xor isCore2)
                (if (isCore1) -1 else 1)
            else
                o1.templateName.compareTo(o2.templateName, ignoreCase = true)
        }
        return classes
    }

    protected fun List<NativeClass>.getFunctionPointers(predicate: (NativeClass) -> Boolean = { it.hasNativeFunctions }) = this.asSequence()
        .filter(predicate)
        .flatMap { it.functions }
        .filter { !it.has<Reuse>() && !it.has<Macro>() }
        .toList()

    protected fun isRequiredFunction(func: Func) = !func.has<Macro>() && !func.has<IgnoreMissing>()

    /** Populate optional slots without using the result to determine extension support. */
    protected fun JavaWriter.printOptionalFunctions(
        nativeClass: NativeClass,
        provider: String = "provider",
        index: (Func) -> String
    ) {
        val optional = nativeClass.functions.filter { !it.has<Macro>() && it.has<IgnoreMissing>() }.toList()
        if (optional.isEmpty()) return

        print("\n\n$t$t")
        renderFunctionCheck(functionCheck(optional, provider, index))
        print(';')
    }

    protected fun JavaWriter.printRequiredFunctions(
        nativeClass: NativeClass,
        provider: String = "provider",
        index: (Func) -> String,
        include: (Func) -> Boolean = { true }
    ) {
        val functions = nativeClass.functions.filter { isRequiredFunction(it) && include(it) }.toList()
        renderFunctionCheck(functionCheck(functions, provider, index))
    }

    protected fun JavaWriter.printExtensionCheck(nativeClass: NativeClass, capName: String) {
        val names = nativeClass.functions.filter(::isRequiredFunction).map(Func::name).toList()
        val check = CHECKS.call("checkFunctions", trailingArgs = names)
        val capability = stringLiteral(capName)
        val supported = JavaExpr.Call("checkExtension", listOf(capability, check))
        val condition = JavaExpr.Ref("ext").call("contains", capability).binary("&&", supported)
        println()
        render(JavaMethod("check_${nativeClass.templateName}", JavaType("boolean"),
            listOf(JavaParameter(JavaType("Set<String>", owner = UTIL), "ext")), "private ", listOf(JavaStatement.Return(condition))))
    }

    protected fun JavaWriter.printCapabilityCheck(
        nativeClass: NativeClass,
        api: String,
        capName: String,
        provider: String = "provider",
        index: (Func) -> String
    ) {
        printOptionalFunctions(nativeClass, provider, index)
        print("\n\n$t${t}return ")
        val required = nativeClass.functions.filter(::isRequiredFunction).toList()
        if (required.isEmpty()) print("true") else renderFunctionCheck(functionCheck(required, provider, index).reportMissing(api, capName))
        println(';')
    }

    fun addClass(clazz: NativeClass) {
        _classes.add(clazz)
    }

    // Capabilities depend on all templates in the module and must always be regenerated.
    override fun getSourceFileName(): String? = null

    /** Expression used to initialize the local function address, if one is needed. */
    abstract fun functionAddress(function: Func): JavaExpr?

    // OVERRIDES

    open fun getFunctionOrdinal(function: Func): Int = 0

    /** Can be overridden to implement a custom condition for checking the function address. */
    open fun shouldCheckFunctionAddress(function: Func) = apiCapabilities.ordinal > 1 && !function.hasExplicitFunctionAddress

}

/** An APIBinding without an associated capabilities class.  */
abstract class SimpleBinding(
    module: Module,
    internal val libraryExpression: String,
    ffmConfigExpression: String? = null,
    val setupAllocator: Boolean = false,
    /** Generates linker export files for a library compiled inside LWJGL. */
    val exportSymbols: Boolean = false
) : APIBinding(module, "*", ffmConfigExpression = ffmConfigExpression) {
    /** Additional native exports, keyed by target architecture. */
    open val extraSymbols: Map<String, Set<String>> = emptyMap()

    override fun JavaWriter.generateJava() = Unit
    override fun functionAddress(function: Func): JavaExpr? {
        if (function.hasFFM && !function.hasFFMFunctionAddress) return null
        val address = JavaExpr.Ref("Binding").field(function.simpleName)
        return if (function.hasCustomJNI || function.has<Address>()) address.call("address") else address
    }

    abstract fun generateFunctionSetup(writer: JavaWriter, nativeClass: NativeClass)

    protected fun JavaWriter.generateBindingInterface(nativeClass: NativeClass) {
        generateFFMBinding(nativeClass, libraryExpression)
    }
}

/**
 * Binds functions through function pointers exported by the core library, which the bindings read with FFMAddress. A pointer usually holds the address of
 * the function itself, as selected by the headers, inline functions and CRT of the core library. Macros and symbol addresses go through an adapter
 * function instead. Constant macros, including symbol addresses, are exported as constant data.
 */
class NativeBinding(module: Module) : SimpleBinding(
    module,
    "CoreNative.LOOKUP",
    ffmConfigExpression = "CoreNative.LIBRARY_CONFIG",
    exportSymbols = true
) {
    override fun generateFunctionSetup(writer: JavaWriter, nativeClass: NativeClass) {
        writer.generateBindingInterface(nativeClass)
    }
}

/** Creates a simple APIBinding that stores the shared library and function pointers inside the binding class. The shared library is never unloaded. */
fun simpleBinding(
    module: Module,
    libraryName: String = module.name.lowercase(),
    libraryExpression: String = "\"$libraryName\"",
    bundledWithLWJGL: Boolean = false,
    preamble: String? = null,
    setupAllocator: Boolean = false,
    exportSymbols: Boolean = false
) = object : SimpleBinding(module, libraryName.uppercase(), setupAllocator = setupAllocator, exportSymbols = exportSymbols) {
    // TODO: Sync HARFBUZZ_BINDING if this changes
    override fun generateFunctionSetup(writer: JavaWriter, nativeClass: NativeClass) {
        val libraryReference = libraryName.uppercase()
        with(writer) {
            if (preamble != null) {
                println(preamble)
            }
            println("\n${t}private static final SharedLibrary $libraryReference = Library.loadNative(${nativeClass.className}.class, \"${module.java}\", $libraryExpression${if (bundledWithLWJGL) ", true" else ""});", SYSTEM)
            if (setupAllocator) {
                println("\n${t}static { apiSetupAllocator($libraryReference); }", API_UTIL)
            }
            generateBindingInterface(nativeClass)
            println("""
    /** Returns the $libraryName {@link SharedLibrary}. */
    public static SharedLibrary getLibrary() {
        return $libraryReference;
    }""")
        }
    }
}

/**
 * Creates a simple APIBinding that resolves functions with a JDK symbol lookup, instead of LWJGL's library loaders. The loaders use these bindings, so
 * their initialization must not depend on the loaders or on the core library. Wrapper methods that encode strings still use the MemoryStack.
 *
 * @param lookupExpression a Java expression that returns the `SymbolLookup` of the library
 */
fun lookupBinding(
    module: Module,
    lookupExpression: String
) = object : SimpleBinding(module, "LOOKUP", ffmConfigExpression = "LIBRARY_CONFIG") {
    override fun generateFunctionSetup(writer: JavaWriter, nativeClass: NativeClass) {
        with(writer) {
            val config = if (module.binderConfigOwner != null) {
                "${nativeClass.binderConfigExpression}.withSymbolLookup(LOOKUP)"
            } else {
                imports.add(INVOKE)
                imports.add(FFM_METHODS)
                "ffmConfigBuilder(MethodHandles.lookup()).withSymbolLookup(LOOKUP).build()"
            }
            println("""
    private static final SymbolLookup LOOKUP = $lookupExpression;

    static final FFMConfig LIBRARY_CONFIG = $config;""", FOREIGN, FFM)
            generateBindingInterface(nativeClass)
        }
    }
}

/** Creates a simple APIBinding that delegates function pointer loading to this APIBinding. */
fun APIBinding.delegate(
    libraryExpression: String,
    ffmConfigExpression: String
) = object : SimpleBinding(module, libraryExpression, ffmConfigExpression, exportSymbols = (this@delegate as? SimpleBinding)?.exportSymbols == true) {
    override fun generateFunctionSetup(writer: JavaWriter, nativeClass: NativeClass) {
        writer.generateBindingInterface(nativeClass)
    }
}

class NativeClass internal constructor(
    module: Module,
    className: String,
    nativeSubPath: String,
    val templateName: String = className,
    val prefix: String,
    val prefixMethod: String,
    val prefixConstant: String,
    val prefixTemplate: String,
    val postfix: String,
    val binding: APIBinding?
) : GeneratorTargetNative(module, className, nativeSubPath) {
    companion object {
        private val VOID_ARGS = Parameter(void, ANONYMOUS)
    }

    // Several reflected template methods may contribute to the same native class.
    private var lastModified = 0L

    // Skip the stack walk during GeneratorTarget initialization because registerTemplate tracks the source files.
    override fun getSourceFileName(): String? = null
    override fun sourceLastModified(modulePath: String) = lastModified

    internal fun registerTemplate(root: String, fileName: String) {
        lastModified = maxOf(lastModified, getLastModified(root, fileName))
    }

    var extends: NativeClass? = null

    /** Native symbol prefix used by the FFM binding, without affecting public wrapper names. */
    var ffmPrefix: String = prefixMethod

    private val constantBlocks = ArrayList<ConstantBlock<*>>()

    private val _functions = LinkedHashMap<String, Func>()
    val functions: Sequence<Func>
        get() = _functions.values.asSequence()

    // same as above + array overloads
    private val genFunctions: MutableList<Func> by lazy(LazyThreadSafetyMode.NONE) {
        ArrayList(_functions.values)
    }

    private val customMethods = ArrayList<String>()

    internal val hasBody
        get() = binding is SimpleBinding || constantBlocks.isNotEmpty() || hasNativeFunctions || customMethods.isNotEmpty()

    val hasNativeFunctions
        get() = _functions.isNotEmpty()

    val link get() = "{@link ${this.className} ${this.templateName}}"

    override fun processDocumentation(documentation: String, forcePackage: Boolean): String {
        return processDocumentation(documentation, prefixConstant, prefixMethod, forcePackage = forcePackage)
    }

    private val constantLinks: Map<String, String> by lazy(LazyThreadSafetyMode.NONE) {
        val map = HashMap<String, String>()

        constantBlocks
            .forEach { block ->
                block.constants.forEach {
                    map[it.name] = block.getClassLink(it.name)
                }
            }

        functions
            .filter { it has macro }
            .forEach {
                map[it.name] = "$className#${it.name}"
            }

        map
    }

    override fun getFieldLink(field: String): String? = constantLinks[field]
    override fun getMethodLink(method: String): String? = _functions[method].let {
        if (it == null)
            null
        else
            "$className#${it.name}()"
    }

    internal val byValueStructs: Sequence<StructType>
        get() = genFunctions.asSequence().filter { it.hasFFM }.flatMap { function ->
            sequenceOf(function.returns.nativeType) + function.getNativeParams().map { it.nativeType }
        }.filterIsInstance<StructType>()

    private fun registerLink(
        name: String,
        link: String,
        registry: MutableMap<String, String>,
        duplicate: MutableSet<String>
    ) {
        val prev = registry[name]
        when {
            prev == null               -> registry[name] = link
            link.length < prev.length  -> { // Short link == shorter class == usually core API
                registry[name] = link
                duplicate.remove(name) // sometimes there are more than 2 definitions of the same symbol
            }
            link.length == prev.length -> duplicate.add(name)
        }
    }

    internal fun registerLinks(
        tokens: MutableMap<String, String>,
        duplicateTokens: MutableSet<String>,
        functions: MutableMap<String, String>,
        duplicateFunctions: MutableSet<String>
    ) {
        constantBlocks.forEach { block ->
            block.constants.forEach {
                registerLink(it.name, block.getClassLink(it.name), tokens, duplicateTokens)
            }
        }

        this.functions.asSequence().filter { !it.has<Reuse>() }.forEach {
            if (it has macro)
                registerLink(it.simpleName, "$className#${it.name}", tokens, duplicateTokens)
            else
                registerLink(it.simpleName, "$className#${it.name}()", functions, duplicateFunctions)
        }
    }

    override fun JavaWriter.generateJava() {
        val hasFunctions = _functions.isNotEmpty()
        val isOpen = access === Access.PUBLIC && (hasFunctions || extends != null)
        print("${access.modifier}${if (isOpen) "" else "final "}class $className")
        extends.let {
            if (it != null)
                print(" extends ${it.className}")
        }
        println(" {")

        if (className == module.binderConfigOwner) {
            // Reading the shared configuration must not initialize this class or load its library.
            println("""
    static final class LazyInit {
        static final FFMConfig BINDER_CONFIG = ffmConfigBuilder(MethodHandles.lookup()).build();
    }""", INVOKE, FFM, FFM_METHODS)
        }

        if (hasFunctions && (binding == null || functions.any(Func::hasCustomJNI)) && (module.library != null || binding !is SimpleBinding)) {
            val library = module.library?.expression
            when {
                library == null -> println("\n${t}static { Library.initialize(); }", SYSTEM)
                '\n' in library -> println("\n${t}static {\n$t$t${library.trim()}\n$t}")
                else -> println("\n${t}static { $library }")
            }
        }
        if (binding is SimpleBinding) {
            binding.generateFunctionSetup(this, this@NativeClass)
        } else {
            generateFFMBinding(this@NativeClass)
        }

        constantBlocks.forEach {
            it.generate(this)
        }

        if (hasFunctions || binding is SimpleBinding) {
            printCustomMethods(static = true)

            // This allows binding classes to be "statically" extended. Not a good practice, but usable with static imports.
            println("""
    ${if (isOpen) "protected" else "private"} $className() {
        throw new UnsupportedOperationException();
    }""")
        } else {
            println("\n$t${if (isOpen) "protected" else "private"} $className() {}")
        }

        genFunctions.forEach { func ->
            println("\n$t// --- [ ${func.name} ] ---")
            try {
                func.generateMethods(this)
            } catch (e: Exception) {
                throw RuntimeException("Uncaught exception while generating method: $className.${func.simpleName}", e)
            }
        }

        printCustomMethods(static = false)

        print("\n}")
    }

    override val skipNative get() = functions.none { (it.hasCustomJNI || it.hasNativeShim) && !it.has<Reuse>() }

    override fun PrintWriter.generateNative() {
        print(HEADER)
        preamble.printNative(this)

        if (binding != null && binding !is NativeBinding) {
            // Generate typedefs for casting the function pointers
            println()
            functions
                .filter { it.hasCustomJNI && !it.has<Reuse>() }
                .forEach {
                    it.generateFunctionDefinition(this)
                }
        }

        val nativeFunctions = genFunctions.filter { (it.hasCustomJNI || it.hasNativeShim) && !it.has<Reuse>() }

        nativeFunctions.forEach {
            it.generateNativeAdapter(this)
        }

        println("\nEXTERN_C_ENTER")
        if (binding is NativeBinding) {
            // Unlike JNI functions, native exports are not preceded by a blank line
            println()
        }

        nativeFunctions.forEach {
            it.generateFunction(this)
        }

        println("\nEXTERN_C_EXIT")
    }

    internal fun nativeDirectivesWarning() {
        if (preamble.hasNativeDirectives)
            println("${t}Unnecessary native directives in: ${module.packageKotlin}.$templateName")
    }

    // DSL extensions

    /** May be used to split init methods that end up too large to be compilable to a single class. */
    fun split(init: (NativeClass.() -> Unit)) {
        this.init()
    }

    operator fun <T : Any> ConstantType<T>.invoke(vararg constants: Constant<T>, access: Access = Access.PUBLIC): ConstantBlock<T> {
        val block = ConstantBlock(this@NativeClass, access, this, *constants)
        constantBlocks.add(block)
        return block
    }

    /**
     * Declares enum values and updates the enum's inferred integer representation. Bare names declare implicit values, starting at decimal zero in each block.
     *
     * Explicit entries accept Int and Long values or string expressions declared with rangeTo. Other entries and value types are rejected.
     * Decimal and hexadecimal literals contribute to inference. Other string expressions are emitted unchanged and leave the running value unchanged.
     * Specify an explicit underlying enum type when the representation cannot be inferred from numeric values.
     */
    fun EnumType.values(vararg constants: Any, access: Access = Access.PUBLIC): ConstantBlock<EnumValue> =
        EnumConstantType(this).let { it(*it.resolve(constants), access = access) }

    /** Keeps explicit underlying type declarations available in this DSL scope instead of matching the vararg Any overload. */
    fun String.enum(type: IntegerType) = EnumType(this, type)

    /** Declares an enum and its values inline. */
    fun String.enum(vararg constants: Any, access: Access = Access.PUBLIC): ConstantBlock<EnumValue> =
        enum.values(*constants, access = access)

    /** Adds a new constant. */
    operator fun <T : Any> String.rangeTo(value: T) = Constant(this, value)

    operator fun String.rangeTo(expression: JavaExpr): Constant<Nothing> = JavaConstant(this, expression)

    operator fun String.rangeTo(expression: String): Constant<Nothing> = ConstantExpression(this, expression, false)

    /** Adds a new String constant whose value is an expression. */
    infix fun String.expr(expression: String): Constant<String> = ConstantExpression(this, expression, true)

    operator fun DataType.invoke(name: String) =
        Parameter(this, name)

    operator fun VoidType.invoke() = VOID_ARGS
    operator fun VoidType.invoke(
        className: String,
        vararg signature: Parameter,
        nativeType: String = ANONYMOUS,
        init: (CallbackFunction.() -> Unit)? = null
    ) = createCallback(this, nativeType, className, init, *signature)

    operator fun DataType.invoke(
        className: String,
        vararg signature: Parameter,
        nativeType: String = ANONYMOUS,
        init: (CallbackFunction.() -> Unit)? = null
    ) = createCallback(this, nativeType, className, init, *signature)

    private fun createCallback(
        returns: NativeType,
        nativeType: String,
        className: String,
        init: (CallbackFunction.() -> Unit)?,
        vararg signature: Parameter
    ): FunctionType {
        val callback = CallbackFunction(this@NativeClass.module, className, nativeType, returns, *(
            if (signature.size == 1 && signature[0].nativeType === void) {
                emptyArray()
            } else {
                signature
            }
        ))
        if (init != null)
            callback.init()
        Generator.register(callback)
        return FunctionType(callback)
    }

    fun AutoSize(reference: String, vararg dependent: String, factor: AutoSizeFactor? = null) =
        org.lwjgl.generator.AutoSize(reference, *dependent, factor = factor)

    /** Marks the parameter to be replaced with .remaining() on the buffer parameter specified by reference. */
    fun AutoSize(div: Int, reference: String, vararg dependent: String) =
        when {
            div < 1                    -> throw IllegalArgumentException()
            div == 1                   -> AutoSize(reference, *dependent)
            Integer.bitCount(div) == 1 -> AutoSizeShr(Integer.numberOfTrailingZeros(div).toString(), reference, *dependent)
            else                       -> AutoSizeDiv(div.toString(), reference, dependent = dependent)
        }

    fun AutoSizeDiv(expression: String, reference: String, vararg dependent: String) =
        AutoSize(reference, *dependent, factor = AutoSizeFactor.div(expression))

    fun AutoSizeMul(expression: String, reference: String, vararg dependent: String) =
        AutoSize(reference, *dependent, factor = AutoSizeFactor.mul(expression))

    fun AutoSizeShr(expression: String, reference: String, vararg dependent: String) =
        AutoSize(reference, *dependent, factor = AutoSizeFactor.shr(expression))

    fun AutoSizeShl(expression: String, reference: String, vararg dependent: String) =
        AutoSize(reference, *dependent, factor = AutoSizeFactor.shl(expression))

    /** Marks a pointer parameter as nullable. */
    val nullable get() = org.lwjgl.generator.nullable

    operator fun VoidType.invoke(
        name: String,
        vararg parameters: Parameter,
        noPrefix: Boolean = false
    ) = createFunction(ReturnValue(this), name, noPrefix, *parameters)

    operator fun DataType.invoke(
        name: String,
        vararg parameters: Parameter,
        noPrefix: Boolean = false
    ) = createFunction(ReturnValue(this), name, noPrefix, *parameters)

    private fun createFunction(
        returns: ReturnValue,
        name: String,
        noPrefix: Boolean,
        vararg parameters: Parameter
    ): Func {
        val params = if (parameters.size == 1 && parameters[0].nativeType === void) {
            emptyArray()
        } else {
            parameters
        }
        val overload = name.indexOf('@').let { if (it == -1) name else name.substring(0, it) }
        return addFunction(name, Func(
            returns = returns,
            simpleName = if (noPrefix || (overload[0].isJavaIdentifierStart() && !JAVA_KEYWORDS.contains(overload))) overload else "$prefixMethod$overload",
            name = if (noPrefix) overload else "$prefixMethod$overload",
            nativeClass = this@NativeClass,
            parameters = params
        ))
    }

    fun addFunction(name: String, func: Func): Func {
        require(_functions.put(name, func) == null) {
            "The $name function is already defined in ${this@NativeClass.className}."
        }

        return func
    }

    fun customMethod(method: String) {
        customMethods.add(method.trim())
    }

    private fun PrintWriter.printCustomMethods(static: Boolean) {
        customMethods
            .filter { it.startsWith("static {") == static }
            .forEach {
                println("\n$t$it")
            }
    }

    operator fun NativeClass.get(functionName: String) = _functions[functionName] ?: throw IllegalArgumentException("Referenced function does not exist: $templateName.$functionName")

    fun reuse(nativeClass: NativeClass, functionName: String) : Func {
        val reference = nativeClass[functionName]

        val func = Reuse(nativeClass)..Func(
            returns = reference.returns,
            simpleName = reference.simpleName,
            name = reference.name,
            nativeClass = this,
            parameters = reference.parameters
        ).copyModifiers(reference)

        this._functions[functionName] = func
        return func
    }

    operator fun Func.get(paramName: String): Parameter = getParam(paramName).let {
        if (it === EXPLICIT_FUNCTION_ADDRESS || it === JNI_ENV)
            it
        else
            it.copy()
    }

    fun getCapabilityJavadoc(): String {
        return "When true, {@code $templateName} is supported.".toJavaDoc()
    }

}

// DSL extensions

fun String.nativeClass(
    module: Module,
    templateName: String = this,
    nativeSubPath: String = "",
    prefix: String = "",
    prefixMethod: String = prefix.lowercase(),
    prefixConstant: String = if (prefix.isEmpty() || prefix.endsWith('_')) prefix else "${prefix}_",
    prefixTemplate: String = prefix,
    postfix: String = "",
    binding: APIBinding? = null,
    init: (NativeClass.() -> Unit)? = null
): NativeClass {
    val ext = NativeClass(module, this, nativeSubPath, templateName, prefix, prefixMethod, prefixConstant, prefixTemplate, postfix, binding)
    if (init != null)
        ext.init()

    binding?.addClass(ext)

    return ext
}

// These checks are embedded in handwritten method bodies.
private fun JavaWriter.renderFunctionCheck(check: JavaExpr) = withIndent(t + t) { render(check) }

/** Resolve each slot and its matching symbol from the same ordered functions. */
private fun functionCheck(functions: List<Func>, provider: String, index: (Func) -> String): JavaExpr {
    val indices = JavaExpr.ArrayInit(JavaType("int"), functions.map(index))
    val names = functions.map { "\"${it.name}\"" }
    return CHECKS.call("checkFunctions", JavaExpr.Ref(provider), JavaExpr.Ref("caps"), indices, trailingArgs = names)
}

private fun JavaExpr.reportMissing(api: String, capability: String) =
    binary("||", CHECKS.call("reportMissing", stringLiteral(api), stringLiteral(capability)))

fun JavaWriter.printFunctionCheck(
    nativeClass: NativeClass,
    api: String,
    capability: String,
    commands: Map<String, Int>,
    dependencies: Map<String, Int>,
    dependency: (Func) -> String,
    include: (Func) -> Boolean
) {
    val functions = nativeClass.functions.filter(include).toList()
    val check = functionCheck(functions, "provider") { func ->
        val index = commands.getValue(func.name)
        if (func.has<DependsOn>()) "flag${dependencies.getValue(dependency(func))} + $index" else index.toString()
    }
    renderFunctionCheck(check.reportMissing(api, capability))
}
