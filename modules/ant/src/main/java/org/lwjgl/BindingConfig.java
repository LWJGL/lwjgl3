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
            if (name.startsWith("binding.") && "true".equals(p.getValue())) {
                modules.add(name.substring(8));
                bindings.add("-D" + name + "=true");
            }
        }

        LWJGL.setProperty("binding.core", "true");
        LWJGL.setProperty("generator.bindings", join(" ", bindings));
        LWJGL.setProperty("module.list", join(",", modules));

        var classes   = new ArrayList<String>(modules.size() + 1);
        var templates = new ArrayList<String>(modules.size());
        var sources   = new ArrayList<String>(modules.size() * 2);

        classes.add("bin/libs/java/jspecify.jar");
        if (LWJGL.getProperty("core.java27") != null) {
            classes.add("bin/classes/lwjgl/core/META-INF/versions/27");
        }

        modules.forEach(it -> {
            LWJGL.setProperty("module." + it + ".path", "core".equals(it) ? "org/lwjgl" : "org/lwjgl/" + it);

            classes.add("bin/classes/lwjgl/" + it);

            var src = "modules/lwjgl/" + it + "/src";

            templates.add(src + "/templates/kotlin");
            sources.add(src + "/generated/java");
            if (Files.isDirectory(Paths.get(src + "/main/java"))) {
                sources.add(src + "/main/java");
            }
        });

        LWJGL.setProperty("module.classpath", join(File.pathSeparator, classes));
        LWJGL.setProperty("module.templatepath", join(" ", templates));
        LWJGL.setProperty("module.sourcepath", join(File.pathSeparator, sources));
        LWJGL.setProperty("module.javadocsourcepath", String.join(File.pathSeparator, sources));
    }

}
