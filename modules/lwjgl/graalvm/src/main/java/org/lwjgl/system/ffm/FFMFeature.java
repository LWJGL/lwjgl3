/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 */
package org.lwjgl.system.ffm;

import org.graalvm.nativeimage.Platform;
import org.graalvm.nativeimage.dynamicaccess.*;
import org.graalvm.nativeimage.hosted.*;
import org.lwjgl.*;
import org.lwjgl.system.*;
import org.lwjgl.system.Configuration;

import java.io.*;
import java.lang.classfile.*;
import java.lang.invoke.*;
import java.lang.module.*;
import java.lang.reflect.*;
import java.nio.file.*;
import java.util.*;
import java.util.jar.*;

import static java.lang.classfile.ClassFile.*;
import static java.lang.constant.ConstantDescs.*;
import static org.lwjgl.system.ffm.BCDescriptors.*;

/**
 * Native Image integration for LWJGL's runtime binding generator.
 *
 * <p>Keep the default library names probed by {@code Library.findResource} in each binding's {@code reachability-metadata.json}.
 * Even bundled libraries fall back to a class path root lookup when their native JAR is absent. With exact metadata, an unregistered lookup fails before the
 * loader can try the filesystem.</p>
 */
public final class FFMFeature implements Feature {

    private static final MethodHandles.Lookup LOOKUP = MethodHandles.lookup();

    private final FFMConfig defaults = FFM.ffmConfigBuilder(LOOKUP).build();
    private final BindingDiscovery bindings = new BindingDiscovery();
    private final Map<Field, DirectUpcall<?>> callbacks = new LinkedHashMap<>();
    private final Map<Package, MethodHandles.Lookup> packageLookups = new HashMap<>();
    private final Map<Package, FFMConfig> configs = new HashMap<>();

    @Override
    public void afterRegistration(AfterRegistrationAccess access) {
        // Read the version from the input JAR while its manifest and module descriptor are available.
        RuntimeClassInitialization.initializeAtBuildTime(Version.class, Version.BuildType.class);
        RuntimeClassInitialization.initializeAtBuildTime(Prelinked.class, FFM.ConstantReader.class, DirectUpcall.class);
        RuntimeClassInitialization.initializeAtBuildTime("org.lwjgl.system.ffm.mapping");

        registerModuleResources(access.getResourceAccess());

        var nullable = defaults.getNullableAnnotation();
        if (nullable != null) {
            access.getReflectiveAccess().register(AccessCondition.unconditional(), nullable);
        }

        ScopedValue.where(Prelinked.INITIALIZER, this::initializeBinderClass).run(() -> {
            // Class initialization policy is sealed before reachability analysis starts.
            // Only initialize binder owners whose static state is safe to keep in the image.
            for (var path : access.getApplicationClassPath()) {
                discoverBinders(access, path);
            }

            // A module path entry may be a directory of modules, a modular jar or an exploded module.
            for (var module : ModuleFinder.of(access.getApplicationModulePath().toArray(Path[]::new)).findAll()) {
                try (var reader = module.open(); var entries = reader.list()) {
                    entries.filter(FFMFeature::isLWJGLClass).forEach(name -> inspectBinder(access, name));
                } catch (IOException e) {
                    throw new UncheckedIOException("Cannot inspect " + module.descriptor().name(), e);
                }
            }

            for (var name : System.getProperty("lwjgl.binders", "").split(",")) {
                if (!name.isBlank()) {
                    registerBinder(access, Objects.requireNonNull(access.findClassByName(name), name));
                }
            }
        });

        if (Platform.includedIn(Platform.WINDOWS.class)) {
            RuntimeClassInitialization.initializeAtBuildTime(access.findClassByName("org.lwjgl.system.windows.WindowsLibrary$Bootstrap"));
        }
    }

    private void initializeBinderClass(MethodHandles.Lookup lookup) {
        // Binder generation already runs with the caller's privileges. Keep these lookups in the
        // feature only, scoped to their original package, and never initialize a downcall binding.
        var type = lookup.lookupClass();
        packageLookups.putIfAbsent(type.getPackage(), lookup);
        RuntimeClassInitialization.initializeAtBuildTime(type);
    }

    private static void registerModuleResources(ResourceAccess resources) {
        // Class path globs in reachability-metadata.json do not match resources owned by named modules.
        var layer = FFMFeature.class.getModule().getLayer();
        if (layer == null) {
            return;
        }

        // Library checks hashes and reads manifests from both the Java and native JARs.
        // The condition also defers exact resource registration until GraalVM has mapped the runtime modules.
        var condition = AccessCondition.typeReached(Library.class);
        for (var module : layer.modules()) {
            if (module.getName().equals("org.lwjgl") || module.getName().startsWith("org.lwjgl.")) {
                resources.register(condition, module, "META-INF/*/*/org/lwjgl/**/*.sha1");
                resources.register(condition, module, JarFile.MANIFEST_NAME);
            }
        }
    }

    private void discoverBinders(AfterRegistrationAccess access, Path path) {
        try {
            if (Files.isDirectory(path)) {
                var root = path.resolve("org/lwjgl");
                if (Files.isDirectory(root)) {
                    try (var files = Files.walk(root)) {
                        files.filter(file -> file.toString().endsWith(".class"))
                            .forEach(file -> inspectBinder(access, path.relativize(file).toString().replace(File.separatorChar, '/')));
                    }
                }
            } else if (path.toString().endsWith(".jar")) {
                try (var jar = new JarFile(path.toFile())) {
                    jar.stream().map(JarEntry::getName)
                        .filter(FFMFeature::isLWJGLClass)
                        .forEach(name -> inspectBinder(access, name));
                }
            }
        } catch (IOException e) {
            throw new UncheckedIOException("Cannot inspect " + path, e);
        }
    }

    private static boolean isLWJGLClass(String name) {
        return name.startsWith("org/lwjgl/") && name.endsWith(".class");
    }

    private void inspectBinder(AfterRegistrationAccess access, String resource) {
        if (resource.contains("$")
            && !resource.endsWith("$FFM.class")
            && !resource.startsWith("org/lwjgl/system/MemoryManage$")
            && !resource.startsWith("org/lwjgl/opengl/GL$")
        ) {
            return;
        }
        var type = access.findClassByName(resource.substring(0, resource.length() - 6).replace('/', '.'));
        if (type == null || !type.isInterface() || !onTargetPlatform(type)) {
            return;
        }

        // Generated structs expose a marker interface Foo.FFM and declare the binder on Foo.
        if (resource.endsWith("$FFM.class")) {
            var owner = type.getEnclosingClass();
            if (owner != null && org.lwjgl.system.Struct.class.isAssignableFrom(owner)) {
                registerBinder(access, type);
                return;
            }
        }

        if (Callback.class.isAssignableFrom(type)
            || type.getName().startsWith("org.lwjgl.system.MemoryManage$")
            || type.getName().startsWith("org.lwjgl.opengl.GL$")
        ) {
            for (var field : type.getDeclaredFields()) {
                if (Binder.class.isAssignableFrom(field.getType()) && field.getName().equals("$")) {
                    registerBinder(access, type);
                }
            }
        }
    }

    private void registerBinder(AfterRegistrationAccess access, Class<?> type) {
        var field = FFM.findBinderField(type);
        RuntimeClassInitialization.initializeAtBuildTime(field.getDeclaringClass());

        if (!UpcallBinder.class.isAssignableFrom(field.getType()) || callbacks.containsKey(field)) {
            return;
        }

        try {
            var lookup    = generationLookup(field.getDeclaringClass());
            var binder    = (UpcallBinder<?>)lookup.unreflectVarHandle(field).get();
            var foreign   = access.getForeignAccess();
            var condition = AccessCondition.typeReached(type);

            if (DirectUpcall.supports(field, binder)) {
                var direct = DirectUpcall.create(field, binder, lookup);
                callbacks.put(field, direct);
                // The SDK documents static targets. GraalVM 25.6 also specializes a virtual
                // target when bind() supplies exactly one receiver and no other adapters.
                foreign.registerForDirectUpcall(condition, direct.target(), binder.descriptor());
            } else {
                foreign.registerForUpcall(condition, binder.descriptor());
            }
        } catch (ReflectiveOperationException e) {
            throw new IllegalStateException("Cannot prepare upcall " + type.getName(), e);
        }
    }

    @Override
    public void duringSetup(DuringSetupAccess access) {
        try {
            // Link record-style methods while the hidden class and its private getters are available to reflection.
            access.registerBuildTimeBootstrapIndy(GroupBinder.class.getMethod("bootstrapRecord",
                MethodHandles.Lookup.class, String.class, TypeDescriptor.class, String.class, String[].class));
            access.registerBuildTimeBootstrapCondy(UpcallContainerFactory.class.getMethod("bootstrap",
                MethodHandles.Lookup.class, String.class, Class.class, Class.class, String.class, MethodType.class));
            access.registerBuildTimeBootstrapCondy(Prelinked.class.getMethod("link", MethodHandles.Lookup.class, String.class, Class.class, Class.class, MethodType.class));
            access.registerBuildTimeBootstrapCondy(Prelinked.class.getMethod("data", MethodHandles.Lookup.class, String.class, Class.class, int.class));
        } catch (NoSuchMethodException e) {
            throw new AssertionError(e);
        }
    }

    @Override
    public void beforeAnalysis(BeforeAnalysisAccess access) {
        // GraalVM installs RuntimeSystemProperties during setup. Configuration is initialized again
        // in the executable, so forward only the settings that determine the generated code.
        RuntimeSystemProperties.register(Configuration.DISABLE_CHECKS.getProperty(), Boolean.toString(!defaults.checks()));
        if (Prelinked.CLANG_COMPAT != null) {
            RuntimeSystemProperties.register(Configuration.FFM_CLANG_SMALLINT_ABI_COMPAT.getProperty(), Prelinked.CLANG_COMPAT.toString());
        }
        if (Prelinked.MSVC_COMPAT != null) {
            RuntimeSystemProperties.register(Configuration.FFM_MSVC_HFA_ABI_COMPAT.getProperty(), Prelinked.MSVC_COMPAT.toString());
        }

        // Resolve "auto" once. Probing absent annotation classes at runtime fails with exact reachability metadata.
        var nullable = defaults.getNullableAnnotation();
        RuntimeSystemProperties.register(Configuration.FFM_DEFAULT_NULLABLE_ANNOTATION.getProperty(), nullable == null ? "none" : nullable.getName());

        // Change only the value read by the executable. Hosted generation still sees the original binder.
        callbacks.forEach((field, direct) -> access.registerFieldValueTransformer(field, (receiver, original) -> direct));
    }

    @Override
    public void duringAnalysis(DuringAnalysisAccess access) {
        var reachable = access.reachableSubtypes(Object.class);
        bindings.analyze(access, reachable);
        for (var type : reachable) {
            if (type.isInterface() && onTargetPlatform(type) && !Prelinked.BINDINGS.containsKey(type) && bindings.isBinding(type)) {
                register(type);
                access.requireAnalysisIteration();
            }
        }
    }

    private static boolean onTargetPlatform(Class<?> type) {
        var pkg = type.getPackageName();
        if (!pkg.startsWith("org.lwjgl.system.")) {
            return true;
        }

        return switch (pkg) {
            case "org.lwjgl.system.windows" -> Platform.includedIn(Platform.WINDOWS.class);
            case "org.lwjgl.system.linux" -> Platform.includedIn(Platform.LINUX.class);
            case "org.lwjgl.system.macosx" -> Platform.includedIn(Platform.MACOS.class);
            case "org.lwjgl.system.freebsd" -> false; // GraalVM has no FreeBSD target.
            default -> true;
        };
    }

    MethodHandles.Lookup generationLookup(Class<?> type) throws ReflectiveOperationException {
        var core = FFMFeature.class.getModule();
        if (type.getModule() == core) {
            return MethodHandles.privateLookupIn(type, LOOKUP);
        }

        var local = packageLookups.get(type.getPackage());
        if (local != null) {
            return MethodHandles.privateLookupIn(type, local);
        }

        // Only the image builder needs this read edge.
        core.addReads(type.getModule());
        if (type.getModule().isOpen(type.getPackageName(), core)) {
            local = defineLookupHelper(MethodHandles.privateLookupIn(type, LOOKUP));
            packageLookups.put(type.getPackage(), local);
            return MethodHandles.privateLookupIn(type, local);
        }

        // A public binding in an exported package can also be implemented directly in core.
        try {
            LOOKUP.accessClass(type);
        } catch (IllegalAccessException e) {
            throw new IllegalStateException("Cannot access " + type.getName() + " from LWJGL. Pass --add-opens="
                + type.getModule().getName() + "/" + type.getPackageName() + "="
                + (core.isNamed() ? core.getName() : "ALL-UNNAMED") + " to native-image.", e);
        }
        return LOOKUP;
    }

    private static MethodHandles.Lookup defineLookupHelper(MethodHandles.Lookup cross) throws ReflectiveOperationException {
        // Across modules privateLookupIn drops MODULE access. PACKAGE still allows defineClass,
        // so a package-private helper can call lookup() locally and restore full privileges for defineHiddenClass.
        var name = cross.lookupClass().describeConstable().orElseThrow().nested("LWJGLLookup");
        var helper = cross.defineClass(ClassFile.of().build(name, builder -> builder
            .withFlags(ACC_FINAL | ACC_SYNTHETIC)
            .withMethodBody("lookup", MTD_MethodHandles$Lookup, ACC_STATIC, cb -> cb
                .invokestatic(CD_MethodHandles, "lookup", MTD_MethodHandles$Lookup)
                .areturn())));
        var lookup = cross.findStatic(helper, "lookup", MethodType.methodType(MethodHandles.Lookup.class));
        try {
            return (MethodHandles.Lookup)lookup.invokeExact();
        } catch (Throwable e) {
            throw new AssertionError(e);
        }
    }

    private void register(Class<?> type) {
        try {
            // Retain the target's own definition privileges, but share binder discovery across its package.
            var lookup  = generationLookup(type);
            var config  = configs.computeIfAbsent(type.getPackage(), _ -> FFM.ffmConfigBuilder(lookup).build());
            var methods = type.getMethods();
            var impl    = FFM.generateClass(type, config, lookup, methods, false);
            Prelinked.BINDINGS.put(type, new Prelinked(impl, methods, config));
        } catch (ReflectiveOperationException e) {
            throw new IllegalStateException("Cannot generate " + type.getName(), e);
        }
    }
}
