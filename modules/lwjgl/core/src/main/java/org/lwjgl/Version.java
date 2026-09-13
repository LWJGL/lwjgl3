/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 */
package org.lwjgl;

import org.jspecify.annotations.*;

import java.lang.module.*;
import java.net.*;
import java.util.*;
import java.util.jar.*;

/** This class can be used to query the LWJGL version. */
public final class Version {

    /** Current version of library. */
    public static final int
        VERSION_MAJOR    = 3,
        VERSION_MINOR    = 5,
        VERSION_REVISION = 0;

    /** The development state of the current build. */
    public static final BuildType BUILD_TYPE = BuildType.STABLE;

    private static final String versionPlain =
        String.valueOf(VERSION_MAJOR) +
        '.' + VERSION_MINOR +
        '.' + VERSION_REVISION + BUILD_TYPE.postfix;

    private static final String version = versionPlain + find();

    private Version() {
    }

    public static void main() {
        System.out.println(version);
        System.err.println(versionPlain);
    }

    /** Returns the LWJGL version. */
    public static String getVersion() {
        return version;
    }

    /** The development state of the current build. */
    public enum BuildType {
        /** Work in progress, unstable. */
        ALPHA("a"),
        /** Feature complete, unstable. */
        BETA("b"),
        /** Feature complete, stable, official release. */
        STABLE("");

        public final String postfix;

        BuildType(String postfix) {
            this.postfix = postfix;
        }
    }

    private static String find() {
        var org_lwjgl = Version.class.getPackage();

        var specVersion = org_lwjgl.getSpecificationVersion();
        var implVersion = org_lwjgl.getImplementationVersion();
        if (specVersion != null && implVersion != null) {
            return createImplementation(specVersion, implVersion);
        }

        var module = Version.class.getModule();
        if ("org.lwjgl".equals(module.getName())) {
            var moduleVersion = module.getDescriptor()
                .version()
                .map(ModuleDescriptor.Version::toString)
                .orElse(null);

            if (moduleVersion != null) {
                var plusIndex = moduleVersion.indexOf('+');
                if (plusIndex != -1) {
                    return createImplementation(
                        moduleVersion.substring(0, plusIndex),
                        moduleVersion.substring(plusIndex + 1)
                    );
                }
            }
        }

        var version = findImplementationFromManifest();
        if (version != null) {
            return version;
        }

        return "-snapshot";
    }

    private static String createImplementation(String specVersion, String implVersion) {
        var build = "+" + (implVersion.startsWith("build ") && 6 < implVersion.length() ? implVersion.substring(6) : implVersion);

        if (specVersion.contains("SNAPSHOT") || specVersion.contains("snapshot")) {
            return "-snapshot" + build;
        }

        return build;
    }

    private static @Nullable String findImplementationFromManifest() {
        var classLoader = Version.class.getClassLoader();

        var url = classLoader.getResource("org/lwjgl/Version.class");
        if (url != null) {
            var classURL = url.toString();
            try {
                if (classURL.startsWith("jar:")) { // running on standard JDK
                    var manifest = Version.class.getResource("/" + JarFile.MANIFEST_NAME);

                    var version = readImplementationFromManifest(Objects.requireNonNull(manifest));
                    if (version != null) {
                        return version;
                    }
                } else if (classURL.startsWith("resource:")) { // running on GraalVM native image
                    var e = classLoader.getResources(JarFile.MANIFEST_NAME);
                    while (e.hasMoreElements()) {
                        var version = readImplementationFromManifest(e.nextElement());
                        if (version != null) {
                            return version;
                        }
                    }
                }
            } catch (Exception _) {
            }
        }

        return null;
    }

    private static @Nullable String readImplementationFromManifest(URL url) {
        try (var stream = url.openStream()) {
            var attribs = new Manifest(stream).getMainAttributes();

            // make sure this is the manifest from lwjgl.jar
            if (!"lwjgl".equals(attribs.getValue(Attributes.Name.IMPLEMENTATION_TITLE))) {
                return null;
            }
            if (!"lwjgl.org".equals(attribs.getValue(Attributes.Name.IMPLEMENTATION_VENDOR))) {
                return null;
            }

            var specVersion = attribs.getValue(Attributes.Name.SPECIFICATION_VERSION);
            var implVersion = attribs.getValue(Attributes.Name.IMPLEMENTATION_VERSION);
            if (specVersion == null || implVersion == null) {
                return null;
            }

            return createImplementation(specVersion, implVersion);
        } catch (Exception _) {
            return null;
        }
    }

}