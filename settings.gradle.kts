/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 */
rootProject.name = "Root"

// Only named Java modules are published. Core also packages the JDK 27 and GraalVM sources.
file("modules/lwjgl")
    .listFiles { file -> file.resolve("src/main/java/module-info.java").isFile }
    .sortedBy { it.name }
    .forEach { include(":modules:lwjgl:${it.name}") }
