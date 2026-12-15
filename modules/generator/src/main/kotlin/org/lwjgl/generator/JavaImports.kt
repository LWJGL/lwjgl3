/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 */
package org.lwjgl.generator

import org.lwjgl.generator.JavaImport.*
import java.io.*

/** Dependencies of Java code emitted by the generator. Binding-specific imports still use javaImport. */
enum class JavaImport(internal val path: String) {
    NULLABLE("org.jspecify.annotations.*"),
    FOREIGN("java.lang.foreign.*"),
    INVOKE("java.lang.invoke.*"),
    NIO("java.nio.*"),
    UTIL("java.util.*"),
    INT_FUNCTION("java.util.function.IntFunction"),
    LWJGL("org.lwjgl.*"),
    SYSTEM("org.lwjgl.system.*"),
    SYSTEM_STRUCT("org.lwjgl.system.Struct"),
    FFM("org.lwjgl.system.ffm.*"),
    API_UTIL("static org.lwjgl.system.APIUtil.*"),
    CHECKS("static org.lwjgl.system.Checks.*"),
    STACK("static org.lwjgl.system.MemoryStack.*"),
    MEMORY("static org.lwjgl.system.MemoryUtil.*"),
    POINTER("static org.lwjgl.system.Pointer.*"),
    FFM_METHODS("static org.lwjgl.system.ffm.FFM.*")
}

internal fun javaTypeImport(name: String): JavaImport? = when (name.substringBefore('[').removeSuffix("...")) {
    "ByteBuffer", "CharBuffer", "ShortBuffer", "IntBuffer", "LongBuffer", "FloatBuffer", "DoubleBuffer", "Buffer" -> NIO
    "MemorySegment", "SegmentAllocator" -> FOREIGN
    "PointerBuffer", "CLongBuffer" -> LWJGL
    else -> null
}

/** Merge dependencies of the rendered IR and handwritten Java before resolving overlapping imports. */
internal fun PrintWriter.printImports(packageName: String, used: Set<JavaImport>, explicit: Set<String>) {
    val paths = used.mapTo(HashSet(explicit)) { it.path }
    if (SYSTEM_STRUCT in used) paths.add(SYSTEM.path)
    paths.remove("$packageName.*")

    // Both packages define Struct. Only disambiguate when the wildcard imports collide.
    if (SYSTEM_STRUCT in used && (SYSTEM.path !in paths || FFM.path !in paths)) paths.remove(SYSTEM_STRUCT.path)
    // MemoryStack inherits the Pointer constants.
    if (STACK.path in paths) paths.remove(POINTER.path)

    val (static, regular) = paths.partition { it.startsWith("static ") }
    val (annotations, types) = regular.partition { it.startsWith("org.jspecify.") }
    val (jdk, other) = types.partition { it.startsWith("java.") }
    for (group in listOf(annotations, jdk, other, static)) {
        if (group.isEmpty()) continue
        for (path in group.sorted()) println("import $path;")
        println()
    }
}
