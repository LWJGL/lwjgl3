/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 */
package org.lwjgl.system.ffm;

import org.graalvm.nativeimage.hosted.Feature.*;

import java.io.*;
import java.lang.classfile.*;
import java.lang.classfile.constantpool.*;
import java.lang.classfile.instruction.*;
import java.lang.constant.*;
import java.lang.invoke.*;
import java.util.*;

import static java.lang.classfile.Opcode.*;
import static org.lwjgl.system.ffm.BCDescriptors.*;

/** Finds downcall bindings without initializing the classes that load native libraries. Runs only in the image builder. */
final class BindingDiscovery {

    private static final ClassFile PARSER = ClassFile.of(ClassFile.DebugElementsOption.DROP_DEBUG, ClassFile.LineNumbersOption.DROP_LINE_NUMBERS);

    // A generator argument can come from a class literal or from a parameter of a forwarding method.
    sealed interface Source {}
    record Literal(ClassDesc type) implements Source {}
    record Parameter(ClassDesc owner, String name, MethodTypeDesc signature, int index) implements Source {}

    private final Set<Class<?>> scanned = new HashSet<>();
    private final Set<ClassDesc> bindings = new HashSet<>();
    private final Set<Parameter> generators = new HashSet<>();
    private final List<Call> pending = new ArrayList<>();

    BindingDiscovery() {
        for (var method : FFM.class.getDeclaredMethods()) {
            if ((method.getName().equals("ffmGenerate") || method.getName().equals("ffmGenerateFactory"))
                && method.getParameterCount() != 0 && method.getParameterTypes()[0] == Class.class) {
                var signature = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                generators.add(new Parameter(CD_FFM, method.getName(), signature.describeConstable().orElseThrow(), 0));
            }
        }
    }

    boolean isBinding(Class<?> type) {
        return type.isAnnotationPresent(FFMPrelink.class) || type.describeConstable().filter(bindings::contains).isPresent();
    }

    void analyze(DuringAnalysisAccess access, Set<Class<?>> reachable) {
        for (var owner : reachable) {
            if (owner != FFM.class && !owner.isArray() && !owner.isHidden() && owner.getClassLoader() != null
                && owner.getClassLoader() != ClassLoader.getPlatformClassLoader() && scanned.add(owner)) {
                scan(owner);
            }
        }

        // Callers and callees can become reachable in either order, even in different analysis iterations.
        // Each new forwarding parameter can make additional calls relevant. Consume each matching call only once.
        int previous;
        do {
            previous = generators.size();
            for (var it = pending.iterator(); it.hasNext();) {
                var call = it.next();
                if (generators.contains(call.target) && call.isReachable(access)) {
                    switch (call.source) {
                        case Literal literal -> bindings.add(literal.type);
                        case Parameter parameter -> generators.add(parameter);
                    }
                    it.remove();
                }
            }
        } while (generators.size() != previous);
    }

    private void scan(Class<?> owner) {
        var resource = "/" + owner.getName().replace('.', '/') + ".class";
        try (var in = owner.getResourceAsStream(resource)) {
            if (in == null) {
                return; // Classes generated in memory may have no class file.
            }

            var model = PARSER.parse(in.readAllBytes());
            // Avoid decoding method bodies in classes that cannot call a generator or a static wrapper.
            for (var entry : model.constantPool()) {
                if (entry instanceof MemberRefEntry ref && candidate(ref)) {
                    for (var method : model.methods()) {
                        method.code().ifPresent(code -> scan(owner, method, code));
                    }
                    break;
                }
            }
        } catch (IOException e) {
            throw new UncheckedIOException("Cannot inspect " + owner.getName(), e);
        }
    }

    static boolean candidate(MemberRefEntry ref) {
        if (ref instanceof FieldRefEntry) {
            return false;
        }
        var descriptor = ref.type().stringValue();
        int index = descriptor.indexOf("Ljava/lang/Class;");
        return index > 0 && index < descriptor.indexOf(')') && !ref.owner().asInternalName().startsWith("java/");
    }

    private void scan(Class<?> owner, MethodModel method, CodeModel code) {
        for (var element : code) {
            if (element instanceof InvokeInstruction call && call.opcode() == INVOKESTATIC && candidate(call.method())) {
                new BindingArguments(owner, method, code).scan((target, source) ->
                    pending.add(new Call(owner, method.methodName().stringValue(), method.methodTypeSymbol(), target, source)));
                return;
            }
        }
    }

    private record Call(Class<?> owner, String name, MethodTypeDesc signature, Parameter target, Source source) {
        boolean isReachable(DuringAnalysisAccess access) {
            if (name.equals("<clinit>")) {
                // The SDK exposes initializer reachability at class granularity. The owner is already reachable.
                return true;
            }
            try {
                var type = MethodType.fromMethodDescriptorString(signature.descriptorString(), owner.getClassLoader());
                if (name.equals("<init>")) {
                    return access.isReachable(owner.getDeclaredConstructor(type.parameterArray()));
                }
                for (var method : owner.getDeclaredMethods()) {
                    if (method.getName().equals(name) && method.getReturnType() == type.returnType()
                        && Arrays.equals(method.getParameterTypes(), type.parameterArray())) {
                        return access.isReachable(method);
                    }
                }
            } catch (NoSuchMethodException | TypeNotPresentException | LinkageError ignored) {
                // An optional dependency in an unrelated signature can prevent reflection on this class.
            }
            return false;
        }
    }
}
