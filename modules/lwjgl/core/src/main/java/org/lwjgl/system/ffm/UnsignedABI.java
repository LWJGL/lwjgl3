/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 */
package org.lwjgl.system.ffm;

import org.jspecify.annotations.*;
import org.lwjgl.system.*;
import org.lwjgl.system.Platform.*;

import java.lang.foreign.*;
import java.lang.reflect.*;
import java.util.*;

import static java.lang.foreign.ValueLayout.*;

/** Unsigned scalar layouts and caller extension rules. */
enum UnsignedABI {

    NONE, X64_SYSV, X64_EXTEND, APPLE_ARM64, PPC64LE, RISCV64;

    static final boolean CANONICAL = 28 <= Platform.getJavaVersion(); // JDK-8336664

    private static final ValueLayout UINT8, UINT16, UINT32, UINT64;
    private static final ValueLayout C_CHAR, C_LONG, C_ULONG;
    private static final boolean UNSIGNED_CHAR;

    static {
        if (CANONICAL) {
            var layouts = Linker.nativeLinker().canonicalLayouts();

            UINT8   = (ValueLayout)layouts.get("uint8_t");
            UINT16  = (ValueLayout)layouts.get("uint16_t");
            UINT32  = (ValueLayout)layouts.get("uint32_t");
            UINT64  = (ValueLayout)layouts.get("uint64_t");
            C_CHAR  = (ValueLayout)layouts.get("char");
            C_LONG  = (ValueLayout)layouts.get("long");
            C_ULONG = (ValueLayout)layouts.get("unsigned long");

            UNSIGNED_CHAR = UINT8.equals(C_CHAR);
        } else {
            UINT8   = JAVA_BYTE;
            UINT16  = JAVA_SHORT;
            UINT32  = JAVA_INT;
            UINT64  = JAVA_LONG;
            C_CHAR  = JAVA_BYTE;
            C_LONG  = BCCall.CLONG32 ? JAVA_INT : JAVA_LONG;
            C_ULONG = C_LONG;

            UNSIGNED_CHAR = Platform.get() == Platform.LINUX && Platform.getArchitecture() != Architecture.X64;
        }
    }

    static final UnsignedABI CURRENT = current(Configuration.FFM_CLANG_SMALLINT_ABI_COMPAT.get());

    static UnsignedABI current(@Nullable Boolean clangCompat) {
        return of(Platform.get(), Platform.getArchitecture(), clangCompat, CANONICAL);
    }

    static UnsignedABI of(Platform platform, Architecture arch, @Nullable Boolean clangCompat, boolean canonical) {
        if (arch == Architecture.X64 && (platform == Platform.LINUX || platform == Platform.FREEBSD)) {
            var compat = clangCompat != null ? clangCompat : platform == Platform.FREEBSD;
            if (canonical) {
                return compat ? NONE : X64_SYSV;
            }
            return compat ? X64_EXTEND : NONE;
        }
        if (canonical) {
            return NONE;
        }
        return switch (platform) {
            case LINUX -> switch (arch) {
                case PPC64LE -> PPC64LE;
                case RISCV64 -> RISCV64;
                default -> NONE;
            };
            case MACOSX -> switch (arch) {
                case ARM64 -> APPLE_ARM64;
                case X64 -> X64_EXTEND;
                default -> NONE;
            };
            case FREEBSD, WINDOWS -> NONE;
        };
    }

    static boolean unsignedChar() {
        return UNSIGNED_CHAR;
    }

    static ValueLayout integerLayout(AnnotatedElement element, Class<?> type) {
        var unsigned = CANONICAL && element.isAnnotationPresent(FFMUnsigned.class);
        if (type == byte.class) {
            if (CANONICAL && element.isAnnotationPresent(FFMCChar.class)) {
                return C_CHAR;
            }
            return unsigned ? UINT8 : JAVA_BYTE;
        } else if (type == short.class) {
            return unsigned ? UINT16 : JAVA_SHORT;
        } else if (type == int.class) {
            return unsigned ? UINT32 : JAVA_INT;
        } else if (element.isAnnotationPresent(FFMCLong.class)) {
            return unsigned ? C_ULONG : C_LONG;
        }
        return unsigned ? UINT64 : JAVA_LONG;
    }

    static boolean isUnsigned(AnnotatedElement element, Class<?> type) {
        if (element.isAnnotationPresent(FFMCChar.class)) {
            if (type != byte.class || element.isAnnotationPresent(FFMUnsigned.class)) {
                throw new IllegalArgumentException("FFMCChar requires a plain byte: " + element);
            }
            return unsignedChar();
        }
        if (!element.isAnnotationPresent(FFMUnsigned.class)) {
            return false;
        }
        if (type != byte.class && type != short.class && type != int.class && type != long.class) {
            throw new IllegalArgumentException("FFMUnsigned requires an integer: " + element);
        }
        return true;
    }

    ValueLayout promote(ValueLayout layout, boolean upcallResult) {
        if (this == NONE || this == X64_SYSV || (this == X64_EXTEND && upcallResult)) {
            return layout;
        }
        if (layout == JAVA_BYTE) {
            return JAVA_INT;
        }
        if (layout == JAVA_SHORT) {
            return JAVA_CHAR;
        }
        return this == PPC64LE && layout == JAVA_INT ? JAVA_LONG : layout;
    }

    ValueLayout argumentLayout(List<MemoryLayout> arguments, int index) {
        var layout = (ValueLayout)arguments.get(index);
        if (this == X64_SYSV) {
            // The callee only uses the low bits. Keep the Java carriers and avoid the linker's zero-extension.
            return switch (layout) {
                case OfByte _ -> JAVA_BYTE;
                case OfShort _ -> JAVA_SHORT;
                default -> layout;
            };
        }
        var carrier = promote(layout, false);
        // Apple packs spilled fixed arguments using their actual size.
        return carrier != layout && this == APPLE_ARM64 && !inRegister(arguments, index) ? layout : carrier;
    }

    // Count x0-x7 only. The indirect result uses x8.
    private static boolean inRegister(List<MemoryLayout> arguments, int index) {
        var remaining = 8;
        for (var i = 0; i < index; i++) {
            var layout = arguments.get(i);
            if (layout instanceof GroupLayout group) {
                // Match the JDK AArch64 TypeClass. A homogeneous floating-point aggregate uses only FP registers,
                // even when it is larger than 16 bytes. Other large groups are passed by address.
                if (BCCall.hfaElement(group, 4) != null) {
                    continue;
                }
                remaining -= 16 < group.byteSize()
                    ? 1
                    : (int)((group.byteSize() + 7) / 8);
            } else if (!(layout instanceof OfFloat || layout instanceof OfDouble)) {
                remaining--;
            }
            if (remaining <= 0) {
                return false;
            }
        }
        return true;
    }

}
