/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 */
package org.lwjgl.system.ffm;

import org.lwjgl.system.*;
import org.lwjgl.system.Platform.*;

import java.lang.annotation.*;
import java.lang.foreign.*;

/**
 * Marks an integer parameter or return value as unsigned.
 *
 * <p>On JDK 28 and later, LWJGL uses unsigned layouts from {@link Linker#canonicalLayouts()} when available, with the exception described
 * below for Linux and FreeBSD x64. The linker handles extension for arguments and callback results. The {@link FunctionDescriptor} retains
 * the native integer widths.</p>
 *
 * <p>On JDK 25 to 27 without unsigned layouts, LWJGL uses the fallback promotions described below.</p>
 *
 * <p>The Java signature retains the original bit pattern. When an unsigned value is widened, e.g. a 32-bit {@link FFMCLong} read into a Java {@code long}
 * or a {@link FFMReturn.Size} used as an allocation size, it is zero-extended. Native storage layouts are unaffected.</p>
 *
 * <h2>Clang compatibility on Linux and FreeBSD x64</h2>
 *
 * <p>The x86-64 System V ABI leaves the upper bits of narrow integer arguments unspecified. GCC accepts this. Clang before version 24 can assume
 * that the caller has already extended the argument to 32 bits. For example, a native function that widens an unsigned byte may see
 * {@code 0xFFFFFF80} instead of {@code 0x00000080} when Java passes {@code (byte)128}.</p>
 *
 * <p>Clang 24 introduces <a href="https://clang.llvm.org/docs/ReleaseNotes.html#abi-changes-in-this-version">{@code -msmall-int-abi-compat}</a>
 * on these targets. The mode used to compile the native library determines whether it requires caller extension.</p>
 * <ul>
 *     <li>{@code both} (default) extends arguments as a caller and accepts unspecified upper bits as a callee.</li>
 *     <li>{@code platform} allows unspecified upper bits in both directions, like GCC.</li>
 *     <li>{@code clang-23} extends arguments as a caller and assumes extension as a callee, like earlier Clang versions.</li>
 * </ul>
 *
 * <p>Enable {@link Configuration#FFM_CLANG_SMALLINT_ABI_COMPAT} if any library requires the old convention, including libraries built with
 * {@code -msmall-int-abi-compat=clang-23}. It defaults to {@code false} on Linux x64 for GCC and {@code true} on FreeBSD x64 for older Clang
 * binaries. Set it before using any other LWJGL class. It applies to all FFM downcalls and is safe with GCC and newer Clang as well.</p>
 *
 * <p>When enabled, LWJGL uses canonical unsigned layouts for {@code uint8_t} and {@code uint16_t} arguments so the linker zero-extends them,
 * or promotes them as described below if those layouts are unavailable. When disabled, LWJGL uses {@link ValueLayout#JAVA_BYTE} and
 * {@link ValueLayout#JAVA_SHORT} on every JDK to avoid redundant caller-side zero-extension. Callback signatures and return values are unaffected.</p>
 *
 * <h2>Fallback carrier selection</h2>
 *
 * <p>LWJGL masks an unsigned byte to an {@link ValueLayout#JAVA_INT int} and casts an unsigned short to a
 * {@link ValueLayout#JAVA_CHAR char}, which FFM zero-extends. The default promotions for fixed downcall arguments depend on the target ABI.</p>
 * <ul>
 *     <li>{@link Platform#LINUX}
 *      <ul>
 *          <li>{@link Architecture#PPC64LE}: {@code uint8_t=JAVA_INT, uint16_t=JAVA_CHAR, uint32_t=JAVA_LONG}</li>
 *          <li>{@link Architecture#RISCV64}: {@code uint8_t=JAVA_INT, uint16_t=JAVA_CHAR}</li>
 *      </ul>
 *     </li>
 *     <li>{@link Platform#FREEBSD} {@link Architecture#X64}: {@code uint8_t=JAVA_INT, uint16_t=JAVA_CHAR}</li>
 *     <li>{@link Platform#MACOSX}
 *      <ul>
 *          <li>{@link Architecture#X64}: {@code uint8_t=JAVA_INT, uint16_t=JAVA_CHAR}</li>
 *          <li>{@link Architecture#ARM64}: {@code uint8_t=JAVA_INT, uint16_t=JAVA_CHAR} (only if passed in a register)</li>
 *      </ul>
 *     </li>
 * </ul>
 *
 * <p>All other targets, including Windows and Linux ARM64, use the original carriers by default. The Clang compatibility option affects only
 * {@code uint8_t} and {@code uint16_t} downcall arguments on Linux x64 and FreeBSD x64.</p>
 *
 * <p>On macOS AArch64, spilled fixed arguments are tightly packed on the stack and zero-extended by the callee. Variadic arguments must already have the
 * C default argument promotions described by {@link FFMFirstVariadicArg}.</p>
 *
 * <p>Callback results use the same promotions on Linux PPC64LE, Linux RISCV64 and macOS ARM64. Other ABIs require no callback return conversion.</p>
 */
@Target({ElementType.METHOD, ElementType.PARAMETER})
@Retention(RetentionPolicy.RUNTIME)
public @interface FFMUnsigned {
}
