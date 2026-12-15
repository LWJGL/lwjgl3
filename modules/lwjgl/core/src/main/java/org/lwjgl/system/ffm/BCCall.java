/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 */
package org.lwjgl.system.ffm;

import org.jspecify.annotations.*;
import org.lwjgl.system.*;

import java.lang.classfile.*;
import java.lang.constant.*;
import java.lang.foreign.*;
import java.lang.invoke.*;
import java.lang.reflect.*;
import java.util.stream.*;

import static java.lang.constant.ConstantDescs.*;
import static org.lwjgl.system.APIUtil.*;
import static org.lwjgl.system.ffm.BCDescriptors.*;

abstract sealed class BCCall
    permits BCCallDown, BCCallUp {

    static final boolean CLONG32 = Platform.get() == Platform.WINDOWS;

    // TODO: Set to the first JDK that classifies HFA unions and arrays of groups correctly. (JDK-8400062)
    private static final int HFA_FIX_VERSION = Integer.MAX_VALUE;

    static final boolean MSVC_HFA_COMPAT = msvcHFACompat(Configuration.FFM_MSVC_HFA_ABI_COMPAT.get());

    static boolean msvcHFACompat(@Nullable Boolean enabled) {
        return Platform.get() == Platform.WINDOWS && Platform.getArchitecture() == Platform.Architecture.ARM64 && (enabled == null || enabled);
    }

    protected final FFMConfig config;

    BCCall(FFMConfig config) {
        this.config = config;
    }

    /** Hidden classes belong to the package of the lookup that defines them. */
    protected static ClassDesc getClassDescWrapper(MethodHandles.Lookup lookup, Method method) {
        var declaringClass = method.getDeclaringClass();
        return ClassDesc.of(
            lookup.lookupClass().getPackageName(),
            declaringClass.getSimpleName() + "$" + method.getName() // TODO: do we need to handle multiple overloads?
        );
    }

    protected boolean needsBinder(Class<?> type) {
        if (!type.isInterface()) {
            return false;
        }

        if (MemorySegment.class.isAssignableFrom(type)) {
            return false;
        }

        FFM.lookupBinder(config, type);
        return true;
    }

    protected static void boxPrimitiveValue(CodeBuilder cb, TypeKind tk) {
        switch (tk) {
            case BOOLEAN -> cb.invokestatic(CD_Boolean, "valueOf", MTD_Boolean_valueOf);
            case BYTE -> cb.invokestatic(CD_Byte, "valueOf", MTD_Byte_valueOf);
            case SHORT -> cb.invokestatic(CD_Short, "valueOf", MTD_Short_valueOf);
            case CHAR, INT -> cb.invokestatic(CD_Integer, "valueOf", MTD_Integer_valueOf);
            case LONG -> cb.invokestatic(CD_Long, "valueOf", MTD_Long_valueOf);
            case FLOAT -> cb.invokestatic(CD_Float, "valueOf", MTD_Float_valueOf);
            case DOUBLE -> cb.invokestatic(CD_Double, "valueOf", MTD_Double_valueOf);
            default -> throw new UnsupportedOperationException("Unsupported primitive type: " + tk);
        }
    }

    static void zeroExtend(CodeBuilder cb, Class<?> type) {
        if (type == byte.class) {
            cb.loadConstant(0xFF).iand();
        } else if (type == short.class) {
            cb.i2c();
        } else if (type == int.class) {
            cb
                .i2l()
                .loadConstant(0xFFFF_FFFFL)
                .land();
        } else {
            throw new AssertionError(type);
        }
    }

    static void widenCLong(CodeBuilder cb, AnnotatedElement element) {
        if (element.isAnnotationPresent(FFMUnsigned.class)) {
            zeroExtend(cb, int.class);
        } else {
            cb.i2l();
        }
    }

    static GroupLayout byValueLayout(GroupLayout layout) {
        return byValueLayout(layout, Platform.getArchitecture(), HFA_FIX_VERSION <= Platform.getJavaVersion(), MSVC_HFA_COMPAT);
    }

    static GroupLayout byValueLayout(GroupLayout layout, Platform.Architecture arch, boolean hfaFixed, boolean msvcArm64) {
        if (hfaFixed && !msvcArm64) {
            return layout;
        }

        var base = switch (arch) {
            case ARM64 -> hfaElement(layout, 4);
            case PPC64LE -> hfaElement(layout, 8);
            default -> null;
        };
        if (base == null) {
            return layout;
        }

        if (msvcArm64 && hasAnonymousGroup(layout)) {
            // MSVC passes aggregates containing an anonymous struct or union as ordinary composites, even when all slots are floats or doubles.
            // Use equally sized integer slots in the call descriptor so the linker applies the ordinary aggregate rules.
            base = base == ValueLayout.JAVA_FLOAT ? ValueLayout.JAVA_INT : ValueLayout.JAVA_LONG;
        } else if (hfaFixed || !needsFlattening(layout)) {
            return layout;
        }

        // JDK 25 counts overlapping union members separately and does not flatten arrays of groups.
        // Give the linker one element per physical slot, keeping the full layout for member access.
        return MemoryLayout.structLayout(MemoryLayout.sequenceLayout(layout.byteSize() / base.byteSize(), base));
    }

    private static boolean hasAnonymousGroup(MemoryLayout layout) {
        return switch (layout) {
            case GroupLayout group -> group.memberLayouts().stream().anyMatch(member ->
                (member instanceof GroupLayout && member.name().isEmpty()) || hasAnonymousGroup(member));
            case SequenceLayout sequence -> hasAnonymousGroup(sequence.elementLayout());
            default -> false;
        };
    }

    private static boolean needsFlattening(MemoryLayout layout) {
        return switch (layout) {
            case UnionLayout _ -> true;
            case StructLayout struct -> struct.memberLayouts().stream().anyMatch(BCCall::needsFlattening);
            case SequenceLayout sequence -> !(sequence.elementLayout() instanceof ValueLayout);
            default -> false;
        };
    }

    /** Returns the base type of a homogeneous floating-point aggregate (HFA), or null for other groups. */
    static @Nullable ValueLayout hfaElement(GroupLayout group, int limit) {
        var base = group.byteAlignment() == Float.BYTES
            ? ValueLayout.JAVA_FLOAT
            : ValueLayout.JAVA_DOUBLE;

        if (group.byteAlignment() != base.byteAlignment() || group.byteSize() == 0 || limit * base.byteSize() < group.byteSize()) {
            return null;
        }

        return homogeneous(group, base) ? base : null;
    }

    private static boolean homogeneous(MemoryLayout layout, ValueLayout base) {
        return switch (layout) {
            case ValueLayout value -> value.withoutName().equals(base);
            case SequenceLayout sequence -> sequence.elementCount() == 0 || homogeneous(sequence.elementLayout(), base);
            case GroupLayout group -> group
                .memberLayouts()
                .stream()
                .allMatch(member -> homogeneous(member, base));
            default -> false;
        };
    }

    protected static ValueLayout valueLayout(Parameter parameter) { return valueLayout(parameter, parameter.getType()); }
    protected static ValueLayout valueLayout(AnnotatedElement element, Class<?> type) {
        if (type == String.class) {
            return FFM.C_POINTER;
        } else if (type == MemorySegment.class) {
            return ValueLayout.ADDRESS;
        } else if (type == boolean.class) {
            var booleanInt = element.getAnnotation(FFMBooleanInt.class);
            if (booleanInt != null) {
                var carrier = booleanInt.value();
                if (!(carrier == SizeCarrier.INT || carrier == SizeCarrier.SHORT)) {
                    throw new IllegalStateException("FFMBooleanInt supports SHORT and INT carriers only");
                }
                return booleanInt.value().layout;
            }
            return ValueLayout.JAVA_BOOLEAN;
        } else if (type == byte.class || type == short.class || type == int.class || type == long.class) {
            return UnsignedABI.integerLayout(element, type);
        } else if (type == float.class) {
            return ValueLayout.JAVA_FLOAT;
        } else if (type == double.class) {
            return ValueLayout.JAVA_DOUBLE;
        }
        throw new IllegalArgumentException("Unsupported type: " + type);
    }

    protected static void printDebug(Method method, Parameter[] parameters, FunctionDescriptor descriptor) {
        apiLog("\t-> J: " + method.getReturnType() + ' ' + method.getName() + '(' + Stream.of(parameters).map(it -> it.getType().getSimpleName()).collect(Collectors.joining(", ")) + ')');
        var signature = method.getAnnotation(FFMDefinition.class);
        if (signature != null) {
            apiLog("\t-> S: " + signature.value());
        }
        apiLog("\t-> N: " + descriptor);
    }

    enum FeatureFlag {
        /** Needs tracing */
        FF_TRACING,
        /** Needs a check */
        FF_CHECK,
        /** Needs a new stack frame */
        FF_STACK,
        /** Has struct/union/upcall type */
        FF_BINDER,
        /** Returns group by value */
        FF_BY_VALUE,
        /** Needs a type conversion (nullable MemorySegment, string, i2b/b2i) */
        FF_TYPE_CONVERSION,
        /** Need to pass 2 leading NULL arguments */
        FF_JNI,

        /** Sentinel */
        FF_LAST;

        final int mask;

        FeatureFlag() {
            this.mask = 1 << this.ordinal();
        }

        public boolean isSet(int flags) {
            return (flags & mask) != 0;
        }
    }

}
