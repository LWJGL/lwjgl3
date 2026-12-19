/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 */
package org.lwjgl;

import org.apache.tools.ant.*;

import java.io.*;
import java.nio.file.*;
import java.util.regex.*;

/** Selects the module descriptor for each enabled binding and the samples. */
public class ModuleSources extends Task {

    // A static dependency is optional at run time, but javac needs it at compile time.
    private static final Pattern REQUIRES = Pattern.compile("(?m)^\\h*requires (static (?:transitive )?)?org\\.lwjgl\\.(\\w+);\\h*\\R");

    private boolean samples;

    public void setSamples(boolean samples) {
        this.samples = samples;
    }

    @Override
    public void execute() {
        var project = getProject();
        try {
            if (samples) {
                prepare("samples", Path.of("modules/samples/src/test/java"), Path.of(project.getProperty("bin.samples")));
                return;
            }

            for (var binding : project.getProperty("module.list").split(",")) {
                prepare(binding, Path.of("modules/lwjgl", binding, "src/main/java"), Path.of(project.getProperty("bin.lwjgl"), binding));
            }
        } catch (IOException e) {
            throw new BuildException(e);
        }
    }

    private void prepare(String binding, Path src, Path output) throws IOException {
        var project    = getProject();
        var descriptor = src.resolve("module-info.java");
        var source     = Files.readString(descriptor);
        var filtered   = REQUIRES.matcher(source).replaceAll(match -> {
            if ((samples || match.group(1) != null) && "false".equals(project.getProperty("binding." + match.group(2)))) {
                return "";
            }
            return Matcher.quoteReplacement(match.group());
        });

        var copy = output.resolve("module-info.java");
        boolean changed;
        if (source.equals(filtered)) {
            changed = Files.deleteIfExists(copy);
        } else {
            changed = !Files.exists(copy) || !filtered.equals(Files.readString(copy));
            if (changed) {
                Files.createDirectories(output);
                Files.writeString(copy, filtered);
            }
            descriptor = copy;
            project.setProperty("module." + binding + ".filtered", "true");
        }

        // Switching configurations may remove classes as well as requires directives.
        if (changed) {
            project.setProperty("module." + binding + ".rebuild", "true");
            Files.deleteIfExists(output.resolve("module-info.class"));
        }
        project.setProperty("module." + binding + ".descriptor", descriptor.toString());
    }

}
