/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 */
package org.lwjgl.generator

import org.lwjgl.generator.JavaExpr.*
import org.lwjgl.generator.JavaImport.*
import java.io.*

private fun expect(source: String, vararg imports: JavaImport, generate: JavaWriter.() -> Unit) {
    val writer = StringWriter()
    val output = JavaWriter(writer)
    output.use(generate)
    val used = output.imports
    val actual = writer.toString().replace("\r\n", "\n").trimEnd()
    check(source == actual) { "Expected:\n$source\nGenerated:\n$actual" }
    check(used == imports.toSet()) { "Expected ${imports.toList()}, got $used" }
}

private fun importBlock(packageName: String, used: Set<JavaImport>, vararg explicit: String): String {
    val output = StringWriter()
    PrintWriter(output).use { it.printImports(packageName, used, explicit.toSet()) }
    return output.toString().replace("\r\n", "\n")
}

private fun imports() {
    // Resolve collisions and duplicates across both rendered references and explicit template imports.
    val block = importBlock("example", setOf(SYSTEM_STRUCT, NULLABLE, POINTER, NIO),
        "org.lwjgl.system.ffm.*", "java.nio.*", "java.io.PrintStream", "static org.lwjgl.system.MemoryStack.*")
    check(block == """import org.jspecify.annotations.*;

import java.io.PrintStream;
import java.nio.*;

import org.lwjgl.system.*;
import org.lwjgl.system.Struct;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.MemoryStack.*;

""") { block }
    check(importBlock("org.lwjgl.system", setOf(SYSTEM_STRUCT, SYSTEM, FFM)) == "import org.lwjgl.system.ffm.*;\n\n")
    check(importBlock("example", setOf(SYSTEM_STRUCT)) == "import org.lwjgl.system.*;\n\n")
    check(importBlock("example", emptySet()) == "")
}

private fun writerIsolation() {
    expect("stackGet()", STACK, MEMORY) {
        render(STACK.call("stackGet"))
        JavaWriter(StringWriter(), this.imports).use { it.render(nullPointer) }
        JavaWriter(StringWriter()).use { it.render(CHECKS.symbol("DEBUG")) }
    }
}

private fun pointerArrays() {
    val data = PointerArray(int.p, "buffer")..Parameter(int.const.p.p, "buffers")
    expect("    void put(ByteBuffer[] buffers, ByteBuffer... buffers2);", NIO) {
        val array = PointerArrayTransform.ARRAY.declare(data).single()
        val varargs = PointerArrayTransform.VARARG.declare(data).single().copy(name = "buffers2")
        render(JavaMethod("put", JavaType("void"), listOf(array, varargs)))
    }
    expect("1") { render(PointerArrayTransform.SINGLE.elementCount(data)) }
    expect("buffers.length") { render(PointerArrayTransform.ARRAY.elementCount(data)) }
    expect("    void put() {\n        var buffersAddress = apiArray(stack, buffers);\n    }", API_UTIL) {
        val setup = CallSetup()
        PointerArrayTransform.ARRAY.setup(data, setup)
        render(JavaMethod("put", JavaType("void"), emptyList(), body = setup.stack))
    }
}

private fun delegates() {
    // Transforming a method into a delegate discards its old body and dependencies.
    val vector = VectorValueTransform(PointerMapping.DATA_INT, "int", "v", 2)
    val params = vector.declare(Parameter(int.p, "values"))
    val original = JavaMethod("set", JavaType("void"), params, "static ", buildList {
        exec(CHECKS.call("check", nullPointer))
    })
    expect("    static void set(int v0, int v1) {\n        Other.set(v0, v1);\n    }") {
        render(original.delegate("Other.set"))
    }

    expect("    static void set(int v1) {\n        set(memGetInt(ptr), v1);\n    }", MEMORY) {
        render(original.withDefault("v0", MEMORY.call("memGetInt", Ref("ptr"))))
    }
}

private fun returnConversion() {
    val decode = StringReturnTransform(CharMapping.UTF8, nullable = true)
    expect("    @Nullable String read() {\n        return memUTF8Safe(__result, (int)size.get(0));\n    }", NULLABLE, MEMORY) {
        val body = buildList { decode.emit(this, Ref("size").call("get", zero).cast("int")) }
        render(JavaMethod("read", JavaType("String", nullable = true), emptyList(), body = body))
    }
}

private fun annotations() {
    expect("    public static @Nullable Handle get(ByteBuffer data);", NULLABLE, NIO) {
        val result = JavaType("Handle", nullable = true, nativeType = "Handle".opaque)
        render(JavaMethod("get", result, listOf(JavaParameter("ByteBuffer", "data")), "public static "))
    }

    expect("""    @FFMPointer @NativeType("handle_t") long invoke(@FFMPointer @NativeType("handle_t") long value);""", FFM, SYSTEM) {
        val handle = JavaType("long", nativeType = "handle_t".opaque, ffmAnnotations = "@FFMPointer ")
        render(JavaMethod("invoke", handle, listOf(JavaParameter(handle, "value"))))
    }

    expect("""    @NativeType("item_t *") Item.@Nullable Buffer read(
        @NativeType("data_t") ByteBuffer @Nullable [] data,
        @NativeType("data_t") ByteBuffer @Nullable ... rest
    );""", SYSTEM, NULLABLE, NIO) {
        val result = JavaType("Item.Buffer", nullable = true, nativeType = "item_t *".opaque)
        val array = JavaType("ByteBuffer[]", nullable = true, nativeType = "data_t".opaque)
        val params = listOf(JavaParameter(array, "data"), JavaParameter(array.copy(name = "ByteBuffer..."), "rest"))
        render(JavaMethod("read", result, params), multiline = true)
    }

    expect("""    public Handle next(@Nullable @NativeType("handle_t") Handle value) { nnext(address(), value); return this; }""", NULLABLE, SYSTEM) {
        val next = JavaType("Handle", nullable = true, nativeType = "handle_t".opaque)
        val param = JavaParameter(next, "value")
        val body = buildList {
            exec(Call("nnext", listOf(Call("address", emptyList()), param.ref)))
            returns(Ref("this"))
        }
        render(JavaMethod("next", JavaType("Handle"), listOf(param), "public ", body), accessor = true)
    }
}

private fun structAccessors() {
    fun Struct.source(): String {
        val source = StringWriter()
        PrintWriter(source).use { it.generateJavaFile(CharArrayWriter()) }
        return source.toString().replace("\r\n", "\n")
    }

    // Omit setup lambdas so struct() leaves both fixtures unregistered.
    val example = struct(Module.CORE, "Example")
    val java = with(example.definition) {
        val handle = WrappedPointerType("Handle")
        int("id")
        nullable..handle("handle")
        source()
    }
    check("public int id() { return nid(address()); }" in java)
    check("public Example handle(@Nullable Handle value)" in java)
    check("""public Example set(
        int id,
        @Nullable Handle handle
    ) {
        id(id);
        handle(handle);
        return this;
    }""" in java)
    check("{@link #handle() handle}" in java)

    with(struct(Module.CORE, "Container").definition) {
        Unsafe..example.p("items")
        check("{@link #items(int) items}" in source())
    }

    expect("""    void store() {
        put();
        if (present) {
            update();
        }
    }""") {
        val body = buildList {
            exec(Call("put", emptyList()))
            ifThen(Ref("present"), Call("update", emptyList()))
        }
        render(JavaMethod("store", JavaType("void"), emptyList(), body = body), accessor = true)
    }
}

private fun precedence() {
    val a = Ref("a")
    val b = Ref("b")
    expect("(a + b) * (a - (b - 1))") {
        render(a.binary("+", b).binary("*", a.binary("-", b.binary("-", one))))
    }
    expect("((Buffer)(ok ? a : b)).remaining()", NIO) {
        render(Conditional(Ref("ok"), a, b).cast("Buffer").call("remaining"))
    }
}

private fun templates() {
    val arg = Regex.fromLiteral("ARG")
    val empty = "empty()".substitute(arg) { MEMORY.call("memAddress", Ref("a")) }
    check(empty is Raw)
    expect("empty().size()") { render(empty.call("size")) }
    expect("check(NULL, NULL)", CHECKS, MEMORY) {
        render(CHECKS.call("check", "ARG, ARG".substitute(arg) { nullPointer }))
    }
    expect("2 * (width + 1) * height / divisor", MEMORY) {
        val fields = mapOf("w" to Ref("width").binary("+", one), "h" to MEMORY.symbol("height"))
        render("2 * w * h / divisor".substitute(Regex("[a-z]+")) { fields[it] })
    }
    val width = "ARG + 1".substitute(arg) { Ref("width") }
    val height = "ARG - 1".substitute(arg) { Ref("height") }
    expect("(width + 1) * (height - 1)") { render(width.binary("*", height)) }
    expect("2 * (a+b)") { render("2 * ARG".substitute(arg) { Raw("a+b") }) }
    val length = Ref("length").cast("int")
    check("ARG".substitute(arg) { length } === length)
    expect("(int)length * 1") { render("ARG".substitute(arg) { length }.binary("*", one)) }
    val factor = AutoSizeFactor.custom { "$it / scale" to "$it * scale" }
    expect("(size << 2) / scale") { render(factor.scale(Ref("size").binary("<<", intLiteral(2)))) }
    expect("(int)(size / scale)") { render(factor.scale(Ref("size")).cast("int")) }
}

private fun rawExpressions() {
    expect("a+b", SYSTEM) { render(Raw("a+b", SYSTEM)) }
    expect("(a+b) << 1") { render(Raw("a+b").binary("<<", one)) }
    expect("4 * (a+b)") { render(intLiteral(4).binary("*", Raw("a+b"))) }
    expect("value < (limit & mask)") { render(Ref("value").binary("<", Raw("limit & mask"))) }
    expect("((Handle)value).address()") { render(Raw("(Handle)value").call("address")) }
    expect("(int)(size + 1)") { render(Raw("size + 1").cast("int")) }
    expect("value.remaining() * Item.SIZEOF") { render(Raw("value.remaining()").binary("*", Raw("Item.SIZEOF"))) }
    expect("a - (n << 2)") { render(Ref("a").binary("-", Ref("n").binary("<<", intLiteral(2)))) }
    expect("(1 << 2) * 4") { render(one.binary("<<", intLiteral(2)).binary("*", intLiteral(4))) }
}

private fun typeImports() {
    expect("    void f() {\n        ByteBuffer[][] data = (ByteBuffer[][])value;\n    }", NIO) {
        val body = buildList { local("data", Ref("value").cast("ByteBuffer[][]"), "ByteBuffer[][]") }
        render(JavaMethod("f", JavaType("void"), emptyList(), body = body))
    }
    expect("    void f(org.example.ByteBuffer... data);") {
        render(JavaMethod("f", JavaType("void"), listOf(JavaParameter("org.example.ByteBuffer...", "data"))))
    }
}

private fun byteShifts() {
    val data = Parameter(int.p, "data")
    val size = AutoSize("data")..Parameter(int, "size")
    val scaled = AutoSize("data", factor = AutoSizeFactor.shr("1"))..Parameter(int, "size")
    expect("data.remaining()") { render(AutoSizeTransform(data, false).argument(size)) }
    expect("data.remaining() << 1") { render(AutoSizeTransform(data, false, PointerMapping.DATA_INT).argument(scaled)) }
    expect("data.remaining() << POINTER_SHIFT", POINTER) {
        render(AutoSizeTransform(data, false, PointerMapping.DATA_POINTER).argument(size))
    }
}

private fun nestedLayout() {
    expect("load(new int[] {})") {
        render(Call("load", listOf(ArrayInit(JavaType("int"), emptyList()))))
    }

    val indices = ArrayInit(JavaType("int"), listOf("0", "1"))
    val longName = "a".repeat(136)
    val names = listOf(longName, "first", "second")
    expect("""    void load() {
        if (enabled) {
            load(new int[] {
                0, 1
            },
                $longName, first,
                second
            );
        }
    }""") {
        val body = buildList { ifThen(Ref("enabled"), Call("load", listOf(indices), trailingArgs = names)) }
        render(JavaMethod("load", JavaType("void"), emptyList(), body = body))
    }
    expect("""    void run() {
        try {
            if (ok) {
                use();
            }
        } finally {
            free();
        }
    }""") {
        val work = JavaStatement.Verbatim("    if (ok) {\n        use();\n    }")
        val cleanup = JavaStatement.Verbatim("free();")
        val body = listOf(JavaStatement.Try(listOf(work), listOf(cleanup)))
        render(JavaMethod("run", JavaType("void"), emptyList(), body = body))
    }

    expect("""        void validate() {
            if (required) {
                check(value);
            } else {
                if (missing) {
                    stop();
                }
            }
        }""") {
        val body = buildList {
            ifThenElse(Ref("required"),
                then = { exec(Call("check", listOf(Ref("value")))) },
                otherwise = { ifThen(Ref("missing")) { exec(Call("stop", emptyList())) } }
            )
        }
        render(JavaMethod("validate", JavaType("void"), emptyList(), body = body), indent = t + t)
    }

    // The second name reaches column 160 only inside the conditional.
    expect("""    void wrap() {
        if (enabled) {
            load(
                $longName,
                second
            );
        }
        load(
            $longName, second
        );
    }
load(
    $longName, second
)""") {
        val load = Call("load", emptyList(), trailingArgs = listOf(longName, "second"))
        val body = buildList {
            ifThen(Ref("enabled"), load)
            exec(load)
        }
        render(JavaMethod("wrap", JavaType("void"), emptyList(), body = body))
        render(load)
    }
}

private fun memberDefaults() {
    val link = Expression("Flags#ENABLED")
    check(link.value === link.value)
    expect("Flags.ENABLED") { render(link.memberValue(Module.CORE)) }
    expect("Flags#ENABLED") { render(link.value) }
    expect("lookup('#')", SYSTEM) { render(Expression(Raw("lookup('#')", SYSTEM)).memberValue(Module.CORE)) }
    check(Expression("#ENABLED").token == "#ENABLED")
}

private fun cleanupResult() {
    val code = Code(javaFinally = statement("free($RESULT);", ApplyTo.ALTERNATIVE))
    check(code.getStatements(code.javaFinally, alternative = false).isEmpty())
    check(code.getStatements(code.javaFinally, alternative = true).single().usesResult)
    check(statement("$RESULT.close();").single().usesResult)
    check(!statement("free(__resultBuffer, saved__result, __result2);").single().usesResult)
    check(!statement("free(\$__result, __result\$, π__result);").single().usesResult)
}

fun main() {
    imports()
    writerIsolation()
    pointerArrays()
    delegates()
    returnConversion()
    annotations()
    structAccessors()
    precedence()
    templates()
    rawExpressions()
    typeImports()
    byteShifts()
    nestedLayout()
    memberDefaults()
    cleanupResult()
}
