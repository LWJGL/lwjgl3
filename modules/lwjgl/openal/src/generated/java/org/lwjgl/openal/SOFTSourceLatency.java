/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.openal;

import java.lang.foreign.*;
import java.nio.*;

import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.Checks.*;
import static org.lwjgl.system.MemoryStack.*;
import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

public class SOFTSourceLatency {

    public static final Binding $ = ffmGenerate(Binding.class, ALC.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("al")
    public interface Binding {
        void SourcedSOFT(MemorySegment __functionAddress, @FFMUnsigned int source, int param, double value);
        void SourcedDirectSOFT(MemorySegment __functionAddress, @FFMPointer long context, @FFMUnsigned int source, int param, double value);
        void Source3dSOFT(MemorySegment __functionAddress, @FFMUnsigned int source, int param, double value1, double value2, double value3);
        void Source3dDirectSOFT(MemorySegment __functionAddress, @FFMPointer long context, @FFMUnsigned int source, int param, double value1, double value2, double value3);
        void SourcedvSOFT(MemorySegment __functionAddress, @FFMUnsigned int source, int param, @FFMPointer long value);
        void SourcedvDirectSOFT(MemorySegment __functionAddress, @FFMPointer long context, @FFMUnsigned int source, int param, @FFMPointer long value);
        void GetSourcedSOFT(MemorySegment __functionAddress, @FFMUnsigned int source, int param, @FFMPointer long value);
        void GetSourcedDirectSOFT(MemorySegment __functionAddress, @FFMPointer long context, @FFMUnsigned int source, int param, @FFMPointer long value);
        void GetSource3dSOFT(MemorySegment __functionAddress, @FFMUnsigned int source, int param, @FFMPointer long value1, @FFMPointer long value2, @FFMPointer long value3);
        void GetSource3dDirectSOFT(MemorySegment __functionAddress, @FFMPointer long context, @FFMUnsigned int source, int param, @FFMPointer long value1, @FFMPointer long value2, @FFMPointer long value3);
        void GetSourcedvSOFT(MemorySegment __functionAddress, @FFMUnsigned int source, int param, @FFMPointer long values);
        void GetSourcedvDirectSOFT(MemorySegment __functionAddress, @FFMPointer long context, @FFMUnsigned int source, int param, @FFMPointer long values);
        void Sourcei64SOFT(MemorySegment __functionAddress, @FFMUnsigned int source, int param, long value);
        void Sourcei64DirectSOFT(MemorySegment __functionAddress, @FFMPointer long context, @FFMUnsigned int source, int param, long value);
        void Source3i64SOFT(MemorySegment __functionAddress, @FFMUnsigned int source, int param, long value1, long value2, long value3);
        void Source3i64DirectSOFT(MemorySegment __functionAddress, @FFMPointer long context, @FFMUnsigned int source, int param, long value1, long value2, long value3);
        void Sourcei64vSOFT(MemorySegment __functionAddress, @FFMUnsigned int source, int param, @FFMPointer long values);
        void Sourcei64vDirectSOFT(MemorySegment __functionAddress, @FFMPointer long context, @FFMUnsigned int source, int param, @FFMPointer long values);
        void GetSourcei64SOFT(MemorySegment __functionAddress, @FFMUnsigned int source, int param, @FFMPointer long value);
        void GetSourcei64DirectSOFT(MemorySegment __functionAddress, @FFMPointer long context, @FFMUnsigned int source, int param, @FFMPointer long value);
        void GetSource3i64SOFT(MemorySegment __functionAddress, @FFMUnsigned int source, int param, @FFMPointer long value1, @FFMPointer long value2, @FFMPointer long value3);
        void GetSource3i64DirectSOFT(MemorySegment __functionAddress, @FFMPointer long context, @FFMUnsigned int source, int param, @FFMPointer long value1, @FFMPointer long value2, @FFMPointer long value3);
        void GetSourcei64vSOFT(MemorySegment __functionAddress, @FFMUnsigned int source, int param, @FFMPointer long values);
        void GetSourcei64vDirectSOFT(MemorySegment __functionAddress, @FFMPointer long context, @FFMUnsigned int source, int param, @FFMPointer long values);
    }

    public static final int AL_SAMPLE_OFFSET_LATENCY_SOFT = 0x1200;

    public static final int AL_SEC_OFFSET_LATENCY_SOFT = 0x1201;

    protected SOFTSourceLatency() {
        throw new UnsupportedOperationException();
    }

    // --- [ alSourcedSOFT ] ---

    /** {@code ALvoid alSourcedSOFT(ALuint source, ALenum param, ALdouble value)} */
    public static @NativeType("ALvoid") void alSourcedSOFT(@NativeType("ALuint") int source, @NativeType("ALenum") int param, @NativeType("ALdouble") double value) {
        var __functionAddress = AL.getICD().alSourcedSOFT;
        $.SourcedSOFT(__functionAddress, source, param, value);
    }

    // --- [ alSourcedDirectSOFT ] ---

    /** {@code ALvoid alSourcedDirectSOFT(ALCcontext * context, ALuint source, ALenum param, ALdouble value)} */
    public static @NativeType("ALvoid") void alSourcedDirectSOFT(@NativeType("ALCcontext *") long context, @NativeType("ALuint") int source, @NativeType("ALenum") int param, @NativeType("ALdouble") double value) {
        var __functionAddress = AL.getICD().alSourcedDirectSOFT;
        $.SourcedDirectSOFT(__functionAddress, context, source, param, value);
    }

    // --- [ alSource3dSOFT ] ---

    /** {@code ALvoid alSource3dSOFT(ALuint source, ALenum param, ALdouble value1, ALdouble value2, ALdouble value3)} */
    public static @NativeType("ALvoid") void alSource3dSOFT(@NativeType("ALuint") int source, @NativeType("ALenum") int param, @NativeType("ALdouble") double value1, @NativeType("ALdouble") double value2, @NativeType("ALdouble") double value3) {
        var __functionAddress = AL.getICD().alSource3dSOFT;
        $.Source3dSOFT(__functionAddress, source, param, value1, value2, value3);
    }

    // --- [ alSource3dDirectSOFT ] ---

    /** {@code ALvoid alSource3dDirectSOFT(ALCcontext * context, ALuint source, ALenum param, ALdouble value1, ALdouble value2, ALdouble value3)} */
    public static @NativeType("ALvoid") void alSource3dDirectSOFT(@NativeType("ALCcontext *") long context, @NativeType("ALuint") int source, @NativeType("ALenum") int param, @NativeType("ALdouble") double value1, @NativeType("ALdouble") double value2, @NativeType("ALdouble") double value3) {
        var __functionAddress = AL.getICD().alSource3dDirectSOFT;
        $.Source3dDirectSOFT(__functionAddress, context, source, param, value1, value2, value3);
    }

    // --- [ alSourcedvSOFT ] ---

    /** {@code ALvoid alSourcedvSOFT(ALuint source, ALenum param, ALdouble const * value)} */
    public static void nalSourcedvSOFT(int source, int param, long value) {
        var __functionAddress = AL.getICD().alSourcedvSOFT;
        $.SourcedvSOFT(__functionAddress, source, param, value);
    }

    /** {@code ALvoid alSourcedvSOFT(ALuint source, ALenum param, ALdouble const * value)} */
    public static @NativeType("ALvoid") void alSourcedvSOFT(@NativeType("ALuint") int source, @NativeType("ALenum") int param, @NativeType("ALdouble const *") DoubleBuffer value) {
        if (CHECKS) {
            check(value, 1);
        }
        nalSourcedvSOFT(source, param, memAddress(value));
    }

    // --- [ alSourcedvDirectSOFT ] ---

    /** {@code ALvoid alSourcedvDirectSOFT(ALCcontext * context, ALuint source, ALenum param, ALdouble const * value)} */
    public static void nalSourcedvDirectSOFT(long context, int source, int param, long value) {
        var __functionAddress = AL.getICD().alSourcedvDirectSOFT;
        $.SourcedvDirectSOFT(__functionAddress, context, source, param, value);
    }

    /** {@code ALvoid alSourcedvDirectSOFT(ALCcontext * context, ALuint source, ALenum param, ALdouble const * value)} */
    public static @NativeType("ALvoid") void alSourcedvDirectSOFT(@NativeType("ALCcontext *") long context, @NativeType("ALuint") int source, @NativeType("ALenum") int param, @NativeType("ALdouble const *") DoubleBuffer value) {
        if (CHECKS) {
            check(value, 1);
        }
        nalSourcedvDirectSOFT(context, source, param, memAddress(value));
    }

    // --- [ alGetSourcedSOFT ] ---

    /** {@code ALvoid alGetSourcedSOFT(ALuint source, ALenum param, ALdouble * value)} */
    public static void nalGetSourcedSOFT(int source, int param, long value) {
        var __functionAddress = AL.getICD().alGetSourcedSOFT;
        $.GetSourcedSOFT(__functionAddress, source, param, value);
    }

    /** {@code ALvoid alGetSourcedSOFT(ALuint source, ALenum param, ALdouble * value)} */
    public static @NativeType("ALvoid") void alGetSourcedSOFT(@NativeType("ALuint") int source, @NativeType("ALenum") int param, @NativeType("ALdouble *") DoubleBuffer value) {
        if (CHECKS) {
            check(value, 1);
        }
        nalGetSourcedSOFT(source, param, memAddress(value));
    }

    /** {@code ALvoid alGetSourcedSOFT(ALuint source, ALenum param, ALdouble * value)} */
    public static @NativeType("ALvoid") double alGetSourcedSOFT(@NativeType("ALuint") int source, @NativeType("ALenum") int param) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            var value = stack.callocDouble(1);
            nalGetSourcedSOFT(source, param, memAddress(value));
            return value.get(0);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ alGetSourcedDirectSOFT ] ---

    /** {@code ALvoid alGetSourcedDirectSOFT(ALCcontext * context, ALuint source, ALenum param, ALdouble * value)} */
    public static void nalGetSourcedDirectSOFT(long context, int source, int param, long value) {
        var __functionAddress = AL.getICD().alGetSourcedDirectSOFT;
        $.GetSourcedDirectSOFT(__functionAddress, context, source, param, value);
    }

    /** {@code ALvoid alGetSourcedDirectSOFT(ALCcontext * context, ALuint source, ALenum param, ALdouble * value)} */
    public static @NativeType("ALvoid") void alGetSourcedDirectSOFT(@NativeType("ALCcontext *") long context, @NativeType("ALuint") int source, @NativeType("ALenum") int param, @NativeType("ALdouble *") DoubleBuffer value) {
        if (CHECKS) {
            check(value, 1);
        }
        nalGetSourcedDirectSOFT(context, source, param, memAddress(value));
    }

    /** {@code ALvoid alGetSourcedDirectSOFT(ALCcontext * context, ALuint source, ALenum param, ALdouble * value)} */
    public static @NativeType("ALvoid") double alGetSourcedDirectSOFT(@NativeType("ALCcontext *") long context, @NativeType("ALuint") int source, @NativeType("ALenum") int param) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            var value = stack.callocDouble(1);
            nalGetSourcedDirectSOFT(context, source, param, memAddress(value));
            return value.get(0);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ alGetSource3dSOFT ] ---

    /** {@code ALvoid alGetSource3dSOFT(ALuint source, ALenum param, ALdouble * value1, ALdouble * value2, ALdouble * value3)} */
    public static void nalGetSource3dSOFT(int source, int param, long value1, long value2, long value3) {
        var __functionAddress = AL.getICD().alGetSource3dSOFT;
        $.GetSource3dSOFT(__functionAddress, source, param, value1, value2, value3);
    }

    /** {@code ALvoid alGetSource3dSOFT(ALuint source, ALenum param, ALdouble * value1, ALdouble * value2, ALdouble * value3)} */
    public static @NativeType("ALvoid") void alGetSource3dSOFT(@NativeType("ALuint") int source, @NativeType("ALenum") int param, @NativeType("ALdouble *") DoubleBuffer value1, @NativeType("ALdouble *") DoubleBuffer value2, @NativeType("ALdouble *") DoubleBuffer value3) {
        if (CHECKS) {
            check(value1, 1);
            check(value2, 1);
            check(value3, 1);
        }
        nalGetSource3dSOFT(source, param, memAddress(value1), memAddress(value2), memAddress(value3));
    }

    // --- [ alGetSource3dDirectSOFT ] ---

    /** {@code ALvoid alGetSource3dDirectSOFT(ALCcontext * context, ALuint source, ALenum param, ALdouble * value1, ALdouble * value2, ALdouble * value3)} */
    public static void nalGetSource3dDirectSOFT(long context, int source, int param, long value1, long value2, long value3) {
        var __functionAddress = AL.getICD().alGetSource3dDirectSOFT;
        $.GetSource3dDirectSOFT(__functionAddress, context, source, param, value1, value2, value3);
    }

    /** {@code ALvoid alGetSource3dDirectSOFT(ALCcontext * context, ALuint source, ALenum param, ALdouble * value1, ALdouble * value2, ALdouble * value3)} */
    public static @NativeType("ALvoid") void alGetSource3dDirectSOFT(@NativeType("ALCcontext *") long context, @NativeType("ALuint") int source, @NativeType("ALenum") int param, @NativeType("ALdouble *") DoubleBuffer value1, @NativeType("ALdouble *") DoubleBuffer value2, @NativeType("ALdouble *") DoubleBuffer value3) {
        if (CHECKS) {
            check(value1, 1);
            check(value2, 1);
            check(value3, 1);
        }
        nalGetSource3dDirectSOFT(context, source, param, memAddress(value1), memAddress(value2), memAddress(value3));
    }

    // --- [ alGetSourcedvSOFT ] ---

    /** {@code ALvoid alGetSourcedvSOFT(ALuint source, ALenum param, ALdouble * values)} */
    public static void nalGetSourcedvSOFT(int source, int param, long values) {
        var __functionAddress = AL.getICD().alGetSourcedvSOFT;
        $.GetSourcedvSOFT(__functionAddress, source, param, values);
    }

    /** {@code ALvoid alGetSourcedvSOFT(ALuint source, ALenum param, ALdouble * values)} */
    public static @NativeType("ALvoid") void alGetSourcedvSOFT(@NativeType("ALuint") int source, @NativeType("ALenum") int param, @NativeType("ALdouble *") DoubleBuffer values) {
        if (CHECKS) {
            check(values, 1);
        }
        nalGetSourcedvSOFT(source, param, memAddress(values));
    }

    // --- [ alGetSourcedvDirectSOFT ] ---

    /** {@code ALvoid alGetSourcedvDirectSOFT(ALCcontext * context, ALuint source, ALenum param, ALdouble * values)} */
    public static void nalGetSourcedvDirectSOFT(long context, int source, int param, long values) {
        var __functionAddress = AL.getICD().alGetSourcedvDirectSOFT;
        $.GetSourcedvDirectSOFT(__functionAddress, context, source, param, values);
    }

    /** {@code ALvoid alGetSourcedvDirectSOFT(ALCcontext * context, ALuint source, ALenum param, ALdouble * values)} */
    public static @NativeType("ALvoid") void alGetSourcedvDirectSOFT(@NativeType("ALCcontext *") long context, @NativeType("ALuint") int source, @NativeType("ALenum") int param, @NativeType("ALdouble *") DoubleBuffer values) {
        if (CHECKS) {
            check(values, 1);
        }
        nalGetSourcedvDirectSOFT(context, source, param, memAddress(values));
    }

    // --- [ alSourcei64SOFT ] ---

    /** {@code ALvoid alSourcei64SOFT(ALuint source, ALenum param, ALint64SOFT value)} */
    public static @NativeType("ALvoid") void alSourcei64SOFT(@NativeType("ALuint") int source, @NativeType("ALenum") int param, @NativeType("ALint64SOFT") long value) {
        var __functionAddress = AL.getICD().alSourcei64SOFT;
        $.Sourcei64SOFT(__functionAddress, source, param, value);
    }

    // --- [ alSourcei64DirectSOFT ] ---

    /** {@code ALvoid alSourcei64DirectSOFT(ALCcontext * context, ALuint source, ALenum param, ALint64SOFT value)} */
    public static @NativeType("ALvoid") void alSourcei64DirectSOFT(@NativeType("ALCcontext *") long context, @NativeType("ALuint") int source, @NativeType("ALenum") int param, @NativeType("ALint64SOFT") long value) {
        var __functionAddress = AL.getICD().alSourcei64DirectSOFT;
        $.Sourcei64DirectSOFT(__functionAddress, context, source, param, value);
    }

    // --- [ alSource3i64SOFT ] ---

    /** {@code ALvoid alSource3i64SOFT(ALuint source, ALenum param, ALint64SOFT value1, ALint64SOFT value2, ALint64SOFT value3)} */
    public static @NativeType("ALvoid") void alSource3i64SOFT(@NativeType("ALuint") int source, @NativeType("ALenum") int param, @NativeType("ALint64SOFT") long value1, @NativeType("ALint64SOFT") long value2, @NativeType("ALint64SOFT") long value3) {
        var __functionAddress = AL.getICD().alSource3i64SOFT;
        $.Source3i64SOFT(__functionAddress, source, param, value1, value2, value3);
    }

    // --- [ alSource3i64DirectSOFT ] ---

    /** {@code ALvoid alSource3i64DirectSOFT(ALCcontext * context, ALuint source, ALenum param, ALint64SOFT value1, ALint64SOFT value2, ALint64SOFT value3)} */
    public static @NativeType("ALvoid") void alSource3i64DirectSOFT(@NativeType("ALCcontext *") long context, @NativeType("ALuint") int source, @NativeType("ALenum") int param, @NativeType("ALint64SOFT") long value1, @NativeType("ALint64SOFT") long value2, @NativeType("ALint64SOFT") long value3) {
        var __functionAddress = AL.getICD().alSource3i64DirectSOFT;
        $.Source3i64DirectSOFT(__functionAddress, context, source, param, value1, value2, value3);
    }

    // --- [ alSourcei64vSOFT ] ---

    /** {@code ALvoid alSourcei64vSOFT(ALuint source, ALenum param, ALint64SOFT const * values)} */
    public static void nalSourcei64vSOFT(int source, int param, long values) {
        var __functionAddress = AL.getICD().alSourcei64vSOFT;
        $.Sourcei64vSOFT(__functionAddress, source, param, values);
    }

    /** {@code ALvoid alSourcei64vSOFT(ALuint source, ALenum param, ALint64SOFT const * values)} */
    public static @NativeType("ALvoid") void alSourcei64vSOFT(@NativeType("ALuint") int source, @NativeType("ALenum") int param, @NativeType("ALint64SOFT const *") LongBuffer values) {
        if (CHECKS) {
            check(values, 1);
        }
        nalSourcei64vSOFT(source, param, memAddress(values));
    }

    // --- [ alSourcei64vDirectSOFT ] ---

    /** {@code ALvoid alSourcei64vDirectSOFT(ALCcontext * context, ALuint source, ALenum param, ALint64SOFT const * values)} */
    public static void nalSourcei64vDirectSOFT(long context, int source, int param, long values) {
        var __functionAddress = AL.getICD().alSourcei64vDirectSOFT;
        $.Sourcei64vDirectSOFT(__functionAddress, context, source, param, values);
    }

    /** {@code ALvoid alSourcei64vDirectSOFT(ALCcontext * context, ALuint source, ALenum param, ALint64SOFT const * values)} */
    public static @NativeType("ALvoid") void alSourcei64vDirectSOFT(@NativeType("ALCcontext *") long context, @NativeType("ALuint") int source, @NativeType("ALenum") int param, @NativeType("ALint64SOFT const *") LongBuffer values) {
        if (CHECKS) {
            check(values, 1);
        }
        nalSourcei64vDirectSOFT(context, source, param, memAddress(values));
    }

    // --- [ alGetSourcei64SOFT ] ---

    /** {@code ALvoid alGetSourcei64SOFT(ALuint source, ALenum param, ALint64SOFT * value)} */
    public static void nalGetSourcei64SOFT(int source, int param, long value) {
        var __functionAddress = AL.getICD().alGetSourcei64SOFT;
        $.GetSourcei64SOFT(__functionAddress, source, param, value);
    }

    /** {@code ALvoid alGetSourcei64SOFT(ALuint source, ALenum param, ALint64SOFT * value)} */
    public static @NativeType("ALvoid") void alGetSourcei64SOFT(@NativeType("ALuint") int source, @NativeType("ALenum") int param, @NativeType("ALint64SOFT *") LongBuffer value) {
        if (CHECKS) {
            check(value, 1);
        }
        nalGetSourcei64SOFT(source, param, memAddress(value));
    }

    /** {@code ALvoid alGetSourcei64SOFT(ALuint source, ALenum param, ALint64SOFT * value)} */
    public static @NativeType("ALvoid") long alGetSourcei64SOFT(@NativeType("ALuint") int source, @NativeType("ALenum") int param) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            var value = stack.callocLong(1);
            nalGetSourcei64SOFT(source, param, memAddress(value));
            return value.get(0);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ alGetSourcei64DirectSOFT ] ---

    /** {@code ALvoid alGetSourcei64DirectSOFT(ALCcontext * context, ALuint source, ALenum param, ALint64SOFT * value)} */
    public static void nalGetSourcei64DirectSOFT(long context, int source, int param, long value) {
        var __functionAddress = AL.getICD().alGetSourcei64DirectSOFT;
        $.GetSourcei64DirectSOFT(__functionAddress, context, source, param, value);
    }

    /** {@code ALvoid alGetSourcei64DirectSOFT(ALCcontext * context, ALuint source, ALenum param, ALint64SOFT * value)} */
    public static @NativeType("ALvoid") void alGetSourcei64DirectSOFT(@NativeType("ALCcontext *") long context, @NativeType("ALuint") int source, @NativeType("ALenum") int param, @NativeType("ALint64SOFT *") LongBuffer value) {
        if (CHECKS) {
            check(value, 1);
        }
        nalGetSourcei64DirectSOFT(context, source, param, memAddress(value));
    }

    /** {@code ALvoid alGetSourcei64DirectSOFT(ALCcontext * context, ALuint source, ALenum param, ALint64SOFT * value)} */
    public static @NativeType("ALvoid") long alGetSourcei64DirectSOFT(@NativeType("ALCcontext *") long context, @NativeType("ALuint") int source, @NativeType("ALenum") int param) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            var value = stack.callocLong(1);
            nalGetSourcei64DirectSOFT(context, source, param, memAddress(value));
            return value.get(0);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ alGetSource3i64SOFT ] ---

    /** {@code ALvoid alGetSource3i64SOFT(ALuint source, ALenum param, ALint64SOFT * value1, ALint64SOFT * value2, ALint64SOFT * value3)} */
    public static void nalGetSource3i64SOFT(int source, int param, long value1, long value2, long value3) {
        var __functionAddress = AL.getICD().alGetSource3i64SOFT;
        $.GetSource3i64SOFT(__functionAddress, source, param, value1, value2, value3);
    }

    /** {@code ALvoid alGetSource3i64SOFT(ALuint source, ALenum param, ALint64SOFT * value1, ALint64SOFT * value2, ALint64SOFT * value3)} */
    public static @NativeType("ALvoid") void alGetSource3i64SOFT(@NativeType("ALuint") int source, @NativeType("ALenum") int param, @NativeType("ALint64SOFT *") LongBuffer value1, @NativeType("ALint64SOFT *") LongBuffer value2, @NativeType("ALint64SOFT *") LongBuffer value3) {
        if (CHECKS) {
            check(value1, 1);
            check(value2, 1);
            check(value3, 1);
        }
        nalGetSource3i64SOFT(source, param, memAddress(value1), memAddress(value2), memAddress(value3));
    }

    // --- [ alGetSource3i64DirectSOFT ] ---

    /** {@code ALvoid alGetSource3i64DirectSOFT(ALCcontext * context, ALuint source, ALenum param, ALint64SOFT * value1, ALint64SOFT * value2, ALint64SOFT * value3)} */
    public static void nalGetSource3i64DirectSOFT(long context, int source, int param, long value1, long value2, long value3) {
        var __functionAddress = AL.getICD().alGetSource3i64DirectSOFT;
        $.GetSource3i64DirectSOFT(__functionAddress, context, source, param, value1, value2, value3);
    }

    /** {@code ALvoid alGetSource3i64DirectSOFT(ALCcontext * context, ALuint source, ALenum param, ALint64SOFT * value1, ALint64SOFT * value2, ALint64SOFT * value3)} */
    public static @NativeType("ALvoid") void alGetSource3i64DirectSOFT(@NativeType("ALCcontext *") long context, @NativeType("ALuint") int source, @NativeType("ALenum") int param, @NativeType("ALint64SOFT *") LongBuffer value1, @NativeType("ALint64SOFT *") LongBuffer value2, @NativeType("ALint64SOFT *") LongBuffer value3) {
        if (CHECKS) {
            check(value1, 1);
            check(value2, 1);
            check(value3, 1);
        }
        nalGetSource3i64DirectSOFT(context, source, param, memAddress(value1), memAddress(value2), memAddress(value3));
    }

    // --- [ alGetSourcei64vSOFT ] ---

    /** {@code ALvoid alGetSourcei64vSOFT(ALuint source, ALenum param, ALint64SOFT * values)} */
    public static void nalGetSourcei64vSOFT(int source, int param, long values) {
        var __functionAddress = AL.getICD().alGetSourcei64vSOFT;
        $.GetSourcei64vSOFT(__functionAddress, source, param, values);
    }

    /** {@code ALvoid alGetSourcei64vSOFT(ALuint source, ALenum param, ALint64SOFT * values)} */
    public static @NativeType("ALvoid") void alGetSourcei64vSOFT(@NativeType("ALuint") int source, @NativeType("ALenum") int param, @NativeType("ALint64SOFT *") LongBuffer values) {
        if (CHECKS) {
            check(values, 1);
        }
        nalGetSourcei64vSOFT(source, param, memAddress(values));
    }

    // --- [ alGetSourcei64vDirectSOFT ] ---

    /** {@code ALvoid alGetSourcei64vDirectSOFT(ALCcontext * context, ALuint source, ALenum param, ALint64SOFT * values)} */
    public static void nalGetSourcei64vDirectSOFT(long context, int source, int param, long values) {
        var __functionAddress = AL.getICD().alGetSourcei64vDirectSOFT;
        $.GetSourcei64vDirectSOFT(__functionAddress, context, source, param, values);
    }

    /** {@code ALvoid alGetSourcei64vDirectSOFT(ALCcontext * context, ALuint source, ALenum param, ALint64SOFT * values)} */
    public static @NativeType("ALvoid") void alGetSourcei64vDirectSOFT(@NativeType("ALCcontext *") long context, @NativeType("ALuint") int source, @NativeType("ALenum") int param, @NativeType("ALint64SOFT *") LongBuffer values) {
        if (CHECKS) {
            check(values, 1);
        }
        nalGetSourcei64vDirectSOFT(context, source, param, memAddress(values));
    }

}