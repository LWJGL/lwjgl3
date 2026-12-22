/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 */
package org.lwjgl;

import org.apache.tools.ant.*;

import java.io.*;
import java.nio.file.*;
import java.util.*;
import java.util.regex.*;

import static java.nio.charset.StandardCharsets.*;
import static java.util.Locale.*;

/** Checks the verbose Ant compiler log and all built and bundled native libraries. */
public class CheckNative extends Task {

    private static final Pattern COMMAND = Pattern.compile("Executing '(.+)' with arguments:");
    private static final Pattern GLIBC   = Pattern.compile("\\bGLIBC_([0-9.]+)");

    private record Target(String suffix, List<String> compilers, List<String> flags) {}

    private static Target target(String platform, String arch) {
        String define = platform.equals("windows") ? "/D" : "-D";
        String os = define + "LWJGL_" + platform.toUpperCase(ROOT);
        String cpu = define + "LWJGL_" + arch;
        var clang = List.of("clang", "clang++");

        // AlmaLinux activates GCC 15 in PATH. Ubuntu uses versioned drivers.
        return switch (platform + "/" + arch) {
            case "linux/x64" -> new Target(".so", List.of("gcc", "g++"), List.of(os, cpu, "-march=x86-64-v2"));
            case "linux/arm64" -> new Target(".so", List.of("gcc-14", "g++-14"), List.of(os, cpu));
            case "linux/ppc64le" -> new Target(".so", List.of("powerpc64le-linux-gnu-gcc-14", "powerpc64le-linux-gnu-g++-14"), List.of(os, cpu, "-mcpu=powerpc64le"));
            case "linux/riscv64" -> new Target(".so", List.of("riscv64-linux-gnu-gcc-14", "riscv64-linux-gnu-g++-14"), List.of(os, cpu, "-march=rv64g"));
            case "freebsd/x64" -> new Target(".so", clang, List.of(os, cpu, "-march=x86-64-v2"));
            case "macos/x64" -> new Target(".dylib", clang, List.of(os, cpu, "-mmacosx-version-min=12.0", "-march=x86-64-v3"));
            case "macos/arm64" -> new Target(".dylib", clang, List.of(os, cpu, "-mmacosx-version-min=12.0"));
            case "windows/x64" -> new Target(".dll", List.of("cl"), List.of(os, cpu, "/arch:SSE4.2"));
            case "windows/arm64" -> new Target(".dll", List.of("cl"), List.of(os, cpu));
            default -> throw new BuildException("Unsupported native target: " + platform + "/" + arch);
        };
    }

    @Override
    public void execute() {
        var project  = getProject();
        var platform = project.getProperty("platform");
        var arch     = project.getProperty("build.arch");
        var logFile  = project.resolveFile(project.getProperty("native.log"));
        var root     = project.resolveFile(project.getProperty("lib.native")).toPath();

        var target = target(platform, arch);
        try {
            try (var reader = new BufferedReader(new InputStreamReader(Files.newInputStream(logFile.toPath()), UTF_8))) {
                int count = checkFlags(reader, target.compilers, target.flags);
                log("Checked " + count + " compiler invocations for " + String.join(" ", target.flags));
            } catch (BuildException e) {
                throw new BuildException(logFile + ": " + e.getMessage(), e);
            }

            List<Path> libraries;
            try (var files = Files.walk(root)) {
                libraries = files.filter(p -> p.toString().toLowerCase(ROOT).endsWith(target.suffix) && Files.isRegularFile(p)).sorted().toList();
            }
            if (libraries.isEmpty()) {
                throw new BuildException("No " + target.suffix + " libraries under " + root);
            }
            log("Checking " + libraries.size() + " libraries under " + root);

            switch (platform) {
                case "windows" -> {
                    for (var path : libraries) {
                        checkPE(path, arch, output("dumpbin", "/nologo", "/headers", path.toString()));
                    }
                }
                case "macos" -> {
                    String cpu = arch.equals("x64") ? "x86_64" : "arm64";
                    for (var path : libraries) {
                        output("lipo", path.toString(), "-verify_arch", cpu);
                        checkMacOS(path, arch, output("otool", "-arch", cpu, "-l", path.toString()));
                    }
                }
                default -> {
                    for (var path : libraries) {
                        try (var in = Files.newInputStream(path)) {
                            checkELF(path, arch, in.readNBytes(20));
                        }
                        if (platform.equals("linux") && arch.equals("x64")) {
                            checkGLIBC(path, output("readelf", "-W", "--version-info", path.toString()));
                        }
                    }
                }
            }
        } catch (IOException e) {
            throw new BuildException(e);
        }
    }

    // Ant -emacs -verbose prints one quoted argument per line. Ignore shell wrappers and link steps.
    static int checkFlags(BufferedReader reader, List<String> compilers, List<String> flags) throws IOException {
        int count = 0;
        String line = reader.readLine();
        while (line != null) {
            var match = COMMAND.matcher(line.stripTrailing());
            line = reader.readLine();
            if (!match.matches()) {
                continue;
            }
            String compiler = Path.of(match.group(1).replace('\\', '/')).getFileName().toString();
            if (compiler.toLowerCase(ROOT).endsWith(".exe")) {
                compiler = compiler.substring(0, compiler.length() - 4).toLowerCase(ROOT);
            }

            var args = new HashSet<String>();
            while (line != null) {
                String arg = line.stripTrailing();
                if (arg.length() < 2 || !arg.startsWith("'") || !arg.endsWith("'")) {
                    break;
                }
                args.add(arg.substring(1, arg.length() - 1));
                line = reader.readLine();
            }
            if (List.of("cmd", "bash", "sh").contains(compiler) || !(args.contains("-c") || args.contains("/c"))) {
                continue;
            }
            if (!compilers.contains(compiler)) {
                throw new BuildException("unexpected compiler " + compiler + ", expected one of " + compilers);
            }
            for (var flag : flags) {
                if (!args.contains(flag)) {
                    throw new BuildException(compiler + " is missing " + flag);
                }
            }
            count++;
        }
        if (count == 0) {
            throw new BuildException("no compiler invocations found. Run a clean native build.");
        }
        return count;
    }

    private static String output(String... command) throws IOException {
        var process = new ProcessBuilder(command).redirectError(ProcessBuilder.Redirect.INHERIT).start();
        try (var reader = process.inputReader()) {
            var output = reader.readAllAsString();
            if (process.waitFor() != 0) {
                throw new BuildException(String.join(" ", command) + " failed:\n" + output);
            }
            return output;
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new BuildException(e);
        } finally {
            process.destroy();
        }
    }

    static void checkPE(Path path, String arch, String headers) {
        if (!headers.toLowerCase(ROOT).contains("machine (" + arch + ")")) {
            throw new BuildException(path + ": expected " + arch + " PE machine");
        }
    }

    static void checkELF(Path path, String arch, byte[] header) {
        // ELF magic, EI_CLASS, EI_DATA and little-endian e_machine.
        if (header.length != 20 || !new String(header, 0, 6, US_ASCII).equals("\177ELF\2\1")) {
            throw new BuildException(path + ": expected a little-endian 64-bit ELF binary");
        }
        int machine = switch (arch) {
            case "x64" -> 62;
            case "arm64" -> 183;
            case "ppc64le" -> 21;
            case "riscv64" -> 243;
            default -> throw new BuildException("Unsupported ELF architecture: " + arch);
        };
        if (Byte.toUnsignedInt(header[18]) != machine || header[19] != 0) {
            throw new BuildException(path + ": expected an ELF binary for " + arch);
        }
    }

    static void checkGLIBC(Path path, String info) {
        var match = GLIBC.matcher(info);
        while (match.find()) {
            if (newer(match.group(1), 2, 28)) {
                throw new BuildException(path + ": " + match.group() + " exceeds the GLIBC_2.28 baseline");
            }
        }
    }

    static void checkMacOS(Path path, String arch, String commands) {
        var versions = new ArrayList<String>();
        String field = null;
        for (var line : commands.lines().toList()) {
            var parts = line.strip().split("\\s+");
            if (parts.length != 2) {
                continue;
            }
            if (parts[0].equals("cmd")) {
                field = switch (parts[1]) {
                    case "LC_VERSION_MIN_MACOSX" -> "version";
                    case "LC_BUILD_VERSION" -> "minos";
                    default -> null;
                };
            } else if (parts[0].equals(field)) {
                versions.add(parts[1]);
            }
        }
        if (versions.size() != 1) {
            throw new BuildException(path + ": expected one deployment target, got " + versions);
        }

        // LWJGL selects KosmicKrisp only on macOS 26 or later. Older systems use MoltenVK.
        int baseline = arch.equals("arm64") && path.getFileName().toString().equals("libvulkan_kosmickrisp.dylib") ? 26 : 12;
        if (newer(versions.getFirst(), baseline, 0, 0)) {
            throw new BuildException(path + ": requires macOS " + versions.getFirst() + ", expected " + baseline + ".0 or earlier");
        }
    }

    private static boolean newer(String version, int... baseline) {
        return Arrays.compare(Arrays.stream(version.split("\\.")).mapToInt(Integer::parseInt).toArray(), baseline) > 0;
    }
}
