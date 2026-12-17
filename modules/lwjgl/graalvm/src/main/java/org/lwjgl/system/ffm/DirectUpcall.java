/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 */
package org.lwjgl.system.ffm;

import org.graalvm.nativeimage.hosted.*;
import org.jspecify.annotations.*;

import java.lang.classfile.*;
import java.lang.constant.*;
import java.lang.foreign.*;
import java.lang.invoke.*;
import java.lang.reflect.*;
import java.util.function.*;

import static java.lang.classfile.ClassFile.*;
import static java.lang.constant.ConstantDescs.*;
import static org.lwjgl.system.ffm.BCDescriptors.*;

/** Native Image can specialize a named method with one bound receiver. Keep all other state inside that receiver. */
@NullMarked
record DirectUpcall<T>(UpcallBinder<T> binder, MethodHandle constructor, MethodHandle target) implements UpcallBinder<T> {

    @Override public T container(T delegate, long address) { return binder.container(delegate, address); }
    @Override public FunctionDescriptor descriptor()       { return binder.descriptor(); }
    @Override public MethodHandle handle()                 { return binder.handle(); }
    @Override @Nullable public MemoryLayout stack()        { return binder.stack(); }

    @Override
    public MethodHandle bind(Object delegate, Arena arena, Consumer<Throwable> exceptionHandler) {
        // The generated constructor casts the delegate before the stub is published.
        try {
            return target.bindTo((Object)constructor.invokeExact(delegate, exceptionHandler));
        } catch (RuntimeException | Error e) {
            throw e;
        } catch (Throwable e) {
            throw new AssertionError(e);
        }
    }

    static boolean supports(Field field, UpcallBinder<?> binder) {
        // A 32-byte struct returned indirectly through a virtual target crashed GraalVM CE
        // 25.6.5.1 on Windows x64. Keep all aggregate returns on the generic ABI path.
        if (binder.stack() != null || binder.descriptor().returnLayout().orElse(null) instanceof GroupLayout) {
            return false;
        }

        // Only decorate standard LWJGL binders with the expected unbound signature.
        return field.getType() == UpcallBinder.class
               && binder.getClass().isHidden()
               && binder.handle().type().equals(binder.descriptor().toMethodType().insertParameterTypes(0, field.getDeclaringClass()));
    }

    static <T> DirectUpcall<T> create(Field field, UpcallBinder<T> binder, MethodHandles.Lookup lookup) throws ReflectiveOperationException {
        var type = field.getDeclaringClass();

        // Receivers defined in core must distinguish callbacks with the same simple name in different packages.
        var name = lookup.lookupClass() == type
            ? type.describeConstable().orElseThrow().nested("LWJGLUpcall")
            : ClassDesc.of(lookup.lookupClass().getPackageName(), type.getName().replace("_", "_0").replace(".", "_1") + "$LWJGLUpcall");

        var receiver = lookup.defineClass(generate(field, binder, name));

        RuntimeClassInitialization.initializeAtBuildTime(receiver);

        return new DirectUpcall<>(binder,
            lookup.findConstructor(receiver, INIT).asType(INIT.changeReturnType(Object.class)),
            lookup.findVirtual(receiver, "invoke", binder.descriptor().toMethodType()));
    }

    private static final MethodType INIT = MethodType.methodType(void.class, Object.class, Consumer.class);

    private static byte[] generate(Field field, UpcallBinder<?> binder, ClassDesc self) {
        var type = field.getDeclaringClass().describeConstable().orElseThrow();

        // A direct interface invocation is cheaper than invokeExact on an interface handle in Native Image.
        var method = binder.handle().describeConstable()
            .filter(DirectMethodHandleDesc.class::isInstance)
            .map(DirectMethodHandleDesc.class::cast)
            .filter(d -> d.kind() == DirectMethodHandleDesc.Kind.INTERFACE_VIRTUAL && d.owner().equals(type))
            .map(DirectMethodHandleDesc::methodName)
            .orElse(null);

        return ClassFile.of().build(self, classBuilder -> {
            classBuilder.withFlags(ACC_PUBLIC | ACC_FINAL | ACC_SYNTHETIC);
            if (method == null) {
                // Resolve the hidden conversion bridge at image build time, before the binder field is transformed.
                classBuilder
                    .withField("HANDLE", CD_MethodHandle, ACC_PRIVATE | ACC_STATIC | ACC_FINAL)
                    .withMethod(CLASS_INIT_NAME, MTD_void, ACC_STATIC, mb -> mb.withCode(cb -> cb
                        .getstatic(type, field.getName(), CD_UpcallBinder)
                        .invokeinterface(CD_UpcallBinder, "handle", MTD_MethodHandle)
                        .putstatic(self, "HANDLE", CD_MethodHandle)
                        .return_()));
            }
            BCUpcallReceiver.generate(classBuilder, self, type, binder.descriptor(), method, false, true);
        });
    }
}
