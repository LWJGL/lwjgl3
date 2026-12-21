/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 */
package org.lwjgl;

import org.apache.tools.ant.*;

import java.io.*;
import java.nio.file.*;
import java.util.*;

import static java.lang.String.*;

public class BindingConfig extends Task {

    private boolean isTrue(String name) {
        return "true".equals(getProject().getProperty(name));
    }

    private boolean isFalse(String name) {
        return "false".equals(getProject().getProperty(name));
    }

    @Override public void execute() {
        if (isTrue("binding.nanovg")) {
            if (isFalse("binding.stb") || !(
                isTrue("binding.bgfx") ||
                isTrue("binding.opengl") ||
                isTrue("binding.opengles"))
            ) {
                throw new BuildException("The nanovg module depends on the stb and one of bgfx/OpenGL/OpenGL ES modules.");
            }
        }

        var LWJGL = getProject();

        var modules = new ArrayList<String>(64);
        modules.add("core");

        var bindings = new ArrayList<String>(64);
        bindings.add("-Dbinding.DISABLE_CHECKS=" + LWJGL.getProperty("binding.DISABLE_CHECKS"));

        for (var p : LWJGL.getProperties().entrySet()) {
            var name = p.getKey();
            if (name.startsWith("binding.") && "true".equals(p.getValue()) && !name.equals("binding.DISABLE_CHECKS") && !name.equals("binding.core")) {
                modules.add(name.substring(8));
                bindings.add("-D" + name + "=true");
            }
        }

        modules.sort(null);

        LWJGL.setProperty("binding.core", "true");
        LWJGL.setProperty("generator.bindings", join(" ", bindings));
        LWJGL.setProperty("module.list", join(",", modules));

        var output     = LWJGL.getProperty("bin.lwjgl").replace(File.separatorChar, '/');
        var testOutput = LWJGL.getProperty("bin.test").replace(File.separatorChar, '/');

        var names         = new ArrayList<String>(modules.size());
        var testArgs      = new ArrayList<String>();
        var testClasspath = new StringJoiner(File.pathSeparator);

        var classes   = new ArrayList<String>(modules.size() + 1);
        var templates = new ArrayList<String>(modules.size());
        var sources   = new ArrayList<String>(modules.size() * 2);

        classes.add("bin/libs/java/jspecify.jar");

        var corePatch = LWJGL.getProperty("core.java27") == null
            ? ""
            : output + "/core/META-INF/versions/27";

        LWJGL.setProperty("module.core.patch", corePatch.isEmpty() ? "" : "--patch-module org.lwjgl=" + corePatch);

        modules.forEach(it -> {
            var name = "core".equals(it) ? "org.lwjgl" : "org.lwjgl." + it;

            names.add(name);

            LWJGL.setProperty("module." + it + ".name", name);
            LWJGL.setProperty("module." + it + ".path", name.replace('.', '/'));

            classes.add(output + "/" + it);

            var src = "modules/lwjgl/" + it + "/src";
            if (Files.isDirectory(Path.of(src, "test/java"))) {
                var patch = testOutput + "/" + it;
                testClasspath.add(patch);

                if (it.equals("core") && !corePatch.isEmpty()) {
                    patch += File.pathSeparator + corePatch;
                }

                testArgs.add("--patch-module " + name + "=" + patch);
                testArgs.add("--add-reads " + name + "=org.testng");
            }

            templates.add(src + "/templates/kotlin");

            sources.add(src + "/generated/java/org/**/*.java");
            sources.add(src + "/main/java/org/**/*.java");
        });

        // Limit TestNG package scans to tests. The IDE classpath may also contain classes for a newer JDK.
        testArgs.add("-Dtestng.test.classpath=" + testClasspath);

        // These suites have private TestNG configuration methods.
        if (isTrue("binding.opencl")) {
            testArgs.add("--add-opens org.lwjgl.opencl/org.lwjgl.opencl=org.testng");
        }

        if (isTrue("binding.yoga")) {
            testArgs.add("--add-opens org.lwjgl.yoga/org.lwjgl.util.yoga=org.testng");
        }

        LWJGL.setProperty("module.names", join(",", names));
        LWJGL.setProperty("module.test.args", join("\n", testArgs));
        LWJGL.setProperty("modulepath", join(File.pathSeparator, classes));

        if (!corePatch.isEmpty()) {
            classes.addFirst(corePatch);
        }
        LWJGL.setProperty("module.classpath", join(File.pathSeparator, classes));

        LWJGL.setProperty("module.templatepath", join(" ", templates));
        LWJGL.setProperty("module.javadocfiles", join(",", sources));
    }

}
