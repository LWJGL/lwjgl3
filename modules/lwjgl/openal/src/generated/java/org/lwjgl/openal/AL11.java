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
import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

public class AL11 extends AL10 {

    public static final Binding $ = ffmGenerate(Binding.class, ALC.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("al")
    public interface Binding {
        void Listener3i(MemorySegment __functionAddress, int paramName, int value1, int value2, int value3);
        void Listener3iDirect(MemorySegment __functionAddress, @FFMPointer long context, int paramName, int value1, int value2, int value3);
        void GetListener3i(MemorySegment __functionAddress, int param, @FFMPointer long value1, @FFMPointer long value2, @FFMPointer long value3);
        void GetListener3iDirect(MemorySegment __functionAddress, @FFMPointer long context, int param, @FFMPointer long value1, @FFMPointer long value2, @FFMPointer long value3);
        void GetListeneriv(MemorySegment __functionAddress, int param, @FFMPointer long values);
        void GetListenerivDirect(MemorySegment __functionAddress, @FFMPointer long context, int param, @FFMPointer long values);
        void Source3i(MemorySegment __functionAddress, @FFMUnsigned int source, int paramName, int value1, int value2, int value3);
        void Source3iDirect(MemorySegment __functionAddress, @FFMPointer long context, @FFMUnsigned int source, int paramName, int value1, int value2, int value3);
        void GetSource3i(MemorySegment __functionAddress, @FFMUnsigned int source, int param, @FFMPointer long value1, @FFMPointer long value2, @FFMPointer long value3);
        void GetSource3iDirect(MemorySegment __functionAddress, @FFMPointer long context, @FFMUnsigned int source, int param, @FFMPointer long value1, @FFMPointer long value2, @FFMPointer long value3);
        void Listeneriv(MemorySegment __functionAddress, int listener, @FFMPointer long value);
        void ListenerivDirect(MemorySegment __functionAddress, @FFMPointer long context, int listener, @FFMPointer long value);
        void Sourceiv(MemorySegment __functionAddress, @FFMUnsigned int source, int paramName, @FFMPointer long value);
        void SourceivDirect(MemorySegment __functionAddress, @FFMPointer long context, @FFMUnsigned int source, int paramName, @FFMPointer long value);
        void Bufferf(MemorySegment __functionAddress, @FFMUnsigned int buffer, int paramName, float value);
        void BufferfDirect(MemorySegment __functionAddress, @FFMPointer long context, @FFMUnsigned int buffer, int paramName, float value);
        void Buffer3f(MemorySegment __functionAddress, @FFMUnsigned int buffer, int paramName, float value1, float value2, float value3);
        void Buffer3fDirect(MemorySegment __functionAddress, @FFMPointer long context, @FFMUnsigned int buffer, int paramName, float value1, float value2, float value3);
        void Bufferfv(MemorySegment __functionAddress, @FFMUnsigned int buffer, int paramName, @FFMPointer long value);
        void BufferfvDirect(MemorySegment __functionAddress, @FFMPointer long context, @FFMUnsigned int buffer, int paramName, @FFMPointer long value);
        void Bufferi(MemorySegment __functionAddress, @FFMUnsigned int buffer, int paramName, int value);
        void BufferiDirect(MemorySegment __functionAddress, @FFMPointer long context, @FFMUnsigned int buffer, int paramName, int value);
        void Buffer3i(MemorySegment __functionAddress, @FFMUnsigned int buffer, int paramName, int value1, int value2, int value3);
        void Buffer3iDirect(MemorySegment __functionAddress, @FFMPointer long context, @FFMUnsigned int buffer, int paramName, int value1, int value2, int value3);
        void Bufferiv(MemorySegment __functionAddress, @FFMUnsigned int buffer, int paramName, @FFMPointer long value);
        void BufferivDirect(MemorySegment __functionAddress, @FFMPointer long context, @FFMUnsigned int buffer, int paramName, @FFMPointer long value);
        void GetBuffer3i(MemorySegment __functionAddress, @FFMUnsigned int buffer, int param, @FFMPointer long value1, @FFMPointer long value2, @FFMPointer long value3);
        void GetBuffer3iDirect(MemorySegment __functionAddress, @FFMPointer long context, @FFMUnsigned int buffer, int param, @FFMPointer long value1, @FFMPointer long value2, @FFMPointer long value3);
        void GetBufferiv(MemorySegment __functionAddress, @FFMUnsigned int buffer, int param, @FFMPointer long values);
        void GetBufferivDirect(MemorySegment __functionAddress, @FFMPointer long context, @FFMUnsigned int buffer, int param, @FFMPointer long values);
        void GetBuffer3f(MemorySegment __functionAddress, @FFMUnsigned int buffer, int param, @FFMPointer long value1, @FFMPointer long value2, @FFMPointer long value3);
        void GetBuffer3fDirect(MemorySegment __functionAddress, @FFMPointer long context, @FFMUnsigned int buffer, int param, @FFMPointer long value1, @FFMPointer long value2, @FFMPointer long value3);
        void GetBufferfv(MemorySegment __functionAddress, @FFMUnsigned int buffer, int param, @FFMPointer long values);
        void GetBufferfvDirect(MemorySegment __functionAddress, @FFMPointer long context, @FFMUnsigned int buffer, int param, @FFMPointer long values);
        void SpeedOfSound(MemorySegment __functionAddress, float value);
        void SpeedOfSoundDirect(MemorySegment __functionAddress, @FFMPointer long context, float value);
    }

    public static final int
        AL_SEC_OFFSET                = 0x1024,
        AL_SAMPLE_OFFSET             = 0x1025,
        AL_BYTE_OFFSET               = 0x1026,
        AL_STATIC                    = 0x1028,
        AL_STREAMING                 = 0x1029,
        AL_UNDETERMINED              = 0x1030,
        AL_ILLEGAL_COMMAND           = 0xA004,
        AL_SPEED_OF_SOUND            = 0xC003,
        AL_LINEAR_DISTANCE           = 0xD003,
        AL_LINEAR_DISTANCE_CLAMPED   = 0xD004,
        AL_EXPONENT_DISTANCE         = 0xD005,
        AL_EXPONENT_DISTANCE_CLAMPED = 0xD006;

    protected AL11() {
        throw new UnsupportedOperationException();
    }

    // --- [ alListener3i ] ---

    /** {@code ALvoid alListener3i(ALenum paramName, ALint value1, ALint value2, ALint value3)} */
    public static @NativeType("ALvoid") void alListener3i(@NativeType("ALenum") int paramName, @NativeType("ALint") int value1, @NativeType("ALint") int value2, @NativeType("ALint") int value3) {
        var __functionAddress = AL.getICD().alListener3i;
        $.Listener3i(__functionAddress, paramName, value1, value2, value3);
    }

    // --- [ alListener3iDirect ] ---

    /** {@code ALvoid alListener3iDirect(ALCcontext * context, ALenum paramName, ALint value1, ALint value2, ALint value3)} */
    public static @NativeType("ALvoid") void alListener3iDirect(@NativeType("ALCcontext *") long context, @NativeType("ALenum") int paramName, @NativeType("ALint") int value1, @NativeType("ALint") int value2, @NativeType("ALint") int value3) {
        var __functionAddress = AL.getICD().alListener3iDirect;
        $.Listener3iDirect(__functionAddress, context, paramName, value1, value2, value3);
    }

    // --- [ alGetListener3i ] ---

    /** {@code ALvoid alGetListener3i(ALenum param, ALint * value1, ALint * value2, ALint * value3)} */
    public static void nalGetListener3i(int param, long value1, long value2, long value3) {
        var __functionAddress = AL.getICD().alGetListener3i;
        $.GetListener3i(__functionAddress, param, value1, value2, value3);
    }

    /** {@code ALvoid alGetListener3i(ALenum param, ALint * value1, ALint * value2, ALint * value3)} */
    public static @NativeType("ALvoid") void alGetListener3i(@NativeType("ALenum") int param, @NativeType("ALint *") IntBuffer value1, @NativeType("ALint *") IntBuffer value2, @NativeType("ALint *") IntBuffer value3) {
        if (CHECKS) {
            check(value1, 1);
            check(value2, 1);
            check(value3, 1);
        }
        nalGetListener3i(param, memAddress(value1), memAddress(value2), memAddress(value3));
    }

    // --- [ alGetListener3iDirect ] ---

    /** {@code ALvoid alGetListener3iDirect(ALCcontext * context, ALenum param, ALint * value1, ALint * value2, ALint * value3)} */
    public static void nalGetListener3iDirect(long context, int param, long value1, long value2, long value3) {
        var __functionAddress = AL.getICD().alGetListener3iDirect;
        $.GetListener3iDirect(__functionAddress, context, param, value1, value2, value3);
    }

    /** {@code ALvoid alGetListener3iDirect(ALCcontext * context, ALenum param, ALint * value1, ALint * value2, ALint * value3)} */
    public static @NativeType("ALvoid") void alGetListener3iDirect(@NativeType("ALCcontext *") long context, @NativeType("ALenum") int param, @NativeType("ALint *") IntBuffer value1, @NativeType("ALint *") IntBuffer value2, @NativeType("ALint *") IntBuffer value3) {
        if (CHECKS) {
            check(value1, 1);
            check(value2, 1);
            check(value3, 1);
        }
        nalGetListener3iDirect(context, param, memAddress(value1), memAddress(value2), memAddress(value3));
    }

    // --- [ alGetListeneriv ] ---

    /** {@code ALvoid alGetListeneriv(ALenum param, ALint * values)} */
    public static void nalGetListeneriv(int param, long values) {
        var __functionAddress = AL.getICD().alGetListeneriv;
        $.GetListeneriv(__functionAddress, param, values);
    }

    /** {@code ALvoid alGetListeneriv(ALenum param, ALint * values)} */
    public static @NativeType("ALvoid") void alGetListeneriv(@NativeType("ALenum") int param, @NativeType("ALint *") IntBuffer values) {
        if (CHECKS) {
            check(values, 1);
        }
        nalGetListeneriv(param, memAddress(values));
    }

    // --- [ alGetListenerivDirect ] ---

    /** {@code ALvoid alGetListenerivDirect(ALCcontext * context, ALenum param, ALint * values)} */
    public static void nalGetListenerivDirect(long context, int param, long values) {
        var __functionAddress = AL.getICD().alGetListenerivDirect;
        $.GetListenerivDirect(__functionAddress, context, param, values);
    }

    /** {@code ALvoid alGetListenerivDirect(ALCcontext * context, ALenum param, ALint * values)} */
    public static @NativeType("ALvoid") void alGetListenerivDirect(@NativeType("ALCcontext *") long context, @NativeType("ALenum") int param, @NativeType("ALint *") IntBuffer values) {
        if (CHECKS) {
            check(values, 1);
        }
        nalGetListenerivDirect(context, param, memAddress(values));
    }

    // --- [ alSource3i ] ---

    /** {@code ALvoid alSource3i(ALuint source, ALenum paramName, ALint value1, ALint value2, ALint value3)} */
    public static @NativeType("ALvoid") void alSource3i(@NativeType("ALuint") int source, @NativeType("ALenum") int paramName, @NativeType("ALint") int value1, @NativeType("ALint") int value2, @NativeType("ALint") int value3) {
        var __functionAddress = AL.getICD().alSource3i;
        $.Source3i(__functionAddress, source, paramName, value1, value2, value3);
    }

    // --- [ alSource3iDirect ] ---

    /** {@code ALvoid alSource3iDirect(ALCcontext * context, ALuint source, ALenum paramName, ALint value1, ALint value2, ALint value3)} */
    public static @NativeType("ALvoid") void alSource3iDirect(@NativeType("ALCcontext *") long context, @NativeType("ALuint") int source, @NativeType("ALenum") int paramName, @NativeType("ALint") int value1, @NativeType("ALint") int value2, @NativeType("ALint") int value3) {
        var __functionAddress = AL.getICD().alSource3iDirect;
        $.Source3iDirect(__functionAddress, context, source, paramName, value1, value2, value3);
    }

    // --- [ alGetSource3i ] ---

    /** {@code ALvoid alGetSource3i(ALuint source, ALenum param, ALint * value1, ALint * value2, ALint * value3)} */
    public static void nalGetSource3i(int source, int param, long value1, long value2, long value3) {
        var __functionAddress = AL.getICD().alGetSource3i;
        $.GetSource3i(__functionAddress, source, param, value1, value2, value3);
    }

    /** {@code ALvoid alGetSource3i(ALuint source, ALenum param, ALint * value1, ALint * value2, ALint * value3)} */
    public static @NativeType("ALvoid") void alGetSource3i(@NativeType("ALuint") int source, @NativeType("ALenum") int param, @NativeType("ALint *") IntBuffer value1, @NativeType("ALint *") IntBuffer value2, @NativeType("ALint *") IntBuffer value3) {
        if (CHECKS) {
            check(value1, 1);
            check(value2, 1);
            check(value3, 1);
        }
        nalGetSource3i(source, param, memAddress(value1), memAddress(value2), memAddress(value3));
    }

    // --- [ alGetSource3iDirect ] ---

    /** {@code ALvoid alGetSource3iDirect(ALCcontext * context, ALuint source, ALenum param, ALint * value1, ALint * value2, ALint * value3)} */
    public static void nalGetSource3iDirect(long context, int source, int param, long value1, long value2, long value3) {
        var __functionAddress = AL.getICD().alGetSource3iDirect;
        $.GetSource3iDirect(__functionAddress, context, source, param, value1, value2, value3);
    }

    /** {@code ALvoid alGetSource3iDirect(ALCcontext * context, ALuint source, ALenum param, ALint * value1, ALint * value2, ALint * value3)} */
    public static @NativeType("ALvoid") void alGetSource3iDirect(@NativeType("ALCcontext *") long context, @NativeType("ALuint") int source, @NativeType("ALenum") int param, @NativeType("ALint *") IntBuffer value1, @NativeType("ALint *") IntBuffer value2, @NativeType("ALint *") IntBuffer value3) {
        if (CHECKS) {
            check(value1, 1);
            check(value2, 1);
            check(value3, 1);
        }
        nalGetSource3iDirect(context, source, param, memAddress(value1), memAddress(value2), memAddress(value3));
    }

    // --- [ alListeneriv ] ---

    /** {@code ALvoid alListeneriv(ALenum listener, ALint const * value)} */
    public static void nalListeneriv(int listener, long value) {
        var __functionAddress = AL.getICD().alListeneriv;
        $.Listeneriv(__functionAddress, listener, value);
    }

    /** {@code ALvoid alListeneriv(ALenum listener, ALint const * value)} */
    public static @NativeType("ALvoid") void alListeneriv(@NativeType("ALenum") int listener, @NativeType("ALint const *") IntBuffer value) {
        if (CHECKS) {
            check(value, 1);
        }
        nalListeneriv(listener, memAddress(value));
    }

    // --- [ alListenerivDirect ] ---

    /** {@code ALvoid alListenerivDirect(ALCcontext * context, ALenum listener, ALint const * value)} */
    public static void nalListenerivDirect(long context, int listener, long value) {
        var __functionAddress = AL.getICD().alListenerivDirect;
        $.ListenerivDirect(__functionAddress, context, listener, value);
    }

    /** {@code ALvoid alListenerivDirect(ALCcontext * context, ALenum listener, ALint const * value)} */
    public static @NativeType("ALvoid") void alListenerivDirect(@NativeType("ALCcontext *") long context, @NativeType("ALenum") int listener, @NativeType("ALint const *") IntBuffer value) {
        if (CHECKS) {
            check(value, 1);
        }
        nalListenerivDirect(context, listener, memAddress(value));
    }

    // --- [ alSourceiv ] ---

    /** {@code ALvoid alSourceiv(ALuint source, ALenum paramName, ALint const * value)} */
    public static void nalSourceiv(int source, int paramName, long value) {
        var __functionAddress = AL.getICD().alSourceiv;
        $.Sourceiv(__functionAddress, source, paramName, value);
    }

    /** {@code ALvoid alSourceiv(ALuint source, ALenum paramName, ALint const * value)} */
    public static @NativeType("ALvoid") void alSourceiv(@NativeType("ALuint") int source, @NativeType("ALenum") int paramName, @NativeType("ALint const *") IntBuffer value) {
        if (CHECKS) {
            check(value, 1);
        }
        nalSourceiv(source, paramName, memAddress(value));
    }

    // --- [ alSourceivDirect ] ---

    /** {@code ALvoid alSourceivDirect(ALCcontext * context, ALuint source, ALenum paramName, ALint const * value)} */
    public static void nalSourceivDirect(long context, int source, int paramName, long value) {
        var __functionAddress = AL.getICD().alSourceivDirect;
        $.SourceivDirect(__functionAddress, context, source, paramName, value);
    }

    /** {@code ALvoid alSourceivDirect(ALCcontext * context, ALuint source, ALenum paramName, ALint const * value)} */
    public static @NativeType("ALvoid") void alSourceivDirect(@NativeType("ALCcontext *") long context, @NativeType("ALuint") int source, @NativeType("ALenum") int paramName, @NativeType("ALint const *") IntBuffer value) {
        if (CHECKS) {
            check(value, 1);
        }
        nalSourceivDirect(context, source, paramName, memAddress(value));
    }

    // --- [ alBufferf ] ---

    /** {@code ALvoid alBufferf(ALuint buffer, ALenum paramName, ALfloat value)} */
    public static @NativeType("ALvoid") void alBufferf(@NativeType("ALuint") int buffer, @NativeType("ALenum") int paramName, @NativeType("ALfloat") float value) {
        var __functionAddress = AL.getICD().alBufferf;
        $.Bufferf(__functionAddress, buffer, paramName, value);
    }

    // --- [ alBufferfDirect ] ---

    /** {@code ALvoid alBufferfDirect(ALCcontext * context, ALuint buffer, ALenum paramName, ALfloat value)} */
    public static @NativeType("ALvoid") void alBufferfDirect(@NativeType("ALCcontext *") long context, @NativeType("ALuint") int buffer, @NativeType("ALenum") int paramName, @NativeType("ALfloat") float value) {
        var __functionAddress = AL.getICD().alBufferfDirect;
        $.BufferfDirect(__functionAddress, context, buffer, paramName, value);
    }

    // --- [ alBuffer3f ] ---

    /** {@code ALvoid alBuffer3f(ALuint buffer, ALenum paramName, ALfloat value1, ALfloat value2, ALfloat value3)} */
    public static @NativeType("ALvoid") void alBuffer3f(@NativeType("ALuint") int buffer, @NativeType("ALenum") int paramName, @NativeType("ALfloat") float value1, @NativeType("ALfloat") float value2, @NativeType("ALfloat") float value3) {
        var __functionAddress = AL.getICD().alBuffer3f;
        $.Buffer3f(__functionAddress, buffer, paramName, value1, value2, value3);
    }

    // --- [ alBuffer3fDirect ] ---

    /** {@code ALvoid alBuffer3fDirect(ALCcontext * context, ALuint buffer, ALenum paramName, ALfloat value1, ALfloat value2, ALfloat value3)} */
    public static @NativeType("ALvoid") void alBuffer3fDirect(@NativeType("ALCcontext *") long context, @NativeType("ALuint") int buffer, @NativeType("ALenum") int paramName, @NativeType("ALfloat") float value1, @NativeType("ALfloat") float value2, @NativeType("ALfloat") float value3) {
        var __functionAddress = AL.getICD().alBuffer3fDirect;
        $.Buffer3fDirect(__functionAddress, context, buffer, paramName, value1, value2, value3);
    }

    // --- [ alBufferfv ] ---

    /** {@code ALvoid alBufferfv(ALuint buffer, ALenum paramName, ALfloat const * value)} */
    public static void nalBufferfv(int buffer, int paramName, long value) {
        var __functionAddress = AL.getICD().alBufferfv;
        $.Bufferfv(__functionAddress, buffer, paramName, value);
    }

    /** {@code ALvoid alBufferfv(ALuint buffer, ALenum paramName, ALfloat const * value)} */
    public static @NativeType("ALvoid") void alBufferfv(@NativeType("ALuint") int buffer, @NativeType("ALenum") int paramName, @NativeType("ALfloat const *") FloatBuffer value) {
        if (CHECKS) {
            check(value, 1);
        }
        nalBufferfv(buffer, paramName, memAddress(value));
    }

    // --- [ alBufferfvDirect ] ---

    /** {@code ALvoid alBufferfvDirect(ALCcontext * context, ALuint buffer, ALenum paramName, ALfloat const * value)} */
    public static void nalBufferfvDirect(long context, int buffer, int paramName, long value) {
        var __functionAddress = AL.getICD().alBufferfvDirect;
        $.BufferfvDirect(__functionAddress, context, buffer, paramName, value);
    }

    /** {@code ALvoid alBufferfvDirect(ALCcontext * context, ALuint buffer, ALenum paramName, ALfloat const * value)} */
    public static @NativeType("ALvoid") void alBufferfvDirect(@NativeType("ALCcontext *") long context, @NativeType("ALuint") int buffer, @NativeType("ALenum") int paramName, @NativeType("ALfloat const *") FloatBuffer value) {
        if (CHECKS) {
            check(value, 1);
        }
        nalBufferfvDirect(context, buffer, paramName, memAddress(value));
    }

    // --- [ alBufferi ] ---

    /** {@code ALvoid alBufferi(ALuint buffer, ALenum paramName, ALint value)} */
    public static @NativeType("ALvoid") void alBufferi(@NativeType("ALuint") int buffer, @NativeType("ALenum") int paramName, @NativeType("ALint") int value) {
        var __functionAddress = AL.getICD().alBufferi;
        $.Bufferi(__functionAddress, buffer, paramName, value);
    }

    // --- [ alBufferiDirect ] ---

    /** {@code ALvoid alBufferiDirect(ALCcontext * context, ALuint buffer, ALenum paramName, ALint value)} */
    public static @NativeType("ALvoid") void alBufferiDirect(@NativeType("ALCcontext *") long context, @NativeType("ALuint") int buffer, @NativeType("ALenum") int paramName, @NativeType("ALint") int value) {
        var __functionAddress = AL.getICD().alBufferiDirect;
        $.BufferiDirect(__functionAddress, context, buffer, paramName, value);
    }

    // --- [ alBuffer3i ] ---

    /** {@code ALvoid alBuffer3i(ALuint buffer, ALenum paramName, ALint value1, ALint value2, ALint value3)} */
    public static @NativeType("ALvoid") void alBuffer3i(@NativeType("ALuint") int buffer, @NativeType("ALenum") int paramName, @NativeType("ALint") int value1, @NativeType("ALint") int value2, @NativeType("ALint") int value3) {
        var __functionAddress = AL.getICD().alBuffer3i;
        $.Buffer3i(__functionAddress, buffer, paramName, value1, value2, value3);
    }

    // --- [ alBuffer3iDirect ] ---

    /** {@code ALvoid alBuffer3iDirect(ALCcontext * context, ALuint buffer, ALenum paramName, ALint value1, ALint value2, ALint value3)} */
    public static @NativeType("ALvoid") void alBuffer3iDirect(@NativeType("ALCcontext *") long context, @NativeType("ALuint") int buffer, @NativeType("ALenum") int paramName, @NativeType("ALint") int value1, @NativeType("ALint") int value2, @NativeType("ALint") int value3) {
        var __functionAddress = AL.getICD().alBuffer3iDirect;
        $.Buffer3iDirect(__functionAddress, context, buffer, paramName, value1, value2, value3);
    }

    // --- [ alBufferiv ] ---

    /** {@code ALvoid alBufferiv(ALuint buffer, ALenum paramName, ALint const * value)} */
    public static void nalBufferiv(int buffer, int paramName, long value) {
        var __functionAddress = AL.getICD().alBufferiv;
        $.Bufferiv(__functionAddress, buffer, paramName, value);
    }

    /** {@code ALvoid alBufferiv(ALuint buffer, ALenum paramName, ALint const * value)} */
    public static @NativeType("ALvoid") void alBufferiv(@NativeType("ALuint") int buffer, @NativeType("ALenum") int paramName, @NativeType("ALint const *") IntBuffer value) {
        if (CHECKS) {
            check(value, 1);
        }
        nalBufferiv(buffer, paramName, memAddress(value));
    }

    // --- [ alBufferivDirect ] ---

    /** {@code ALvoid alBufferivDirect(ALCcontext * context, ALuint buffer, ALenum paramName, ALint const * value)} */
    public static void nalBufferivDirect(long context, int buffer, int paramName, long value) {
        var __functionAddress = AL.getICD().alBufferivDirect;
        $.BufferivDirect(__functionAddress, context, buffer, paramName, value);
    }

    /** {@code ALvoid alBufferivDirect(ALCcontext * context, ALuint buffer, ALenum paramName, ALint const * value)} */
    public static @NativeType("ALvoid") void alBufferivDirect(@NativeType("ALCcontext *") long context, @NativeType("ALuint") int buffer, @NativeType("ALenum") int paramName, @NativeType("ALint const *") IntBuffer value) {
        if (CHECKS) {
            check(value, 1);
        }
        nalBufferivDirect(context, buffer, paramName, memAddress(value));
    }

    // --- [ alGetBuffer3i ] ---

    /** {@code ALvoid alGetBuffer3i(ALuint buffer, ALenum param, ALint * value1, ALint * value2, ALint * value3)} */
    public static void nalGetBuffer3i(int buffer, int param, long value1, long value2, long value3) {
        var __functionAddress = AL.getICD().alGetBuffer3i;
        $.GetBuffer3i(__functionAddress, buffer, param, value1, value2, value3);
    }

    /** {@code ALvoid alGetBuffer3i(ALuint buffer, ALenum param, ALint * value1, ALint * value2, ALint * value3)} */
    public static @NativeType("ALvoid") void alGetBuffer3i(@NativeType("ALuint") int buffer, @NativeType("ALenum") int param, @NativeType("ALint *") IntBuffer value1, @NativeType("ALint *") IntBuffer value2, @NativeType("ALint *") IntBuffer value3) {
        if (CHECKS) {
            check(value1, 1);
            check(value2, 1);
            check(value3, 1);
        }
        nalGetBuffer3i(buffer, param, memAddress(value1), memAddress(value2), memAddress(value3));
    }

    // --- [ alGetBuffer3iDirect ] ---

    /** {@code ALvoid alGetBuffer3iDirect(ALCcontext * context, ALuint buffer, ALenum param, ALint * value1, ALint * value2, ALint * value3)} */
    public static void nalGetBuffer3iDirect(long context, int buffer, int param, long value1, long value2, long value3) {
        var __functionAddress = AL.getICD().alGetBuffer3iDirect;
        $.GetBuffer3iDirect(__functionAddress, context, buffer, param, value1, value2, value3);
    }

    /** {@code ALvoid alGetBuffer3iDirect(ALCcontext * context, ALuint buffer, ALenum param, ALint * value1, ALint * value2, ALint * value3)} */
    public static @NativeType("ALvoid") void alGetBuffer3iDirect(@NativeType("ALCcontext *") long context, @NativeType("ALuint") int buffer, @NativeType("ALenum") int param, @NativeType("ALint *") IntBuffer value1, @NativeType("ALint *") IntBuffer value2, @NativeType("ALint *") IntBuffer value3) {
        if (CHECKS) {
            check(value1, 1);
            check(value2, 1);
            check(value3, 1);
        }
        nalGetBuffer3iDirect(context, buffer, param, memAddress(value1), memAddress(value2), memAddress(value3));
    }

    // --- [ alGetBufferiv ] ---

    /** {@code ALvoid alGetBufferiv(ALuint buffer, ALenum param, ALint * values)} */
    public static void nalGetBufferiv(int buffer, int param, long values) {
        var __functionAddress = AL.getICD().alGetBufferiv;
        $.GetBufferiv(__functionAddress, buffer, param, values);
    }

    /** {@code ALvoid alGetBufferiv(ALuint buffer, ALenum param, ALint * values)} */
    public static @NativeType("ALvoid") void alGetBufferiv(@NativeType("ALuint") int buffer, @NativeType("ALenum") int param, @NativeType("ALint *") IntBuffer values) {
        if (CHECKS) {
            check(values, 1);
        }
        nalGetBufferiv(buffer, param, memAddress(values));
    }

    // --- [ alGetBufferivDirect ] ---

    /** {@code ALvoid alGetBufferivDirect(ALCcontext * context, ALuint buffer, ALenum param, ALint * values)} */
    public static void nalGetBufferivDirect(long context, int buffer, int param, long values) {
        var __functionAddress = AL.getICD().alGetBufferivDirect;
        $.GetBufferivDirect(__functionAddress, context, buffer, param, values);
    }

    /** {@code ALvoid alGetBufferivDirect(ALCcontext * context, ALuint buffer, ALenum param, ALint * values)} */
    public static @NativeType("ALvoid") void alGetBufferivDirect(@NativeType("ALCcontext *") long context, @NativeType("ALuint") int buffer, @NativeType("ALenum") int param, @NativeType("ALint *") IntBuffer values) {
        if (CHECKS) {
            check(values, 1);
        }
        nalGetBufferivDirect(context, buffer, param, memAddress(values));
    }

    // --- [ alGetBuffer3f ] ---

    /** {@code ALvoid alGetBuffer3f(ALuint buffer, ALenum param, ALfloat * value1, ALfloat * value2, ALfloat * value3)} */
    public static void nalGetBuffer3f(int buffer, int param, long value1, long value2, long value3) {
        var __functionAddress = AL.getICD().alGetBuffer3f;
        $.GetBuffer3f(__functionAddress, buffer, param, value1, value2, value3);
    }

    /** {@code ALvoid alGetBuffer3f(ALuint buffer, ALenum param, ALfloat * value1, ALfloat * value2, ALfloat * value3)} */
    public static @NativeType("ALvoid") void alGetBuffer3f(@NativeType("ALuint") int buffer, @NativeType("ALenum") int param, @NativeType("ALfloat *") FloatBuffer value1, @NativeType("ALfloat *") FloatBuffer value2, @NativeType("ALfloat *") FloatBuffer value3) {
        if (CHECKS) {
            check(value1, 1);
            check(value2, 1);
            check(value3, 1);
        }
        nalGetBuffer3f(buffer, param, memAddress(value1), memAddress(value2), memAddress(value3));
    }

    // --- [ alGetBuffer3fDirect ] ---

    /** {@code ALvoid alGetBuffer3fDirect(ALCcontext * context, ALuint buffer, ALenum param, ALfloat * value1, ALfloat * value2, ALfloat * value3)} */
    public static void nalGetBuffer3fDirect(long context, int buffer, int param, long value1, long value2, long value3) {
        var __functionAddress = AL.getICD().alGetBuffer3fDirect;
        $.GetBuffer3fDirect(__functionAddress, context, buffer, param, value1, value2, value3);
    }

    /** {@code ALvoid alGetBuffer3fDirect(ALCcontext * context, ALuint buffer, ALenum param, ALfloat * value1, ALfloat * value2, ALfloat * value3)} */
    public static @NativeType("ALvoid") void alGetBuffer3fDirect(@NativeType("ALCcontext *") long context, @NativeType("ALuint") int buffer, @NativeType("ALenum") int param, @NativeType("ALfloat *") FloatBuffer value1, @NativeType("ALfloat *") FloatBuffer value2, @NativeType("ALfloat *") FloatBuffer value3) {
        if (CHECKS) {
            check(value1, 1);
            check(value2, 1);
            check(value3, 1);
        }
        nalGetBuffer3fDirect(context, buffer, param, memAddress(value1), memAddress(value2), memAddress(value3));
    }

    // --- [ alGetBufferfv ] ---

    /** {@code ALvoid alGetBufferfv(ALuint buffer, ALenum param, ALfloat * values)} */
    public static void nalGetBufferfv(int buffer, int param, long values) {
        var __functionAddress = AL.getICD().alGetBufferfv;
        $.GetBufferfv(__functionAddress, buffer, param, values);
    }

    /** {@code ALvoid alGetBufferfv(ALuint buffer, ALenum param, ALfloat * values)} */
    public static @NativeType("ALvoid") void alGetBufferfv(@NativeType("ALuint") int buffer, @NativeType("ALenum") int param, @NativeType("ALfloat *") FloatBuffer values) {
        if (CHECKS) {
            check(values, 1);
        }
        nalGetBufferfv(buffer, param, memAddress(values));
    }

    // --- [ alGetBufferfvDirect ] ---

    /** {@code ALvoid alGetBufferfvDirect(ALCcontext * context, ALuint buffer, ALenum param, ALfloat * values)} */
    public static void nalGetBufferfvDirect(long context, int buffer, int param, long values) {
        var __functionAddress = AL.getICD().alGetBufferfvDirect;
        $.GetBufferfvDirect(__functionAddress, context, buffer, param, values);
    }

    /** {@code ALvoid alGetBufferfvDirect(ALCcontext * context, ALuint buffer, ALenum param, ALfloat * values)} */
    public static @NativeType("ALvoid") void alGetBufferfvDirect(@NativeType("ALCcontext *") long context, @NativeType("ALuint") int buffer, @NativeType("ALenum") int param, @NativeType("ALfloat *") FloatBuffer values) {
        if (CHECKS) {
            check(values, 1);
        }
        nalGetBufferfvDirect(context, buffer, param, memAddress(values));
    }

    // --- [ alSpeedOfSound ] ---

    /** {@code ALvoid alSpeedOfSound(ALfloat value)} */
    public static @NativeType("ALvoid") void alSpeedOfSound(@NativeType("ALfloat") float value) {
        var __functionAddress = AL.getICD().alSpeedOfSound;
        $.SpeedOfSound(__functionAddress, value);
    }

    // --- [ alSpeedOfSoundDirect ] ---

    /** {@code ALvoid alSpeedOfSoundDirect(ALCcontext * context, ALfloat value)} */
    public static @NativeType("ALvoid") void alSpeedOfSoundDirect(@NativeType("ALCcontext *") long context, @NativeType("ALfloat") float value) {
        var __functionAddress = AL.getICD().alSpeedOfSoundDirect;
        $.SpeedOfSoundDirect(__functionAddress, context, value);
    }

}