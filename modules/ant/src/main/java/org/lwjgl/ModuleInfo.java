/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 */
package org.lwjgl;

import org.apache.tools.ant.*;

import java.io.*;
import java.lang.classfile.*;
import java.lang.classfile.attribute.*;
import java.lang.constant.*;
import java.nio.file.*;
import java.util.*;

import static java.lang.classfile.ClassFile.*;

/** Adds the release version to a copy of javac's descriptor and creates descriptors for native resource JARs. */
public class ModuleInfo extends Task {

    private String binding;
    private String artifact;
    private String platform;

    public void setBinding(String binding) {
        this.binding = binding;
    }

    public void setArtifact(String artifact) {
        this.artifact = artifact;
    }

    public void setPlatform(String platform) {
        this.platform = platform;
    }

    @Override
    public void execute() {
        var project = getProject();
        var output  = Path.of(project.getProperty("release"), artifact);
        var version = project.getProperty("module.version");

        try {
            if (platform == null) {
                versionDescriptor(output, version);
            } else {
                nativeDescriptor(output.resolve("native").resolve(platform), version);
            }
        } catch (IOException e) {
            throw new BuildException(e);
        }
    }

    private void versionDescriptor(Path output, String version) throws IOException {
        var project = getProject();
        var source  = Files.readString(Path.of(project.getProperty("module." + binding + ".descriptor")));
        Files.writeString(output.resolve("module-info.java"), source);

        var classFile = ClassFile.of();
        var model     = classFile.parse(Path.of(project.getProperty("bin.lwjgl"), binding, "module-info.class"));
        var bytecode  = classFile.transformClass(model, (classBuilder, element) -> {
            if (!(element instanceof ModuleAttribute module)) {
                classBuilder.with(element);
                return;
            }

            classBuilder.with(ModuleAttribute.of(
                module.moduleName(),
                module.moduleFlagsMask(),
                classBuilder.constantPool().utf8Entry(version),
                module.requires(),
                module.exports(),
                module.opens(),
                module.uses(),
                module.provides()
            ));
        });
        Files.write(output.resolve("module-info.class"), bytecode);
    }

    private void nativeDescriptor(Path output, String version) throws IOException {
        var name   = getProject().getProperty("module." + binding + ".name");
        var module = name + ".natives";
        var pkg    = platform.replace('/', '.') + '.' + name;

        ClassFile.of().buildModuleTo(
            output.resolve("module-info.class"),
            ModuleAttribute.of(ModuleDesc.of(module), mb -> mb
                .moduleVersion(version)
                .requires(ModuleDesc.of("java.base"), ACC_MANDATED, null)
                .requires(ModuleDesc.of(name), ACC_TRANSITIVE, version)
                .opens(PackageDesc.of(pkg), 0)),
            classBuilder -> classBuilder.withVersion(JAVA_25_VERSION, 0)
        );
    }

}
