/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 */
package org.lwjgl.system;

import org.jspecify.annotations.*;

import java.util.function.*;
import java.util.regex.*;

import static org.lwjgl.system.APIUtil.*;

/** The platforms supported by LWJGL. */
public enum Platform {

    FREEBSD("FreeBSD", "freebsd") {
        private static final Pattern SO = Pattern.compile("(?:^|/)lib\\w+[.]so(?:[.]\\d+)*$");

        @Override
        String mapLibraryName(String name) {
            if (SO.matcher(name).find()) {
                return name;
            }

            return System.mapLibraryName(name);
        }
    },
    LINUX("Linux", "linux") {
        private static final Pattern SO = Pattern.compile("(?:^|/)lib\\w+[.]so(?:[.]\\d+)*$");

        @Override
        String mapLibraryName(String name) {
            if (SO.matcher(name).find()) {
                return name;
            }

            return System.mapLibraryName(name);
        }
    },
    // TODO: Rename to MACOS in LWJGL 4
    MACOSX("macOS", "macos") {
        private static final Pattern DYLIB = Pattern.compile("(?:^|/)lib\\w+(?:[.]\\d+)*[.]dylib$");

        @Override
        String mapLibraryName(String name) {
            if (DYLIB.matcher(name).find()) {
                return name;
            }

            return System.mapLibraryName(name);
        }
    },
    WINDOWS("Windows", "windows") {
        @Override
        String mapLibraryName(String name) {
            if (name.endsWith(".dll")) {
                return name;
            }

            return System.mapLibraryName(name);
        }
    };

    /** The architectures supported by LWJGL. */
    public enum Architecture {
        X64,
        ARM64,
        PPC64LE,
        RISCV64;

        static final Architecture current;

        static {
            var osArch = System.getProperty("os.arch");
            if (!(osArch.contains("64") || osArch.startsWith("armv8"))) {
                throw new IllegalStateException("LWJGL supports 64-bit architectures only");
            }

            if (osArch.startsWith("arm") || osArch.startsWith("aarch")) {
                current = ARM64;
            } else if (osArch.startsWith("ppc")) {
                if (!"ppc64le".equals(osArch)) {
                    throw new UnsupportedOperationException("Only PowerPC 64 LE is supported.");
                }
                current = PPC64LE;
            } else if (osArch.startsWith("riscv")) {
                if (!"riscv64".equals(osArch)) {
                    throw new UnsupportedOperationException("Only RISC-V 64 is supported.");
                }
                current = RISCV64;
            } else {
                current = X64;
            }
        }

        @SuppressWarnings("MethodMayBeStatic")
        public boolean is32Bit() {
            return false;
        }

        @SuppressWarnings("MethodMayBeStatic")
        public boolean is64Bit() {
            return true;
        }
    }

    private static final int JAVA_VERSION;

    private static final Platform current;

    private static final Function<String, String> bundledLibraryNameMapper;
    private static final Function<String, String> bundledLibraryPathMapper;

    static {
        var javaVersion = System.getProperty("java.version");
        var matcher = Pattern
            .compile("^([1-9][0-9]*)(?:(?:\\.0)*\\.[1-9][0-9]*)*(?:-[a-zA-Z0-9]+)?")
            .matcher(javaVersion);

        if (!matcher.find()) {
            throw new IllegalStateException("Failed to parse java.version: " + javaVersion);
        }

        JAVA_VERSION = Integer.parseInt(matcher.group(1));

        var osName = System.getProperty("os.name");
        if (osName.startsWith("Windows")) {
            current = WINDOWS;
        } else if (osName.startsWith("FreeBSD")) {
            current = FREEBSD;
        } else if (osName.startsWith("Linux") || osName.startsWith("SunOS") || osName.startsWith("Unix")) {
            current = LINUX;
        } else if (osName.startsWith("Mac OS X") || osName.startsWith("Darwin")) {
            current = MACOSX;
        } else {
            throw new LinkageError("Unknown platform: " + osName);
        }

        bundledLibraryNameMapper = getMapper(
            Configuration.BUNDLED_LIBRARY_NAME_MAPPER.get("default"),
            name -> name,
            name -> name
        );
        bundledLibraryPathMapper = getMapper(
            Configuration.BUNDLED_LIBRARY_PATH_MAPPER.get("default"),
            name -> current.nativePath + "/" + Architecture.current.name().toLowerCase() + "/" + name,
            name -> name.substring(name.lastIndexOf('/'))
        );
    }

    private final String name;
    private final String nativePath;

    Platform(String name, String nativePath) {
        this.name = name;
        this.nativePath = nativePath;
    }

    /** Returns the platform name. */
    public String getName() {
        return name;
    }

    abstract String mapLibraryName(String name);

    public static int getJavaVersion() {
        return JAVA_VERSION;
    }

    /** Returns the platform on which the library is running. */
    public static Platform get() {
        return current;
    }

    /** Returns the architecture on which the library is running. */
    public static Architecture getArchitecture() {
        return Architecture.current;
    }

    public static String mapLibraryNameBundled(String name) {
        return bundledLibraryNameMapper.apply(name);
    }

    static String mapLibraryPathBundled(String name) {
        return bundledLibraryPathMapper.apply(name);
    }

    @SuppressWarnings("unchecked")
    private static Function<String, String> getMapper(
        @Nullable Object mapper,
        Function<String, String> defaultMapper,
        Function<String, String> legacyMapper
    ) {
        return switch (mapper) {
            case null -> defaultMapper;
            case String s when "default".equals(s) -> defaultMapper;
            case String s when "legacy".equals(s) -> legacyMapper;
            case Function<?, ?> function -> (Function<String, String>)function;
            default -> {
                var className = mapper.toString();
                try {
                    yield (Function<String, String>)Class
                        .forName(className)
                        .getConstructor()
                        .newInstance();
                } catch (Throwable t) {
                    if (Checks.DEBUG) {
                        t.printStackTrace(DEBUG_STREAM);
                    }
                    apiLog(String.format("Warning: Failed to instantiate bundled library mapper: %s. Using the default.", className));
                    yield defaultMapper;
                }
            }
        };
    }

}