/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.openal;

import org.jspecify.annotations.*;

import java.lang.foreign.*;
import java.nio.*;

import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.Checks.*;
import static org.lwjgl.system.MemoryStack.*;
import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

public class AL10 {

    public static final Binding $ = ffmGenerate(Binding.class, ALC.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("al")
    public interface Binding {
        int GetError(MemorySegment __functionAddress);
        int GetErrorDirect(MemorySegment __functionAddress, @FFMPointer long context);
        void Enable(MemorySegment __functionAddress, int target);
        void EnableDirect(MemorySegment __functionAddress, @FFMPointer long context, int target);
        void Disable(MemorySegment __functionAddress, int target);
        void DisableDirect(MemorySegment __functionAddress, @FFMPointer long context, int target);
        boolean IsEnabled(MemorySegment __functionAddress, int target);
        boolean IsEnabledDirect(MemorySegment __functionAddress, @FFMPointer long context, int target);
        boolean GetBoolean(MemorySegment __functionAddress, int paramName);
        boolean GetBooleanDirect(MemorySegment __functionAddress, @FFMPointer long context, int paramName);
        int GetInteger(MemorySegment __functionAddress, int paramName);
        int GetIntegerDirect(MemorySegment __functionAddress, @FFMPointer long context, int paramName);
        float GetFloat(MemorySegment __functionAddress, int paramName);
        float GetFloatDirect(MemorySegment __functionAddress, @FFMPointer long context, int paramName);
        double GetDouble(MemorySegment __functionAddress, int paramName);
        double GetDoubleDirect(MemorySegment __functionAddress, @FFMPointer long context, int paramName);
        void GetBooleanv(MemorySegment __functionAddress, int paramName, @FFMPointer long dest);
        void GetBooleanvDirect(MemorySegment __functionAddress, @FFMPointer long context, int paramName, @FFMPointer long dest);
        void GetIntegerv(MemorySegment __functionAddress, int paramName, @FFMPointer long dest);
        void GetIntegervDirect(MemorySegment __functionAddress, @FFMPointer long context, int paramName, @FFMPointer long dest);
        void GetFloatv(MemorySegment __functionAddress, int paramName, @FFMPointer long dest);
        void GetFloatvDirect(MemorySegment __functionAddress, @FFMPointer long context, int paramName, @FFMPointer long dest);
        void GetDoublev(MemorySegment __functionAddress, int paramName, @FFMPointer long dest);
        void GetDoublevDirect(MemorySegment __functionAddress, @FFMPointer long context, int paramName, @FFMPointer long dest);
        @FFMPointer long GetString(MemorySegment __functionAddress, int paramName);
        @FFMPointer long GetStringDirect(MemorySegment __functionAddress, @FFMPointer long context, int paramName);
        void DistanceModel(MemorySegment __functionAddress, int modelName);
        void DistanceModelDirect(MemorySegment __functionAddress, @FFMPointer long context, int modelName);
        void DopplerFactor(MemorySegment __functionAddress, float dopplerFactor);
        void DopplerFactorDirect(MemorySegment __functionAddress, @FFMPointer long context, float dopplerFactor);
        void DopplerVelocity(MemorySegment __functionAddress, float dopplerVelocity);
        void Listenerf(MemorySegment __functionAddress, int paramName, float value);
        void ListenerfDirect(MemorySegment __functionAddress, @FFMPointer long context, int paramName, float value);
        void Listeneri(MemorySegment __functionAddress, int paramName, int values);
        void ListeneriDirect(MemorySegment __functionAddress, @FFMPointer long context, int paramName, int values);
        void Listener3f(MemorySegment __functionAddress, int paramName, float value1, float value2, float value3);
        void Listener3fDirect(MemorySegment __functionAddress, @FFMPointer long context, int paramName, float value1, float value2, float value3);
        void Listenerfv(MemorySegment __functionAddress, int paramName, @FFMPointer long values);
        void ListenerfvDirect(MemorySegment __functionAddress, @FFMPointer long context, int paramName, @FFMPointer long values);
        void GetListenerf(MemorySegment __functionAddress, int paramName, @FFMPointer long value);
        void GetListenerfDirect(MemorySegment __functionAddress, @FFMPointer long context, int paramName, @FFMPointer long value);
        void GetListeneri(MemorySegment __functionAddress, int paramName, @FFMPointer long value);
        void GetListeneriDirect(MemorySegment __functionAddress, @FFMPointer long context, int paramName, @FFMPointer long value);
        void GetListener3f(MemorySegment __functionAddress, int paramName, @FFMPointer long value1, @FFMPointer long value2, @FFMPointer long value3);
        void GetListener3fDirect(MemorySegment __functionAddress, @FFMPointer long context, int paramName, @FFMPointer long value1, @FFMPointer long value2, @FFMPointer long value3);
        void GetListenerfv(MemorySegment __functionAddress, int paramName, @FFMPointer long values);
        void GetListenerfvDirect(MemorySegment __functionAddress, @FFMPointer long context, int paramName, @FFMPointer long values);
        void GenSources(MemorySegment __functionAddress, int n, @FFMPointer long srcNames);
        void GenSourcesDirect(MemorySegment __functionAddress, @FFMPointer long context, int n, @FFMPointer long srcNames);
        void DeleteSources(MemorySegment __functionAddress, int n, @FFMPointer long sources);
        void DeleteSourcesDirect(MemorySegment __functionAddress, @FFMPointer long context, int n, @FFMPointer long sources);
        boolean IsSource(MemorySegment __functionAddress, @FFMUnsigned int sourceName);
        boolean IsSourceDirect(MemorySegment __functionAddress, @FFMPointer long context, @FFMUnsigned int sourceName);
        void Sourcef(MemorySegment __functionAddress, @FFMUnsigned int source, int param, float value);
        void SourcefDirect(MemorySegment __functionAddress, @FFMPointer long context, @FFMUnsigned int source, int param, float value);
        void Source3f(MemorySegment __functionAddress, @FFMUnsigned int source, int param, float v1, float v2, float v3);
        void Source3fDirect(MemorySegment __functionAddress, @FFMPointer long context, @FFMUnsigned int source, int param, float v1, float v2, float v3);
        void Sourcefv(MemorySegment __functionAddress, @FFMUnsigned int source, int param, @FFMPointer long values);
        void SourcefvDirect(MemorySegment __functionAddress, @FFMPointer long context, @FFMUnsigned int source, int param, @FFMPointer long values);
        void Sourcei(MemorySegment __functionAddress, @FFMUnsigned int source, int param, int value);
        void SourceiDirect(MemorySegment __functionAddress, @FFMPointer long context, @FFMUnsigned int source, int param, int value);
        void GetSourcef(MemorySegment __functionAddress, @FFMUnsigned int source, int param, @FFMPointer long value);
        void GetSourcefDirect(MemorySegment __functionAddress, @FFMPointer long context, @FFMUnsigned int source, int param, @FFMPointer long value);
        void GetSource3f(MemorySegment __functionAddress, @FFMUnsigned int source, int param, @FFMPointer long v1, @FFMPointer long v2, @FFMPointer long v3);
        void GetSource3fDirect(MemorySegment __functionAddress, @FFMPointer long context, @FFMUnsigned int source, int param, @FFMPointer long v1, @FFMPointer long v2, @FFMPointer long v3);
        void GetSourcefv(MemorySegment __functionAddress, @FFMUnsigned int source, int param, @FFMPointer long values);
        void GetSourcefvDirect(MemorySegment __functionAddress, @FFMPointer long context, @FFMUnsigned int source, int param, @FFMPointer long values);
        void GetSourcei(MemorySegment __functionAddress, @FFMUnsigned int source, int param, @FFMPointer long value);
        void GetSourceiDirect(MemorySegment __functionAddress, @FFMPointer long context, @FFMUnsigned int source, int param, @FFMPointer long value);
        void GetSourceiv(MemorySegment __functionAddress, @FFMUnsigned int source, int param, @FFMPointer long values);
        void GetSourceivDirect(MemorySegment __functionAddress, @FFMPointer long context, @FFMUnsigned int source, int param, @FFMPointer long values);
        void SourceQueueBuffers(MemorySegment __functionAddress, @FFMUnsigned int sourceName, int numBuffers, @FFMPointer long bufferNames);
        void SourceQueueBuffersDirect(MemorySegment __functionAddress, @FFMPointer long context, @FFMUnsigned int sourceName, int numBuffers, @FFMPointer long bufferNames);
        void SourceUnqueueBuffers(MemorySegment __functionAddress, @FFMUnsigned int sourceName, int numEntries, @FFMPointer long bufferNames);
        void SourceUnqueueBuffersDirect(MemorySegment __functionAddress, @FFMPointer long context, @FFMUnsigned int sourceName, int numEntries, @FFMPointer long bufferNames);
        void SourcePlay(MemorySegment __functionAddress, @FFMUnsigned int source);
        void SourcePlayDirect(MemorySegment __functionAddress, @FFMPointer long context, @FFMUnsigned int source);
        void SourcePause(MemorySegment __functionAddress, @FFMUnsigned int source);
        void SourcePauseDirect(MemorySegment __functionAddress, @FFMPointer long context, @FFMUnsigned int source);
        void SourceStop(MemorySegment __functionAddress, @FFMUnsigned int source);
        void SourceStopDirect(MemorySegment __functionAddress, @FFMPointer long context, @FFMUnsigned int source);
        void SourceRewind(MemorySegment __functionAddress, @FFMUnsigned int source);
        void SourceRewindDirect(MemorySegment __functionAddress, @FFMPointer long context, @FFMUnsigned int source);
        void SourcePlayv(MemorySegment __functionAddress, int n, @FFMPointer long sources);
        void SourcePlayvDirect(MemorySegment __functionAddress, @FFMPointer long context, int n, @FFMPointer long sources);
        void SourcePausev(MemorySegment __functionAddress, int n, @FFMPointer long sources);
        void SourcePausevDirect(MemorySegment __functionAddress, @FFMPointer long context, int n, @FFMPointer long sources);
        void SourceStopv(MemorySegment __functionAddress, int n, @FFMPointer long sources);
        void SourceStopvDirect(MemorySegment __functionAddress, @FFMPointer long context, int n, @FFMPointer long sources);
        void SourceRewindv(MemorySegment __functionAddress, int n, @FFMPointer long sources);
        void SourceRewindvDirect(MemorySegment __functionAddress, @FFMPointer long context, int n, @FFMPointer long sources);
        void GenBuffers(MemorySegment __functionAddress, int n, @FFMPointer long bufferNames);
        void GenBuffersDirect(MemorySegment __functionAddress, @FFMPointer long context, int n, @FFMPointer long bufferNames);
        void DeleteBuffers(MemorySegment __functionAddress, int n, @FFMPointer long bufferNames);
        void DeleteBuffersDirect(MemorySegment __functionAddress, @FFMPointer long context, int n, @FFMPointer long bufferNames);
        boolean IsBuffer(MemorySegment __functionAddress, @FFMUnsigned int bufferName);
        boolean IsBufferDirect(MemorySegment __functionAddress, @FFMPointer long context, @FFMUnsigned int bufferName);
        void GetBufferf(MemorySegment __functionAddress, @FFMUnsigned int bufferName, int paramName, @FFMPointer long value);
        void GetBufferfDirect(MemorySegment __functionAddress, @FFMPointer long context, @FFMUnsigned int bufferName, int paramName, @FFMPointer long value);
        void GetBufferi(MemorySegment __functionAddress, @FFMUnsigned int bufferName, int paramName, @FFMPointer long value);
        void GetBufferiDirect(MemorySegment __functionAddress, @FFMPointer long context, @FFMUnsigned int bufferName, int paramName, @FFMPointer long value);
        void BufferData(MemorySegment __functionAddress, @FFMUnsigned int bufferName, int format, @FFMPointer long data, int size, int frequency);
        void BufferDataDirect(MemorySegment __functionAddress, @FFMPointer long context, @FFMUnsigned int bufferName, int format, @FFMPointer long data, int size, int frequency);
        int GetEnumValue(MemorySegment __functionAddress, @FFMPointer long enumName);
        int GetEnumValueDirect(MemorySegment __functionAddress, @FFMPointer long context, @FFMPointer long enumName);
        @FFMPointer long GetProcAddress(MemorySegment __functionAddress, @FFMPointer long funcName);
        @FFMPointer long GetProcAddressDirect(MemorySegment __functionAddress, @FFMPointer long context, @FFMPointer long funcName);
        boolean IsExtensionPresent(MemorySegment __functionAddress, @FFMPointer long extName);
        boolean IsExtensionPresentDirect(MemorySegment __functionAddress, @FFMPointer long context, @FFMPointer long extName);
    }

    public static final int
        AL_INVALID = 0xFFFFFFFF,
        AL_NONE    = 0x0,
        AL_FALSE   = 0x0,
        AL_TRUE    = 0x1;

    public static final int
        AL_NO_ERROR          = 0x0,
        AL_INVALID_NAME      = 0xA001,
        AL_INVALID_ENUM      = 0xA002,
        AL_INVALID_VALUE     = 0xA003,
        AL_INVALID_OPERATION = 0xA004,
        AL_OUT_OF_MEMORY     = 0xA005;

    public static final int
        AL_DOPPLER_FACTOR = 0xC000,
        AL_DISTANCE_MODEL = 0xD000;

    public static final int
        AL_VENDOR     = 0xB001,
        AL_VERSION    = 0xB002,
        AL_RENDERER   = 0xB003,
        AL_EXTENSIONS = 0xB004;

    public static final int
        AL_INVERSE_DISTANCE         = 0xD001,
        AL_INVERSE_DISTANCE_CLAMPED = 0xD002;

    public static final int
        AL_SOURCE_ABSOLUTE = 0x201,
        AL_SOURCE_RELATIVE = 0x202;

    public static final int
        AL_POSITION = 0x1004,
        AL_VELOCITY = 0x1006,
        AL_GAIN     = 0x100A;

    public static final int
        AL_CONE_INNER_ANGLE = 0x1001,
        AL_CONE_OUTER_ANGLE = 0x1002,
        AL_PITCH            = 0x1003,
        AL_DIRECTION        = 0x1005,
        AL_LOOPING          = 0x1007,
        AL_BUFFER           = 0x1009,
        AL_SOURCE_STATE     = 0x1010,
        AL_CONE_OUTER_GAIN  = 0x1022,
        AL_SOURCE_TYPE      = 0x1027;

    public static final int
        AL_INITIAL = 0x1011,
        AL_PLAYING = 0x1012,
        AL_PAUSED  = 0x1013,
        AL_STOPPED = 0x1014;

    public static final int AL_ORIENTATION = 0x100F;

    public static final int
        AL_BUFFERS_QUEUED    = 0x1015,
        AL_BUFFERS_PROCESSED = 0x1016;

    public static final int
        AL_MIN_GAIN = 0x100D,
        AL_MAX_GAIN = 0x100E;

    public static final int
        AL_REFERENCE_DISTANCE = 0x1020,
        AL_ROLLOFF_FACTOR     = 0x1021,
        AL_MAX_DISTANCE       = 0x1023;

    public static final int
        AL_FREQUENCY = 0x2001,
        AL_BITS      = 0x2002,
        AL_CHANNELS  = 0x2003,
        AL_SIZE      = 0x2004;

    public static final int
        AL_FORMAT_MONO8    = 0x1100,
        AL_FORMAT_MONO16   = 0x1101,
        AL_FORMAT_STEREO8  = 0x1102,
        AL_FORMAT_STEREO16 = 0x1103;

    public static final int
        AL_UNUSED    = 0x2010,
        AL_PENDING   = 0x2011,
        AL_PROCESSED = 0x2012;

    protected AL10() {
        throw new UnsupportedOperationException();
    }

    // --- [ alGetError ] ---

    /** {@code ALenum alGetError(void)} */
    public static @NativeType("ALenum") int alGetError() {
        var __functionAddress = AL.getICD().alGetError;
        return $.GetError(__functionAddress);
    }

    // --- [ alGetErrorDirect ] ---

    /** {@code ALenum alGetErrorDirect(ALCcontext * context)} */
    public static @NativeType("ALenum") int alGetErrorDirect(@NativeType("ALCcontext *") long context) {
        var __functionAddress = AL.getICD().alGetErrorDirect;
        return $.GetErrorDirect(__functionAddress, context);
    }

    // --- [ alEnable ] ---

    /** {@code ALvoid alEnable(ALenum target)} */
    public static @NativeType("ALvoid") void alEnable(@NativeType("ALenum") int target) {
        var __functionAddress = AL.getICD().alEnable;
        $.Enable(__functionAddress, target);
    }

    // --- [ alEnableDirect ] ---

    /** {@code ALvoid alEnableDirect(ALCcontext * context, ALenum target)} */
    public static @NativeType("ALvoid") void alEnableDirect(@NativeType("ALCcontext *") long context, @NativeType("ALenum") int target) {
        var __functionAddress = AL.getICD().alEnableDirect;
        $.EnableDirect(__functionAddress, context, target);
    }

    // --- [ alDisable ] ---

    /** {@code ALvoid alDisable(ALenum target)} */
    public static @NativeType("ALvoid") void alDisable(@NativeType("ALenum") int target) {
        var __functionAddress = AL.getICD().alDisable;
        $.Disable(__functionAddress, target);
    }

    // --- [ alDisableDirect ] ---

    /** {@code ALvoid alDisableDirect(ALCcontext * context, ALenum target)} */
    public static @NativeType("ALvoid") void alDisableDirect(@NativeType("ALCcontext *") long context, @NativeType("ALenum") int target) {
        var __functionAddress = AL.getICD().alDisableDirect;
        $.DisableDirect(__functionAddress, context, target);
    }

    // --- [ alIsEnabled ] ---

    /** {@code ALboolean alIsEnabled(ALenum target)} */
    public static @NativeType("ALboolean") boolean alIsEnabled(@NativeType("ALenum") int target) {
        var __functionAddress = AL.getICD().alIsEnabled;
        return $.IsEnabled(__functionAddress, target);
    }

    // --- [ alIsEnabledDirect ] ---

    /** {@code ALboolean alIsEnabledDirect(ALCcontext * context, ALenum target)} */
    public static @NativeType("ALboolean") boolean alIsEnabledDirect(@NativeType("ALCcontext *") long context, @NativeType("ALenum") int target) {
        var __functionAddress = AL.getICD().alIsEnabledDirect;
        return $.IsEnabledDirect(__functionAddress, context, target);
    }

    // --- [ alGetBoolean ] ---

    /** {@code ALboolean alGetBoolean(ALenum paramName)} */
    public static @NativeType("ALboolean") boolean alGetBoolean(@NativeType("ALenum") int paramName) {
        var __functionAddress = AL.getICD().alGetBoolean;
        return $.GetBoolean(__functionAddress, paramName);
    }

    // --- [ alGetBooleanDirect ] ---

    /** {@code ALboolean alGetBooleanDirect(ALCcontext * context, ALenum paramName)} */
    public static @NativeType("ALboolean") boolean alGetBooleanDirect(@NativeType("ALCcontext *") long context, @NativeType("ALenum") int paramName) {
        var __functionAddress = AL.getICD().alGetBooleanDirect;
        return $.GetBooleanDirect(__functionAddress, context, paramName);
    }

    // --- [ alGetInteger ] ---

    /** {@code ALint alGetInteger(ALenum paramName)} */
    public static @NativeType("ALint") int alGetInteger(@NativeType("ALenum") int paramName) {
        var __functionAddress = AL.getICD().alGetInteger;
        return $.GetInteger(__functionAddress, paramName);
    }

    // --- [ alGetIntegerDirect ] ---

    /** {@code ALint alGetIntegerDirect(ALCcontext * context, ALenum paramName)} */
    public static @NativeType("ALint") int alGetIntegerDirect(@NativeType("ALCcontext *") long context, @NativeType("ALenum") int paramName) {
        var __functionAddress = AL.getICD().alGetIntegerDirect;
        return $.GetIntegerDirect(__functionAddress, context, paramName);
    }

    // --- [ alGetFloat ] ---

    /** {@code ALfloat alGetFloat(ALenum paramName)} */
    public static @NativeType("ALfloat") float alGetFloat(@NativeType("ALenum") int paramName) {
        var __functionAddress = AL.getICD().alGetFloat;
        return $.GetFloat(__functionAddress, paramName);
    }

    // --- [ alGetFloatDirect ] ---

    /** {@code ALfloat alGetFloatDirect(ALCcontext * context, ALenum paramName)} */
    public static @NativeType("ALfloat") float alGetFloatDirect(@NativeType("ALCcontext *") long context, @NativeType("ALenum") int paramName) {
        var __functionAddress = AL.getICD().alGetFloatDirect;
        return $.GetFloatDirect(__functionAddress, context, paramName);
    }

    // --- [ alGetDouble ] ---

    /** {@code ALdouble alGetDouble(ALenum paramName)} */
    public static @NativeType("ALdouble") double alGetDouble(@NativeType("ALenum") int paramName) {
        var __functionAddress = AL.getICD().alGetDouble;
        return $.GetDouble(__functionAddress, paramName);
    }

    // --- [ alGetDoubleDirect ] ---

    /** {@code ALdouble alGetDoubleDirect(ALCcontext * context, ALenum paramName)} */
    public static @NativeType("ALdouble") double alGetDoubleDirect(@NativeType("ALCcontext *") long context, @NativeType("ALenum") int paramName) {
        var __functionAddress = AL.getICD().alGetDoubleDirect;
        return $.GetDoubleDirect(__functionAddress, context, paramName);
    }

    // --- [ alGetBooleanv ] ---

    /** {@code ALvoid alGetBooleanv(ALenum paramName, ALboolean * dest)} */
    public static void nalGetBooleanv(int paramName, long dest) {
        var __functionAddress = AL.getICD().alGetBooleanv;
        $.GetBooleanv(__functionAddress, paramName, dest);
    }

    /** {@code ALvoid alGetBooleanv(ALenum paramName, ALboolean * dest)} */
    public static @NativeType("ALvoid") void alGetBooleanv(@NativeType("ALenum") int paramName, @NativeType("ALboolean *") ByteBuffer dest) {
        if (CHECKS) {
            check(dest, 1);
        }
        nalGetBooleanv(paramName, memAddress(dest));
    }

    // --- [ alGetBooleanvDirect ] ---

    /** {@code ALvoid alGetBooleanvDirect(ALCcontext * context, ALenum paramName, ALboolean * dest)} */
    public static void nalGetBooleanvDirect(long context, int paramName, long dest) {
        var __functionAddress = AL.getICD().alGetBooleanvDirect;
        $.GetBooleanvDirect(__functionAddress, context, paramName, dest);
    }

    /** {@code ALvoid alGetBooleanvDirect(ALCcontext * context, ALenum paramName, ALboolean * dest)} */
    public static @NativeType("ALvoid") void alGetBooleanvDirect(@NativeType("ALCcontext *") long context, @NativeType("ALenum") int paramName, @NativeType("ALboolean *") ByteBuffer dest) {
        if (CHECKS) {
            check(dest, 1);
        }
        nalGetBooleanvDirect(context, paramName, memAddress(dest));
    }

    // --- [ alGetIntegerv ] ---

    /** {@code ALvoid alGetIntegerv(ALenum paramName, ALint * dest)} */
    public static void nalGetIntegerv(int paramName, long dest) {
        var __functionAddress = AL.getICD().alGetIntegerv;
        $.GetIntegerv(__functionAddress, paramName, dest);
    }

    /** {@code ALvoid alGetIntegerv(ALenum paramName, ALint * dest)} */
    public static @NativeType("ALvoid") void alGetIntegerv(@NativeType("ALenum") int paramName, @NativeType("ALint *") IntBuffer dest) {
        if (CHECKS) {
            check(dest, 1);
        }
        nalGetIntegerv(paramName, memAddress(dest));
    }

    // --- [ alGetIntegervDirect ] ---

    /** {@code ALvoid alGetIntegervDirect(ALCcontext * context, ALenum paramName, ALint * dest)} */
    public static void nalGetIntegervDirect(long context, int paramName, long dest) {
        var __functionAddress = AL.getICD().alGetIntegervDirect;
        $.GetIntegervDirect(__functionAddress, context, paramName, dest);
    }

    /** {@code ALvoid alGetIntegervDirect(ALCcontext * context, ALenum paramName, ALint * dest)} */
    public static @NativeType("ALvoid") void alGetIntegervDirect(@NativeType("ALCcontext *") long context, @NativeType("ALenum") int paramName, @NativeType("ALint *") IntBuffer dest) {
        if (CHECKS) {
            check(dest, 1);
        }
        nalGetIntegervDirect(context, paramName, memAddress(dest));
    }

    // --- [ alGetFloatv ] ---

    /** {@code ALvoid alGetFloatv(ALenum paramName, ALfloat * dest)} */
    public static void nalGetFloatv(int paramName, long dest) {
        var __functionAddress = AL.getICD().alGetFloatv;
        $.GetFloatv(__functionAddress, paramName, dest);
    }

    /** {@code ALvoid alGetFloatv(ALenum paramName, ALfloat * dest)} */
    public static @NativeType("ALvoid") void alGetFloatv(@NativeType("ALenum") int paramName, @NativeType("ALfloat *") FloatBuffer dest) {
        if (CHECKS) {
            check(dest, 1);
        }
        nalGetFloatv(paramName, memAddress(dest));
    }

    // --- [ alGetFloatvDirect ] ---

    /** {@code ALvoid alGetFloatvDirect(ALCcontext * context, ALenum paramName, ALfloat * dest)} */
    public static void nalGetFloatvDirect(long context, int paramName, long dest) {
        var __functionAddress = AL.getICD().alGetFloatvDirect;
        $.GetFloatvDirect(__functionAddress, context, paramName, dest);
    }

    /** {@code ALvoid alGetFloatvDirect(ALCcontext * context, ALenum paramName, ALfloat * dest)} */
    public static @NativeType("ALvoid") void alGetFloatvDirect(@NativeType("ALCcontext *") long context, @NativeType("ALenum") int paramName, @NativeType("ALfloat *") FloatBuffer dest) {
        if (CHECKS) {
            check(dest, 1);
        }
        nalGetFloatvDirect(context, paramName, memAddress(dest));
    }

    // --- [ alGetDoublev ] ---

    /** {@code ALvoid alGetDoublev(ALenum paramName, ALdouble * dest)} */
    public static void nalGetDoublev(int paramName, long dest) {
        var __functionAddress = AL.getICD().alGetDoublev;
        $.GetDoublev(__functionAddress, paramName, dest);
    }

    /** {@code ALvoid alGetDoublev(ALenum paramName, ALdouble * dest)} */
    public static @NativeType("ALvoid") void alGetDoublev(@NativeType("ALenum") int paramName, @NativeType("ALdouble *") DoubleBuffer dest) {
        if (CHECKS) {
            check(dest, 1);
        }
        nalGetDoublev(paramName, memAddress(dest));
    }

    // --- [ alGetDoublevDirect ] ---

    /** {@code ALvoid alGetDoublevDirect(ALCcontext * context, ALenum paramName, ALdouble * dest)} */
    public static void nalGetDoublevDirect(long context, int paramName, long dest) {
        var __functionAddress = AL.getICD().alGetDoublevDirect;
        $.GetDoublevDirect(__functionAddress, context, paramName, dest);
    }

    /** {@code ALvoid alGetDoublevDirect(ALCcontext * context, ALenum paramName, ALdouble * dest)} */
    public static @NativeType("ALvoid") void alGetDoublevDirect(@NativeType("ALCcontext *") long context, @NativeType("ALenum") int paramName, @NativeType("ALdouble *") DoubleBuffer dest) {
        if (CHECKS) {
            check(dest, 1);
        }
        nalGetDoublevDirect(context, paramName, memAddress(dest));
    }

    // --- [ alGetString ] ---

    /** {@code ALchar const * alGetString(ALenum paramName)} */
    public static long nalGetString(int paramName) {
        var __functionAddress = AL.getICD().alGetString;
        return $.GetString(__functionAddress, paramName);
    }

    /** {@code ALchar const * alGetString(ALenum paramName)} */
    public static @Nullable @NativeType("ALchar const *") String alGetString(@NativeType("ALenum") int paramName) {
        var __result = nalGetString(paramName);
        return memUTF8Safe(__result);
    }

    // --- [ alGetStringDirect ] ---

    /** {@code ALchar const * alGetStringDirect(ALCcontext * context, ALenum paramName)} */
    public static long nalGetStringDirect(long context, int paramName) {
        var __functionAddress = AL.getICD().alGetStringDirect;
        return $.GetStringDirect(__functionAddress, context, paramName);
    }

    /** {@code ALchar const * alGetStringDirect(ALCcontext * context, ALenum paramName)} */
    public static @Nullable @NativeType("ALchar const *") String alGetStringDirect(@NativeType("ALCcontext *") long context, @NativeType("ALenum") int paramName) {
        var __result = nalGetStringDirect(context, paramName);
        return memUTF8Safe(__result);
    }

    // --- [ alDistanceModel ] ---

    /** {@code ALvoid alDistanceModel(ALenum modelName)} */
    public static @NativeType("ALvoid") void alDistanceModel(@NativeType("ALenum") int modelName) {
        var __functionAddress = AL.getICD().alDistanceModel;
        $.DistanceModel(__functionAddress, modelName);
    }

    // --- [ alDistanceModelDirect ] ---

    /** {@code ALvoid alDistanceModelDirect(ALCcontext * context, ALenum modelName)} */
    public static @NativeType("ALvoid") void alDistanceModelDirect(@NativeType("ALCcontext *") long context, @NativeType("ALenum") int modelName) {
        var __functionAddress = AL.getICD().alDistanceModelDirect;
        $.DistanceModelDirect(__functionAddress, context, modelName);
    }

    // --- [ alDopplerFactor ] ---

    /** {@code ALvoid alDopplerFactor(ALfloat dopplerFactor)} */
    public static @NativeType("ALvoid") void alDopplerFactor(@NativeType("ALfloat") float dopplerFactor) {
        var __functionAddress = AL.getICD().alDopplerFactor;
        $.DopplerFactor(__functionAddress, dopplerFactor);
    }

    // --- [ alDopplerFactorDirect ] ---

    /** {@code ALvoid alDopplerFactorDirect(ALCcontext * context, ALfloat dopplerFactor)} */
    public static @NativeType("ALvoid") void alDopplerFactorDirect(@NativeType("ALCcontext *") long context, @NativeType("ALfloat") float dopplerFactor) {
        var __functionAddress = AL.getICD().alDopplerFactorDirect;
        $.DopplerFactorDirect(__functionAddress, context, dopplerFactor);
    }

    // --- [ alDopplerVelocity ] ---

    /** {@code ALvoid alDopplerVelocity(ALfloat dopplerVelocity)} */
    public static @NativeType("ALvoid") void alDopplerVelocity(@NativeType("ALfloat") float dopplerVelocity) {
        var __functionAddress = AL.getICD().alDopplerVelocity;
        $.DopplerVelocity(__functionAddress, dopplerVelocity);
    }

    // --- [ alListenerf ] ---

    /** {@code ALvoid alListenerf(ALenum paramName, ALfloat value)} */
    public static @NativeType("ALvoid") void alListenerf(@NativeType("ALenum") int paramName, @NativeType("ALfloat") float value) {
        var __functionAddress = AL.getICD().alListenerf;
        $.Listenerf(__functionAddress, paramName, value);
    }

    // --- [ alListenerfDirect ] ---

    /** {@code ALvoid alListenerfDirect(ALCcontext * context, ALenum paramName, ALfloat value)} */
    public static @NativeType("ALvoid") void alListenerfDirect(@NativeType("ALCcontext *") long context, @NativeType("ALenum") int paramName, @NativeType("ALfloat") float value) {
        var __functionAddress = AL.getICD().alListenerfDirect;
        $.ListenerfDirect(__functionAddress, context, paramName, value);
    }

    // --- [ alListeneri ] ---

    /** {@code ALvoid alListeneri(ALenum paramName, ALint values)} */
    public static @NativeType("ALvoid") void alListeneri(@NativeType("ALenum") int paramName, @NativeType("ALint") int values) {
        var __functionAddress = AL.getICD().alListeneri;
        $.Listeneri(__functionAddress, paramName, values);
    }

    // --- [ alListeneriDirect ] ---

    /** {@code ALvoid alListeneriDirect(ALCcontext * context, ALenum paramName, ALint values)} */
    public static @NativeType("ALvoid") void alListeneriDirect(@NativeType("ALCcontext *") long context, @NativeType("ALenum") int paramName, @NativeType("ALint") int values) {
        var __functionAddress = AL.getICD().alListeneriDirect;
        $.ListeneriDirect(__functionAddress, context, paramName, values);
    }

    // --- [ alListener3f ] ---

    /** {@code ALvoid alListener3f(ALenum paramName, ALfloat value1, ALfloat value2, ALfloat value3)} */
    public static @NativeType("ALvoid") void alListener3f(@NativeType("ALenum") int paramName, @NativeType("ALfloat") float value1, @NativeType("ALfloat") float value2, @NativeType("ALfloat") float value3) {
        var __functionAddress = AL.getICD().alListener3f;
        $.Listener3f(__functionAddress, paramName, value1, value2, value3);
    }

    // --- [ alListener3fDirect ] ---

    /** {@code ALvoid alListener3fDirect(ALCcontext * context, ALenum paramName, ALfloat value1, ALfloat value2, ALfloat value3)} */
    public static @NativeType("ALvoid") void alListener3fDirect(@NativeType("ALCcontext *") long context, @NativeType("ALenum") int paramName, @NativeType("ALfloat") float value1, @NativeType("ALfloat") float value2, @NativeType("ALfloat") float value3) {
        var __functionAddress = AL.getICD().alListener3fDirect;
        $.Listener3fDirect(__functionAddress, context, paramName, value1, value2, value3);
    }

    // --- [ alListenerfv ] ---

    /** {@code ALvoid alListenerfv(ALenum paramName, ALfloat const * values)} */
    public static void nalListenerfv(int paramName, long values) {
        var __functionAddress = AL.getICD().alListenerfv;
        $.Listenerfv(__functionAddress, paramName, values);
    }

    /** {@code ALvoid alListenerfv(ALenum paramName, ALfloat const * values)} */
    public static @NativeType("ALvoid") void alListenerfv(@NativeType("ALenum") int paramName, @NativeType("ALfloat const *") FloatBuffer values) {
        if (CHECKS) {
            check(values, 1);
        }
        nalListenerfv(paramName, memAddress(values));
    }

    // --- [ alListenerfvDirect ] ---

    /** {@code ALvoid alListenerfvDirect(ALCcontext * context, ALenum paramName, ALfloat const * values)} */
    public static void nalListenerfvDirect(long context, int paramName, long values) {
        var __functionAddress = AL.getICD().alListenerfvDirect;
        $.ListenerfvDirect(__functionAddress, context, paramName, values);
    }

    /** {@code ALvoid alListenerfvDirect(ALCcontext * context, ALenum paramName, ALfloat const * values)} */
    public static @NativeType("ALvoid") void alListenerfvDirect(@NativeType("ALCcontext *") long context, @NativeType("ALenum") int paramName, @NativeType("ALfloat const *") FloatBuffer values) {
        if (CHECKS) {
            check(values, 1);
        }
        nalListenerfvDirect(context, paramName, memAddress(values));
    }

    // --- [ alGetListenerf ] ---

    /** {@code ALvoid alGetListenerf(ALenum paramName, ALfloat * value)} */
    public static void nalGetListenerf(int paramName, long value) {
        var __functionAddress = AL.getICD().alGetListenerf;
        $.GetListenerf(__functionAddress, paramName, value);
    }

    /** {@code ALvoid alGetListenerf(ALenum paramName, ALfloat * value)} */
    public static @NativeType("ALvoid") void alGetListenerf(@NativeType("ALenum") int paramName, @NativeType("ALfloat *") FloatBuffer value) {
        if (CHECKS) {
            check(value, 1);
        }
        nalGetListenerf(paramName, memAddress(value));
    }

    /** {@code ALvoid alGetListenerf(ALenum paramName, ALfloat * value)} */
    public static @NativeType("ALvoid") float alGetListenerf(@NativeType("ALenum") int paramName) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            var value = stack.callocFloat(1);
            nalGetListenerf(paramName, memAddress(value));
            return value.get(0);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ alGetListenerfDirect ] ---

    /** {@code ALvoid alGetListenerfDirect(ALCcontext * context, ALenum paramName, ALfloat * value)} */
    public static void nalGetListenerfDirect(long context, int paramName, long value) {
        var __functionAddress = AL.getICD().alGetListenerfDirect;
        $.GetListenerfDirect(__functionAddress, context, paramName, value);
    }

    /** {@code ALvoid alGetListenerfDirect(ALCcontext * context, ALenum paramName, ALfloat * value)} */
    public static @NativeType("ALvoid") void alGetListenerfDirect(@NativeType("ALCcontext *") long context, @NativeType("ALenum") int paramName, @NativeType("ALfloat *") FloatBuffer value) {
        if (CHECKS) {
            check(value, 1);
        }
        nalGetListenerfDirect(context, paramName, memAddress(value));
    }

    /** {@code ALvoid alGetListenerfDirect(ALCcontext * context, ALenum paramName, ALfloat * value)} */
    public static @NativeType("ALvoid") float alGetListenerfDirect(@NativeType("ALCcontext *") long context, @NativeType("ALenum") int paramName) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            var value = stack.callocFloat(1);
            nalGetListenerfDirect(context, paramName, memAddress(value));
            return value.get(0);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ alGetListeneri ] ---

    /** {@code ALvoid alGetListeneri(ALenum paramName, ALint * value)} */
    public static void nalGetListeneri(int paramName, long value) {
        var __functionAddress = AL.getICD().alGetListeneri;
        $.GetListeneri(__functionAddress, paramName, value);
    }

    /** {@code ALvoid alGetListeneri(ALenum paramName, ALint * value)} */
    public static @NativeType("ALvoid") void alGetListeneri(@NativeType("ALenum") int paramName, @NativeType("ALint *") IntBuffer value) {
        if (CHECKS) {
            check(value, 1);
        }
        nalGetListeneri(paramName, memAddress(value));
    }

    /** {@code ALvoid alGetListeneri(ALenum paramName, ALint * value)} */
    public static @NativeType("ALvoid") int alGetListeneri(@NativeType("ALenum") int paramName) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            var value = stack.callocInt(1);
            nalGetListeneri(paramName, memAddress(value));
            return value.get(0);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ alGetListeneriDirect ] ---

    /** {@code ALvoid alGetListeneriDirect(ALCcontext * context, ALenum paramName, ALint * value)} */
    public static void nalGetListeneriDirect(long context, int paramName, long value) {
        var __functionAddress = AL.getICD().alGetListeneriDirect;
        $.GetListeneriDirect(__functionAddress, context, paramName, value);
    }

    /** {@code ALvoid alGetListeneriDirect(ALCcontext * context, ALenum paramName, ALint * value)} */
    public static @NativeType("ALvoid") void alGetListeneriDirect(@NativeType("ALCcontext *") long context, @NativeType("ALenum") int paramName, @NativeType("ALint *") IntBuffer value) {
        if (CHECKS) {
            check(value, 1);
        }
        nalGetListeneriDirect(context, paramName, memAddress(value));
    }

    /** {@code ALvoid alGetListeneriDirect(ALCcontext * context, ALenum paramName, ALint * value)} */
    public static @NativeType("ALvoid") int alGetListeneriDirect(@NativeType("ALCcontext *") long context, @NativeType("ALenum") int paramName) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            var value = stack.callocInt(1);
            nalGetListeneriDirect(context, paramName, memAddress(value));
            return value.get(0);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ alGetListener3f ] ---

    /** {@code ALvoid alGetListener3f(ALenum paramName, ALfloat * value1, ALfloat * value2, ALfloat * value3)} */
    public static void nalGetListener3f(int paramName, long value1, long value2, long value3) {
        var __functionAddress = AL.getICD().alGetListener3f;
        $.GetListener3f(__functionAddress, paramName, value1, value2, value3);
    }

    /** {@code ALvoid alGetListener3f(ALenum paramName, ALfloat * value1, ALfloat * value2, ALfloat * value3)} */
    public static @NativeType("ALvoid") void alGetListener3f(@NativeType("ALenum") int paramName, @NativeType("ALfloat *") FloatBuffer value1, @NativeType("ALfloat *") FloatBuffer value2, @NativeType("ALfloat *") FloatBuffer value3) {
        if (CHECKS) {
            check(value1, 1);
            check(value2, 1);
            check(value3, 1);
        }
        nalGetListener3f(paramName, memAddress(value1), memAddress(value2), memAddress(value3));
    }

    // --- [ alGetListener3fDirect ] ---

    /** {@code ALvoid alGetListener3fDirect(ALCcontext * context, ALenum paramName, ALfloat * value1, ALfloat * value2, ALfloat * value3)} */
    public static void nalGetListener3fDirect(long context, int paramName, long value1, long value2, long value3) {
        var __functionAddress = AL.getICD().alGetListener3fDirect;
        $.GetListener3fDirect(__functionAddress, context, paramName, value1, value2, value3);
    }

    /** {@code ALvoid alGetListener3fDirect(ALCcontext * context, ALenum paramName, ALfloat * value1, ALfloat * value2, ALfloat * value3)} */
    public static @NativeType("ALvoid") void alGetListener3fDirect(@NativeType("ALCcontext *") long context, @NativeType("ALenum") int paramName, @NativeType("ALfloat *") FloatBuffer value1, @NativeType("ALfloat *") FloatBuffer value2, @NativeType("ALfloat *") FloatBuffer value3) {
        if (CHECKS) {
            check(value1, 1);
            check(value2, 1);
            check(value3, 1);
        }
        nalGetListener3fDirect(context, paramName, memAddress(value1), memAddress(value2), memAddress(value3));
    }

    // --- [ alGetListenerfv ] ---

    /** {@code ALvoid alGetListenerfv(ALenum paramName, ALfloat * values)} */
    public static void nalGetListenerfv(int paramName, long values) {
        var __functionAddress = AL.getICD().alGetListenerfv;
        $.GetListenerfv(__functionAddress, paramName, values);
    }

    /** {@code ALvoid alGetListenerfv(ALenum paramName, ALfloat * values)} */
    public static @NativeType("ALvoid") void alGetListenerfv(@NativeType("ALenum") int paramName, @NativeType("ALfloat *") FloatBuffer values) {
        if (CHECKS) {
            check(values, 1);
        }
        nalGetListenerfv(paramName, memAddress(values));
    }

    // --- [ alGetListenerfvDirect ] ---

    /** {@code ALvoid alGetListenerfvDirect(ALCcontext * context, ALenum paramName, ALfloat * values)} */
    public static void nalGetListenerfvDirect(long context, int paramName, long values) {
        var __functionAddress = AL.getICD().alGetListenerfvDirect;
        $.GetListenerfvDirect(__functionAddress, context, paramName, values);
    }

    /** {@code ALvoid alGetListenerfvDirect(ALCcontext * context, ALenum paramName, ALfloat * values)} */
    public static @NativeType("ALvoid") void alGetListenerfvDirect(@NativeType("ALCcontext *") long context, @NativeType("ALenum") int paramName, @NativeType("ALfloat *") FloatBuffer values) {
        if (CHECKS) {
            check(values, 1);
        }
        nalGetListenerfvDirect(context, paramName, memAddress(values));
    }

    // --- [ alGenSources ] ---

    /** {@code ALvoid alGenSources(ALsizei n, ALuint * srcNames)} */
    public static void nalGenSources(int n, long srcNames) {
        var __functionAddress = AL.getICD().alGenSources;
        $.GenSources(__functionAddress, n, srcNames);
    }

    /** {@code ALvoid alGenSources(ALsizei n, ALuint * srcNames)} */
    public static @NativeType("ALvoid") void alGenSources(@NativeType("ALuint *") IntBuffer srcNames) {
        nalGenSources(srcNames.remaining(), memAddress(srcNames));
    }

    /** {@code ALvoid alGenSources(ALsizei n, ALuint * srcNames)} */
    public static @NativeType("ALvoid") int alGenSources() {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            var srcNames = stack.callocInt(1);
            nalGenSources(1, memAddress(srcNames));
            return srcNames.get(0);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ alGenSourcesDirect ] ---

    /** {@code ALvoid alGenSourcesDirect(ALCcontext * context, ALsizei n, ALuint * srcNames)} */
    public static void nalGenSourcesDirect(long context, int n, long srcNames) {
        var __functionAddress = AL.getICD().alGenSourcesDirect;
        $.GenSourcesDirect(__functionAddress, context, n, srcNames);
    }

    /** {@code ALvoid alGenSourcesDirect(ALCcontext * context, ALsizei n, ALuint * srcNames)} */
    public static @NativeType("ALvoid") void alGenSourcesDirect(@NativeType("ALCcontext *") long context, @NativeType("ALuint *") IntBuffer srcNames) {
        nalGenSourcesDirect(context, srcNames.remaining(), memAddress(srcNames));
    }

    /** {@code ALvoid alGenSourcesDirect(ALCcontext * context, ALsizei n, ALuint * srcNames)} */
    public static @NativeType("ALvoid") int alGenSourcesDirect(@NativeType("ALCcontext *") long context) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            var srcNames = stack.callocInt(1);
            nalGenSourcesDirect(context, 1, memAddress(srcNames));
            return srcNames.get(0);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ alDeleteSources ] ---

    /** {@code ALvoid alDeleteSources(ALsizei n, ALuint * sources)} */
    public static void nalDeleteSources(int n, long sources) {
        var __functionAddress = AL.getICD().alDeleteSources;
        $.DeleteSources(__functionAddress, n, sources);
    }

    /** {@code ALvoid alDeleteSources(ALsizei n, ALuint * sources)} */
    public static @NativeType("ALvoid") void alDeleteSources(@NativeType("ALuint *") IntBuffer sources) {
        nalDeleteSources(sources.remaining(), memAddress(sources));
    }

    /** {@code ALvoid alDeleteSources(ALsizei n, ALuint * sources)} */
    public static @NativeType("ALvoid") void alDeleteSources(@NativeType("ALuint *") int source) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            var sources = stack.ints(source);
            nalDeleteSources(1, memAddress(sources));
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ alDeleteSourcesDirect ] ---

    /** {@code ALvoid alDeleteSourcesDirect(ALCcontext * context, ALsizei n, ALuint * sources)} */
    public static void nalDeleteSourcesDirect(long context, int n, long sources) {
        var __functionAddress = AL.getICD().alDeleteSourcesDirect;
        $.DeleteSourcesDirect(__functionAddress, context, n, sources);
    }

    /** {@code ALvoid alDeleteSourcesDirect(ALCcontext * context, ALsizei n, ALuint * sources)} */
    public static @NativeType("ALvoid") void alDeleteSourcesDirect(@NativeType("ALCcontext *") long context, @NativeType("ALuint *") IntBuffer sources) {
        nalDeleteSourcesDirect(context, sources.remaining(), memAddress(sources));
    }

    /** {@code ALvoid alDeleteSourcesDirect(ALCcontext * context, ALsizei n, ALuint * sources)} */
    public static @NativeType("ALvoid") void alDeleteSourcesDirect(@NativeType("ALCcontext *") long context, @NativeType("ALuint *") int source) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            var sources = stack.ints(source);
            nalDeleteSourcesDirect(context, 1, memAddress(sources));
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ alIsSource ] ---

    /** {@code ALboolean alIsSource(ALuint sourceName)} */
    public static @NativeType("ALboolean") boolean alIsSource(@NativeType("ALuint") int sourceName) {
        var __functionAddress = AL.getICD().alIsSource;
        return $.IsSource(__functionAddress, sourceName);
    }

    // --- [ alIsSourceDirect ] ---

    /** {@code ALboolean alIsSourceDirect(ALCcontext * context, ALuint sourceName)} */
    public static @NativeType("ALboolean") boolean alIsSourceDirect(@NativeType("ALCcontext *") long context, @NativeType("ALuint") int sourceName) {
        var __functionAddress = AL.getICD().alIsSourceDirect;
        return $.IsSourceDirect(__functionAddress, context, sourceName);
    }

    // --- [ alSourcef ] ---

    /** {@code ALvoid alSourcef(ALuint source, ALenum param, ALfloat value)} */
    public static @NativeType("ALvoid") void alSourcef(@NativeType("ALuint") int source, @NativeType("ALenum") int param, @NativeType("ALfloat") float value) {
        var __functionAddress = AL.getICD().alSourcef;
        $.Sourcef(__functionAddress, source, param, value);
    }

    // --- [ alSourcefDirect ] ---

    /** {@code ALvoid alSourcefDirect(ALCcontext * context, ALuint source, ALenum param, ALfloat value)} */
    public static @NativeType("ALvoid") void alSourcefDirect(@NativeType("ALCcontext *") long context, @NativeType("ALuint") int source, @NativeType("ALenum") int param, @NativeType("ALfloat") float value) {
        var __functionAddress = AL.getICD().alSourcefDirect;
        $.SourcefDirect(__functionAddress, context, source, param, value);
    }

    // --- [ alSource3f ] ---

    /** {@code ALvoid alSource3f(ALuint source, ALenum param, ALfloat v1, ALfloat v2, ALfloat v3)} */
    public static @NativeType("ALvoid") void alSource3f(@NativeType("ALuint") int source, @NativeType("ALenum") int param, @NativeType("ALfloat") float v1, @NativeType("ALfloat") float v2, @NativeType("ALfloat") float v3) {
        var __functionAddress = AL.getICD().alSource3f;
        $.Source3f(__functionAddress, source, param, v1, v2, v3);
    }

    // --- [ alSource3fDirect ] ---

    /** {@code ALvoid alSource3fDirect(ALCcontext * context, ALuint source, ALenum param, ALfloat v1, ALfloat v2, ALfloat v3)} */
    public static @NativeType("ALvoid") void alSource3fDirect(@NativeType("ALCcontext *") long context, @NativeType("ALuint") int source, @NativeType("ALenum") int param, @NativeType("ALfloat") float v1, @NativeType("ALfloat") float v2, @NativeType("ALfloat") float v3) {
        var __functionAddress = AL.getICD().alSource3fDirect;
        $.Source3fDirect(__functionAddress, context, source, param, v1, v2, v3);
    }

    // --- [ alSourcefv ] ---

    /** {@code ALvoid alSourcefv(ALuint source, ALenum param, ALfloat const * values)} */
    public static void nalSourcefv(int source, int param, long values) {
        var __functionAddress = AL.getICD().alSourcefv;
        $.Sourcefv(__functionAddress, source, param, values);
    }

    /** {@code ALvoid alSourcefv(ALuint source, ALenum param, ALfloat const * values)} */
    public static @NativeType("ALvoid") void alSourcefv(@NativeType("ALuint") int source, @NativeType("ALenum") int param, @NativeType("ALfloat const *") FloatBuffer values) {
        if (CHECKS) {
            check(values, 1);
        }
        nalSourcefv(source, param, memAddress(values));
    }

    // --- [ alSourcefvDirect ] ---

    /** {@code ALvoid alSourcefvDirect(ALCcontext * context, ALuint source, ALenum param, ALfloat const * values)} */
    public static void nalSourcefvDirect(long context, int source, int param, long values) {
        var __functionAddress = AL.getICD().alSourcefvDirect;
        $.SourcefvDirect(__functionAddress, context, source, param, values);
    }

    /** {@code ALvoid alSourcefvDirect(ALCcontext * context, ALuint source, ALenum param, ALfloat const * values)} */
    public static @NativeType("ALvoid") void alSourcefvDirect(@NativeType("ALCcontext *") long context, @NativeType("ALuint") int source, @NativeType("ALenum") int param, @NativeType("ALfloat const *") FloatBuffer values) {
        if (CHECKS) {
            check(values, 1);
        }
        nalSourcefvDirect(context, source, param, memAddress(values));
    }

    // --- [ alSourcei ] ---

    /** {@code ALvoid alSourcei(ALuint source, ALenum param, ALint value)} */
    public static @NativeType("ALvoid") void alSourcei(@NativeType("ALuint") int source, @NativeType("ALenum") int param, @NativeType("ALint") int value) {
        var __functionAddress = AL.getICD().alSourcei;
        $.Sourcei(__functionAddress, source, param, value);
    }

    // --- [ alSourceiDirect ] ---

    /** {@code ALvoid alSourceiDirect(ALCcontext * context, ALuint source, ALenum param, ALint value)} */
    public static @NativeType("ALvoid") void alSourceiDirect(@NativeType("ALCcontext *") long context, @NativeType("ALuint") int source, @NativeType("ALenum") int param, @NativeType("ALint") int value) {
        var __functionAddress = AL.getICD().alSourceiDirect;
        $.SourceiDirect(__functionAddress, context, source, param, value);
    }

    // --- [ alGetSourcef ] ---

    /** {@code ALvoid alGetSourcef(ALuint source, ALenum param, ALfloat * value)} */
    public static void nalGetSourcef(int source, int param, long value) {
        var __functionAddress = AL.getICD().alGetSourcef;
        $.GetSourcef(__functionAddress, source, param, value);
    }

    /** {@code ALvoid alGetSourcef(ALuint source, ALenum param, ALfloat * value)} */
    public static @NativeType("ALvoid") void alGetSourcef(@NativeType("ALuint") int source, @NativeType("ALenum") int param, @NativeType("ALfloat *") FloatBuffer value) {
        if (CHECKS) {
            check(value, 1);
        }
        nalGetSourcef(source, param, memAddress(value));
    }

    /** {@code ALvoid alGetSourcef(ALuint source, ALenum param, ALfloat * value)} */
    public static @NativeType("ALvoid") float alGetSourcef(@NativeType("ALuint") int source, @NativeType("ALenum") int param) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            var value = stack.callocFloat(1);
            nalGetSourcef(source, param, memAddress(value));
            return value.get(0);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ alGetSourcefDirect ] ---

    /** {@code ALvoid alGetSourcefDirect(ALCcontext * context, ALuint source, ALenum param, ALfloat * value)} */
    public static void nalGetSourcefDirect(long context, int source, int param, long value) {
        var __functionAddress = AL.getICD().alGetSourcefDirect;
        $.GetSourcefDirect(__functionAddress, context, source, param, value);
    }

    /** {@code ALvoid alGetSourcefDirect(ALCcontext * context, ALuint source, ALenum param, ALfloat * value)} */
    public static @NativeType("ALvoid") void alGetSourcefDirect(@NativeType("ALCcontext *") long context, @NativeType("ALuint") int source, @NativeType("ALenum") int param, @NativeType("ALfloat *") FloatBuffer value) {
        if (CHECKS) {
            check(value, 1);
        }
        nalGetSourcefDirect(context, source, param, memAddress(value));
    }

    /** {@code ALvoid alGetSourcefDirect(ALCcontext * context, ALuint source, ALenum param, ALfloat * value)} */
    public static @NativeType("ALvoid") float alGetSourcefDirect(@NativeType("ALCcontext *") long context, @NativeType("ALuint") int source, @NativeType("ALenum") int param) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            var value = stack.callocFloat(1);
            nalGetSourcefDirect(context, source, param, memAddress(value));
            return value.get(0);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ alGetSource3f ] ---

    /** {@code ALvoid alGetSource3f(ALuint source, ALenum param, ALfloat * v1, ALfloat * v2, ALfloat * v3)} */
    public static void nalGetSource3f(int source, int param, long v1, long v2, long v3) {
        var __functionAddress = AL.getICD().alGetSource3f;
        $.GetSource3f(__functionAddress, source, param, v1, v2, v3);
    }

    /** {@code ALvoid alGetSource3f(ALuint source, ALenum param, ALfloat * v1, ALfloat * v2, ALfloat * v3)} */
    public static @NativeType("ALvoid") void alGetSource3f(@NativeType("ALuint") int source, @NativeType("ALenum") int param, @NativeType("ALfloat *") FloatBuffer v1, @NativeType("ALfloat *") FloatBuffer v2, @NativeType("ALfloat *") FloatBuffer v3) {
        if (CHECKS) {
            check(v1, 1);
            check(v2, 1);
            check(v3, 1);
        }
        nalGetSource3f(source, param, memAddress(v1), memAddress(v2), memAddress(v3));
    }

    // --- [ alGetSource3fDirect ] ---

    /** {@code ALvoid alGetSource3fDirect(ALCcontext * context, ALuint source, ALenum param, ALfloat * v1, ALfloat * v2, ALfloat * v3)} */
    public static void nalGetSource3fDirect(long context, int source, int param, long v1, long v2, long v3) {
        var __functionAddress = AL.getICD().alGetSource3fDirect;
        $.GetSource3fDirect(__functionAddress, context, source, param, v1, v2, v3);
    }

    /** {@code ALvoid alGetSource3fDirect(ALCcontext * context, ALuint source, ALenum param, ALfloat * v1, ALfloat * v2, ALfloat * v3)} */
    public static @NativeType("ALvoid") void alGetSource3fDirect(@NativeType("ALCcontext *") long context, @NativeType("ALuint") int source, @NativeType("ALenum") int param, @NativeType("ALfloat *") FloatBuffer v1, @NativeType("ALfloat *") FloatBuffer v2, @NativeType("ALfloat *") FloatBuffer v3) {
        if (CHECKS) {
            check(v1, 1);
            check(v2, 1);
            check(v3, 1);
        }
        nalGetSource3fDirect(context, source, param, memAddress(v1), memAddress(v2), memAddress(v3));
    }

    // --- [ alGetSourcefv ] ---

    /** {@code ALvoid alGetSourcefv(ALuint source, ALenum param, ALfloat * values)} */
    public static void nalGetSourcefv(int source, int param, long values) {
        var __functionAddress = AL.getICD().alGetSourcefv;
        $.GetSourcefv(__functionAddress, source, param, values);
    }

    /** {@code ALvoid alGetSourcefv(ALuint source, ALenum param, ALfloat * values)} */
    public static @NativeType("ALvoid") void alGetSourcefv(@NativeType("ALuint") int source, @NativeType("ALenum") int param, @NativeType("ALfloat *") FloatBuffer values) {
        if (CHECKS) {
            check(values, 1);
        }
        nalGetSourcefv(source, param, memAddress(values));
    }

    // --- [ alGetSourcefvDirect ] ---

    /** {@code ALvoid alGetSourcefvDirect(ALCcontext * context, ALuint source, ALenum param, ALfloat * values)} */
    public static void nalGetSourcefvDirect(long context, int source, int param, long values) {
        var __functionAddress = AL.getICD().alGetSourcefvDirect;
        $.GetSourcefvDirect(__functionAddress, context, source, param, values);
    }

    /** {@code ALvoid alGetSourcefvDirect(ALCcontext * context, ALuint source, ALenum param, ALfloat * values)} */
    public static @NativeType("ALvoid") void alGetSourcefvDirect(@NativeType("ALCcontext *") long context, @NativeType("ALuint") int source, @NativeType("ALenum") int param, @NativeType("ALfloat *") FloatBuffer values) {
        if (CHECKS) {
            check(values, 1);
        }
        nalGetSourcefvDirect(context, source, param, memAddress(values));
    }

    // --- [ alGetSourcei ] ---

    /** {@code ALvoid alGetSourcei(ALuint source, ALenum param, ALint * value)} */
    public static void nalGetSourcei(int source, int param, long value) {
        var __functionAddress = AL.getICD().alGetSourcei;
        $.GetSourcei(__functionAddress, source, param, value);
    }

    /** {@code ALvoid alGetSourcei(ALuint source, ALenum param, ALint * value)} */
    public static @NativeType("ALvoid") void alGetSourcei(@NativeType("ALuint") int source, @NativeType("ALenum") int param, @NativeType("ALint *") IntBuffer value) {
        if (CHECKS) {
            check(value, 1);
        }
        nalGetSourcei(source, param, memAddress(value));
    }

    /** {@code ALvoid alGetSourcei(ALuint source, ALenum param, ALint * value)} */
    public static @NativeType("ALvoid") int alGetSourcei(@NativeType("ALuint") int source, @NativeType("ALenum") int param) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            var value = stack.callocInt(1);
            nalGetSourcei(source, param, memAddress(value));
            return value.get(0);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ alGetSourceiDirect ] ---

    /** {@code ALvoid alGetSourceiDirect(ALCcontext * context, ALuint source, ALenum param, ALint * value)} */
    public static void nalGetSourceiDirect(long context, int source, int param, long value) {
        var __functionAddress = AL.getICD().alGetSourceiDirect;
        $.GetSourceiDirect(__functionAddress, context, source, param, value);
    }

    /** {@code ALvoid alGetSourceiDirect(ALCcontext * context, ALuint source, ALenum param, ALint * value)} */
    public static @NativeType("ALvoid") void alGetSourceiDirect(@NativeType("ALCcontext *") long context, @NativeType("ALuint") int source, @NativeType("ALenum") int param, @NativeType("ALint *") IntBuffer value) {
        if (CHECKS) {
            check(value, 1);
        }
        nalGetSourceiDirect(context, source, param, memAddress(value));
    }

    /** {@code ALvoid alGetSourceiDirect(ALCcontext * context, ALuint source, ALenum param, ALint * value)} */
    public static @NativeType("ALvoid") int alGetSourceiDirect(@NativeType("ALCcontext *") long context, @NativeType("ALuint") int source, @NativeType("ALenum") int param) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            var value = stack.callocInt(1);
            nalGetSourceiDirect(context, source, param, memAddress(value));
            return value.get(0);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ alGetSourceiv ] ---

    /** {@code ALvoid alGetSourceiv(ALuint source, ALenum param, ALint * values)} */
    public static void nalGetSourceiv(int source, int param, long values) {
        var __functionAddress = AL.getICD().alGetSourceiv;
        $.GetSourceiv(__functionAddress, source, param, values);
    }

    /** {@code ALvoid alGetSourceiv(ALuint source, ALenum param, ALint * values)} */
    public static @NativeType("ALvoid") void alGetSourceiv(@NativeType("ALuint") int source, @NativeType("ALenum") int param, @NativeType("ALint *") IntBuffer values) {
        if (CHECKS) {
            check(values, 1);
        }
        nalGetSourceiv(source, param, memAddress(values));
    }

    // --- [ alGetSourceivDirect ] ---

    /** {@code ALvoid alGetSourceivDirect(ALCcontext * context, ALuint source, ALenum param, ALint * values)} */
    public static void nalGetSourceivDirect(long context, int source, int param, long values) {
        var __functionAddress = AL.getICD().alGetSourceivDirect;
        $.GetSourceivDirect(__functionAddress, context, source, param, values);
    }

    /** {@code ALvoid alGetSourceivDirect(ALCcontext * context, ALuint source, ALenum param, ALint * values)} */
    public static @NativeType("ALvoid") void alGetSourceivDirect(@NativeType("ALCcontext *") long context, @NativeType("ALuint") int source, @NativeType("ALenum") int param, @NativeType("ALint *") IntBuffer values) {
        if (CHECKS) {
            check(values, 1);
        }
        nalGetSourceivDirect(context, source, param, memAddress(values));
    }

    // --- [ alSourceQueueBuffers ] ---

    /** {@code ALvoid alSourceQueueBuffers(ALuint sourceName, ALsizei numBuffers, ALuint * bufferNames)} */
    public static void nalSourceQueueBuffers(int sourceName, int numBuffers, long bufferNames) {
        var __functionAddress = AL.getICD().alSourceQueueBuffers;
        $.SourceQueueBuffers(__functionAddress, sourceName, numBuffers, bufferNames);
    }

    /** {@code ALvoid alSourceQueueBuffers(ALuint sourceName, ALsizei numBuffers, ALuint * bufferNames)} */
    public static @NativeType("ALvoid") void alSourceQueueBuffers(@NativeType("ALuint") int sourceName, @NativeType("ALuint *") IntBuffer bufferNames) {
        nalSourceQueueBuffers(sourceName, bufferNames.remaining(), memAddress(bufferNames));
    }

    /** {@code ALvoid alSourceQueueBuffers(ALuint sourceName, ALsizei numBuffers, ALuint * bufferNames)} */
    public static @NativeType("ALvoid") void alSourceQueueBuffers(@NativeType("ALuint") int sourceName, @NativeType("ALuint *") int bufferName) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            var bufferNames = stack.ints(bufferName);
            nalSourceQueueBuffers(sourceName, 1, memAddress(bufferNames));
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ alSourceQueueBuffersDirect ] ---

    /** {@code ALvoid alSourceQueueBuffersDirect(ALCcontext * context, ALuint sourceName, ALsizei numBuffers, ALuint * bufferNames)} */
    public static void nalSourceQueueBuffersDirect(long context, int sourceName, int numBuffers, long bufferNames) {
        var __functionAddress = AL.getICD().alSourceQueueBuffersDirect;
        $.SourceQueueBuffersDirect(__functionAddress, context, sourceName, numBuffers, bufferNames);
    }

    /** {@code ALvoid alSourceQueueBuffersDirect(ALCcontext * context, ALuint sourceName, ALsizei numBuffers, ALuint * bufferNames)} */
    public static @NativeType("ALvoid") void alSourceQueueBuffersDirect(@NativeType("ALCcontext *") long context, @NativeType("ALuint") int sourceName, @NativeType("ALuint *") IntBuffer bufferNames) {
        nalSourceQueueBuffersDirect(context, sourceName, bufferNames.remaining(), memAddress(bufferNames));
    }

    /** {@code ALvoid alSourceQueueBuffersDirect(ALCcontext * context, ALuint sourceName, ALsizei numBuffers, ALuint * bufferNames)} */
    public static @NativeType("ALvoid") void alSourceQueueBuffersDirect(@NativeType("ALCcontext *") long context, @NativeType("ALuint") int sourceName, @NativeType("ALuint *") int bufferName) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            var bufferNames = stack.ints(bufferName);
            nalSourceQueueBuffersDirect(context, sourceName, 1, memAddress(bufferNames));
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ alSourceUnqueueBuffers ] ---

    /** {@code ALvoid alSourceUnqueueBuffers(ALuint sourceName, ALsizei numEntries, ALuint * bufferNames)} */
    public static void nalSourceUnqueueBuffers(int sourceName, int numEntries, long bufferNames) {
        var __functionAddress = AL.getICD().alSourceUnqueueBuffers;
        $.SourceUnqueueBuffers(__functionAddress, sourceName, numEntries, bufferNames);
    }

    /** {@code ALvoid alSourceUnqueueBuffers(ALuint sourceName, ALsizei numEntries, ALuint * bufferNames)} */
    public static @NativeType("ALvoid") void alSourceUnqueueBuffers(@NativeType("ALuint") int sourceName, @NativeType("ALuint *") IntBuffer bufferNames) {
        nalSourceUnqueueBuffers(sourceName, bufferNames.remaining(), memAddress(bufferNames));
    }

    /** {@code ALvoid alSourceUnqueueBuffers(ALuint sourceName, ALsizei numEntries, ALuint * bufferNames)} */
    public static @NativeType("ALvoid") int alSourceUnqueueBuffers(@NativeType("ALuint") int sourceName) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            var bufferNames = stack.callocInt(1);
            nalSourceUnqueueBuffers(sourceName, 1, memAddress(bufferNames));
            return bufferNames.get(0);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ alSourceUnqueueBuffersDirect ] ---

    /** {@code ALvoid alSourceUnqueueBuffersDirect(ALCcontext * context, ALuint sourceName, ALsizei numEntries, ALuint * bufferNames)} */
    public static void nalSourceUnqueueBuffersDirect(long context, int sourceName, int numEntries, long bufferNames) {
        var __functionAddress = AL.getICD().alSourceUnqueueBuffersDirect;
        $.SourceUnqueueBuffersDirect(__functionAddress, context, sourceName, numEntries, bufferNames);
    }

    /** {@code ALvoid alSourceUnqueueBuffersDirect(ALCcontext * context, ALuint sourceName, ALsizei numEntries, ALuint * bufferNames)} */
    public static @NativeType("ALvoid") void alSourceUnqueueBuffersDirect(@NativeType("ALCcontext *") long context, @NativeType("ALuint") int sourceName, @NativeType("ALuint *") IntBuffer bufferNames) {
        nalSourceUnqueueBuffersDirect(context, sourceName, bufferNames.remaining(), memAddress(bufferNames));
    }

    /** {@code ALvoid alSourceUnqueueBuffersDirect(ALCcontext * context, ALuint sourceName, ALsizei numEntries, ALuint * bufferNames)} */
    public static @NativeType("ALvoid") int alSourceUnqueueBuffersDirect(@NativeType("ALCcontext *") long context, @NativeType("ALuint") int sourceName) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            var bufferNames = stack.callocInt(1);
            nalSourceUnqueueBuffersDirect(context, sourceName, 1, memAddress(bufferNames));
            return bufferNames.get(0);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ alSourcePlay ] ---

    /** {@code ALvoid alSourcePlay(ALuint source)} */
    public static @NativeType("ALvoid") void alSourcePlay(@NativeType("ALuint") int source) {
        var __functionAddress = AL.getICD().alSourcePlay;
        $.SourcePlay(__functionAddress, source);
    }

    // --- [ alSourcePlayDirect ] ---

    /** {@code ALvoid alSourcePlayDirect(ALCcontext * context, ALuint source)} */
    public static @NativeType("ALvoid") void alSourcePlayDirect(@NativeType("ALCcontext *") long context, @NativeType("ALuint") int source) {
        var __functionAddress = AL.getICD().alSourcePlayDirect;
        $.SourcePlayDirect(__functionAddress, context, source);
    }

    // --- [ alSourcePause ] ---

    /** {@code ALvoid alSourcePause(ALuint source)} */
    public static @NativeType("ALvoid") void alSourcePause(@NativeType("ALuint") int source) {
        var __functionAddress = AL.getICD().alSourcePause;
        $.SourcePause(__functionAddress, source);
    }

    // --- [ alSourcePauseDirect ] ---

    /** {@code ALvoid alSourcePauseDirect(ALCcontext * context, ALuint source)} */
    public static @NativeType("ALvoid") void alSourcePauseDirect(@NativeType("ALCcontext *") long context, @NativeType("ALuint") int source) {
        var __functionAddress = AL.getICD().alSourcePauseDirect;
        $.SourcePauseDirect(__functionAddress, context, source);
    }

    // --- [ alSourceStop ] ---

    /** {@code ALvoid alSourceStop(ALuint source)} */
    public static @NativeType("ALvoid") void alSourceStop(@NativeType("ALuint") int source) {
        var __functionAddress = AL.getICD().alSourceStop;
        $.SourceStop(__functionAddress, source);
    }

    // --- [ alSourceStopDirect ] ---

    /** {@code ALvoid alSourceStopDirect(ALCcontext * context, ALuint source)} */
    public static @NativeType("ALvoid") void alSourceStopDirect(@NativeType("ALCcontext *") long context, @NativeType("ALuint") int source) {
        var __functionAddress = AL.getICD().alSourceStopDirect;
        $.SourceStopDirect(__functionAddress, context, source);
    }

    // --- [ alSourceRewind ] ---

    /** {@code ALvoid alSourceRewind(ALuint source)} */
    public static @NativeType("ALvoid") void alSourceRewind(@NativeType("ALuint") int source) {
        var __functionAddress = AL.getICD().alSourceRewind;
        $.SourceRewind(__functionAddress, source);
    }

    // --- [ alSourceRewindDirect ] ---

    /** {@code ALvoid alSourceRewindDirect(ALCcontext * context, ALuint source)} */
    public static @NativeType("ALvoid") void alSourceRewindDirect(@NativeType("ALCcontext *") long context, @NativeType("ALuint") int source) {
        var __functionAddress = AL.getICD().alSourceRewindDirect;
        $.SourceRewindDirect(__functionAddress, context, source);
    }

    // --- [ alSourcePlayv ] ---

    /** {@code ALvoid alSourcePlayv(ALsizei n, ALuint const * sources)} */
    public static void nalSourcePlayv(int n, long sources) {
        var __functionAddress = AL.getICD().alSourcePlayv;
        $.SourcePlayv(__functionAddress, n, sources);
    }

    /** {@code ALvoid alSourcePlayv(ALsizei n, ALuint const * sources)} */
    public static @NativeType("ALvoid") void alSourcePlayv(@NativeType("ALuint const *") IntBuffer sources) {
        nalSourcePlayv(sources.remaining(), memAddress(sources));
    }

    // --- [ alSourcePlayvDirect ] ---

    /** {@code ALvoid alSourcePlayvDirect(ALCcontext * context, ALsizei n, ALuint const * sources)} */
    public static void nalSourcePlayvDirect(long context, int n, long sources) {
        var __functionAddress = AL.getICD().alSourcePlayvDirect;
        $.SourcePlayvDirect(__functionAddress, context, n, sources);
    }

    /** {@code ALvoid alSourcePlayvDirect(ALCcontext * context, ALsizei n, ALuint const * sources)} */
    public static @NativeType("ALvoid") void alSourcePlayvDirect(@NativeType("ALCcontext *") long context, @NativeType("ALuint const *") IntBuffer sources) {
        nalSourcePlayvDirect(context, sources.remaining(), memAddress(sources));
    }

    // --- [ alSourcePausev ] ---

    /** {@code ALvoid alSourcePausev(ALsizei n, ALuint const * sources)} */
    public static void nalSourcePausev(int n, long sources) {
        var __functionAddress = AL.getICD().alSourcePausev;
        $.SourcePausev(__functionAddress, n, sources);
    }

    /** {@code ALvoid alSourcePausev(ALsizei n, ALuint const * sources)} */
    public static @NativeType("ALvoid") void alSourcePausev(@NativeType("ALuint const *") IntBuffer sources) {
        nalSourcePausev(sources.remaining(), memAddress(sources));
    }

    // --- [ alSourcePausevDirect ] ---

    /** {@code ALvoid alSourcePausevDirect(ALCcontext * context, ALsizei n, ALuint const * sources)} */
    public static void nalSourcePausevDirect(long context, int n, long sources) {
        var __functionAddress = AL.getICD().alSourcePausevDirect;
        $.SourcePausevDirect(__functionAddress, context, n, sources);
    }

    /** {@code ALvoid alSourcePausevDirect(ALCcontext * context, ALsizei n, ALuint const * sources)} */
    public static @NativeType("ALvoid") void alSourcePausevDirect(@NativeType("ALCcontext *") long context, @NativeType("ALuint const *") IntBuffer sources) {
        nalSourcePausevDirect(context, sources.remaining(), memAddress(sources));
    }

    // --- [ alSourceStopv ] ---

    /** {@code ALvoid alSourceStopv(ALsizei n, ALuint const * sources)} */
    public static void nalSourceStopv(int n, long sources) {
        var __functionAddress = AL.getICD().alSourceStopv;
        $.SourceStopv(__functionAddress, n, sources);
    }

    /** {@code ALvoid alSourceStopv(ALsizei n, ALuint const * sources)} */
    public static @NativeType("ALvoid") void alSourceStopv(@NativeType("ALuint const *") IntBuffer sources) {
        nalSourceStopv(sources.remaining(), memAddress(sources));
    }

    // --- [ alSourceStopvDirect ] ---

    /** {@code ALvoid alSourceStopvDirect(ALCcontext * context, ALsizei n, ALuint const * sources)} */
    public static void nalSourceStopvDirect(long context, int n, long sources) {
        var __functionAddress = AL.getICD().alSourceStopvDirect;
        $.SourceStopvDirect(__functionAddress, context, n, sources);
    }

    /** {@code ALvoid alSourceStopvDirect(ALCcontext * context, ALsizei n, ALuint const * sources)} */
    public static @NativeType("ALvoid") void alSourceStopvDirect(@NativeType("ALCcontext *") long context, @NativeType("ALuint const *") IntBuffer sources) {
        nalSourceStopvDirect(context, sources.remaining(), memAddress(sources));
    }

    // --- [ alSourceRewindv ] ---

    /** {@code ALvoid alSourceRewindv(ALsizei n, ALuint const * sources)} */
    public static void nalSourceRewindv(int n, long sources) {
        var __functionAddress = AL.getICD().alSourceRewindv;
        $.SourceRewindv(__functionAddress, n, sources);
    }

    /** {@code ALvoid alSourceRewindv(ALsizei n, ALuint const * sources)} */
    public static @NativeType("ALvoid") void alSourceRewindv(@NativeType("ALuint const *") IntBuffer sources) {
        nalSourceRewindv(sources.remaining(), memAddress(sources));
    }

    // --- [ alSourceRewindvDirect ] ---

    /** {@code ALvoid alSourceRewindvDirect(ALCcontext * context, ALsizei n, ALuint const * sources)} */
    public static void nalSourceRewindvDirect(long context, int n, long sources) {
        var __functionAddress = AL.getICD().alSourceRewindvDirect;
        $.SourceRewindvDirect(__functionAddress, context, n, sources);
    }

    /** {@code ALvoid alSourceRewindvDirect(ALCcontext * context, ALsizei n, ALuint const * sources)} */
    public static @NativeType("ALvoid") void alSourceRewindvDirect(@NativeType("ALCcontext *") long context, @NativeType("ALuint const *") IntBuffer sources) {
        nalSourceRewindvDirect(context, sources.remaining(), memAddress(sources));
    }

    // --- [ alGenBuffers ] ---

    /** {@code ALvoid alGenBuffers(ALsizei n, ALuint * bufferNames)} */
    public static void nalGenBuffers(int n, long bufferNames) {
        var __functionAddress = AL.getICD().alGenBuffers;
        $.GenBuffers(__functionAddress, n, bufferNames);
    }

    /** {@code ALvoid alGenBuffers(ALsizei n, ALuint * bufferNames)} */
    public static @NativeType("ALvoid") void alGenBuffers(@NativeType("ALuint *") IntBuffer bufferNames) {
        nalGenBuffers(bufferNames.remaining(), memAddress(bufferNames));
    }

    /** {@code ALvoid alGenBuffers(ALsizei n, ALuint * bufferNames)} */
    public static @NativeType("ALvoid") int alGenBuffers() {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            var bufferNames = stack.callocInt(1);
            nalGenBuffers(1, memAddress(bufferNames));
            return bufferNames.get(0);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ alGenBuffersDirect ] ---

    /** {@code ALvoid alGenBuffersDirect(ALCcontext * context, ALsizei n, ALuint * bufferNames)} */
    public static void nalGenBuffersDirect(long context, int n, long bufferNames) {
        var __functionAddress = AL.getICD().alGenBuffersDirect;
        $.GenBuffersDirect(__functionAddress, context, n, bufferNames);
    }

    /** {@code ALvoid alGenBuffersDirect(ALCcontext * context, ALsizei n, ALuint * bufferNames)} */
    public static @NativeType("ALvoid") void alGenBuffersDirect(@NativeType("ALCcontext *") long context, @NativeType("ALuint *") IntBuffer bufferNames) {
        nalGenBuffersDirect(context, bufferNames.remaining(), memAddress(bufferNames));
    }

    /** {@code ALvoid alGenBuffersDirect(ALCcontext * context, ALsizei n, ALuint * bufferNames)} */
    public static @NativeType("ALvoid") int alGenBuffersDirect(@NativeType("ALCcontext *") long context) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            var bufferNames = stack.callocInt(1);
            nalGenBuffersDirect(context, 1, memAddress(bufferNames));
            return bufferNames.get(0);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ alDeleteBuffers ] ---

    /** {@code ALvoid alDeleteBuffers(ALsizei n, ALuint const * bufferNames)} */
    public static void nalDeleteBuffers(int n, long bufferNames) {
        var __functionAddress = AL.getICD().alDeleteBuffers;
        $.DeleteBuffers(__functionAddress, n, bufferNames);
    }

    /** {@code ALvoid alDeleteBuffers(ALsizei n, ALuint const * bufferNames)} */
    public static @NativeType("ALvoid") void alDeleteBuffers(@NativeType("ALuint const *") IntBuffer bufferNames) {
        nalDeleteBuffers(bufferNames.remaining(), memAddress(bufferNames));
    }

    /** {@code ALvoid alDeleteBuffers(ALsizei n, ALuint const * bufferNames)} */
    public static @NativeType("ALvoid") void alDeleteBuffers(@NativeType("ALuint const *") int bufferName) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            var bufferNames = stack.ints(bufferName);
            nalDeleteBuffers(1, memAddress(bufferNames));
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ alDeleteBuffersDirect ] ---

    /** {@code ALvoid alDeleteBuffersDirect(ALCcontext * context, ALsizei n, ALuint const * bufferNames)} */
    public static void nalDeleteBuffersDirect(long context, int n, long bufferNames) {
        var __functionAddress = AL.getICD().alDeleteBuffersDirect;
        $.DeleteBuffersDirect(__functionAddress, context, n, bufferNames);
    }

    /** {@code ALvoid alDeleteBuffersDirect(ALCcontext * context, ALsizei n, ALuint const * bufferNames)} */
    public static @NativeType("ALvoid") void alDeleteBuffersDirect(@NativeType("ALCcontext *") long context, @NativeType("ALuint const *") IntBuffer bufferNames) {
        nalDeleteBuffersDirect(context, bufferNames.remaining(), memAddress(bufferNames));
    }

    /** {@code ALvoid alDeleteBuffersDirect(ALCcontext * context, ALsizei n, ALuint const * bufferNames)} */
    public static @NativeType("ALvoid") void alDeleteBuffersDirect(@NativeType("ALCcontext *") long context, @NativeType("ALuint const *") int bufferName) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            var bufferNames = stack.ints(bufferName);
            nalDeleteBuffersDirect(context, 1, memAddress(bufferNames));
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ alIsBuffer ] ---

    /** {@code ALboolean alIsBuffer(ALuint bufferName)} */
    public static @NativeType("ALboolean") boolean alIsBuffer(@NativeType("ALuint") int bufferName) {
        var __functionAddress = AL.getICD().alIsBuffer;
        return $.IsBuffer(__functionAddress, bufferName);
    }

    // --- [ alIsBufferDirect ] ---

    /** {@code ALboolean alIsBufferDirect(ALCcontext * context, ALuint bufferName)} */
    public static @NativeType("ALboolean") boolean alIsBufferDirect(@NativeType("ALCcontext *") long context, @NativeType("ALuint") int bufferName) {
        var __functionAddress = AL.getICD().alIsBufferDirect;
        return $.IsBufferDirect(__functionAddress, context, bufferName);
    }

    // --- [ alGetBufferf ] ---

    /** {@code ALvoid alGetBufferf(ALuint bufferName, ALenum paramName, ALfloat * value)} */
    public static void nalGetBufferf(int bufferName, int paramName, long value) {
        var __functionAddress = AL.getICD().alGetBufferf;
        $.GetBufferf(__functionAddress, bufferName, paramName, value);
    }

    /** {@code ALvoid alGetBufferf(ALuint bufferName, ALenum paramName, ALfloat * value)} */
    public static @NativeType("ALvoid") void alGetBufferf(@NativeType("ALuint") int bufferName, @NativeType("ALenum") int paramName, @NativeType("ALfloat *") FloatBuffer value) {
        if (CHECKS) {
            check(value, 1);
        }
        nalGetBufferf(bufferName, paramName, memAddress(value));
    }

    /** {@code ALvoid alGetBufferf(ALuint bufferName, ALenum paramName, ALfloat * value)} */
    public static @NativeType("ALvoid") float alGetBufferf(@NativeType("ALuint") int bufferName, @NativeType("ALenum") int paramName) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            var value = stack.callocFloat(1);
            nalGetBufferf(bufferName, paramName, memAddress(value));
            return value.get(0);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ alGetBufferfDirect ] ---

    /** {@code ALvoid alGetBufferfDirect(ALCcontext * context, ALuint bufferName, ALenum paramName, ALfloat * value)} */
    public static void nalGetBufferfDirect(long context, int bufferName, int paramName, long value) {
        var __functionAddress = AL.getICD().alGetBufferfDirect;
        $.GetBufferfDirect(__functionAddress, context, bufferName, paramName, value);
    }

    /** {@code ALvoid alGetBufferfDirect(ALCcontext * context, ALuint bufferName, ALenum paramName, ALfloat * value)} */
    public static @NativeType("ALvoid") void alGetBufferfDirect(@NativeType("ALCcontext *") long context, @NativeType("ALuint") int bufferName, @NativeType("ALenum") int paramName, @NativeType("ALfloat *") FloatBuffer value) {
        if (CHECKS) {
            check(value, 1);
        }
        nalGetBufferfDirect(context, bufferName, paramName, memAddress(value));
    }

    /** {@code ALvoid alGetBufferfDirect(ALCcontext * context, ALuint bufferName, ALenum paramName, ALfloat * value)} */
    public static @NativeType("ALvoid") float alGetBufferfDirect(@NativeType("ALCcontext *") long context, @NativeType("ALuint") int bufferName, @NativeType("ALenum") int paramName) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            var value = stack.callocFloat(1);
            nalGetBufferfDirect(context, bufferName, paramName, memAddress(value));
            return value.get(0);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ alGetBufferi ] ---

    /** {@code ALvoid alGetBufferi(ALuint bufferName, ALenum paramName, ALint * value)} */
    public static void nalGetBufferi(int bufferName, int paramName, long value) {
        var __functionAddress = AL.getICD().alGetBufferi;
        $.GetBufferi(__functionAddress, bufferName, paramName, value);
    }

    /** {@code ALvoid alGetBufferi(ALuint bufferName, ALenum paramName, ALint * value)} */
    public static @NativeType("ALvoid") void alGetBufferi(@NativeType("ALuint") int bufferName, @NativeType("ALenum") int paramName, @NativeType("ALint *") IntBuffer value) {
        if (CHECKS) {
            check(value, 1);
        }
        nalGetBufferi(bufferName, paramName, memAddress(value));
    }

    /** {@code ALvoid alGetBufferi(ALuint bufferName, ALenum paramName, ALint * value)} */
    public static @NativeType("ALvoid") int alGetBufferi(@NativeType("ALuint") int bufferName, @NativeType("ALenum") int paramName) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            var value = stack.callocInt(1);
            nalGetBufferi(bufferName, paramName, memAddress(value));
            return value.get(0);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ alGetBufferiDirect ] ---

    /** {@code ALvoid alGetBufferiDirect(ALCcontext * context, ALuint bufferName, ALenum paramName, ALint * value)} */
    public static void nalGetBufferiDirect(long context, int bufferName, int paramName, long value) {
        var __functionAddress = AL.getICD().alGetBufferiDirect;
        $.GetBufferiDirect(__functionAddress, context, bufferName, paramName, value);
    }

    /** {@code ALvoid alGetBufferiDirect(ALCcontext * context, ALuint bufferName, ALenum paramName, ALint * value)} */
    public static @NativeType("ALvoid") void alGetBufferiDirect(@NativeType("ALCcontext *") long context, @NativeType("ALuint") int bufferName, @NativeType("ALenum") int paramName, @NativeType("ALint *") IntBuffer value) {
        if (CHECKS) {
            check(value, 1);
        }
        nalGetBufferiDirect(context, bufferName, paramName, memAddress(value));
    }

    /** {@code ALvoid alGetBufferiDirect(ALCcontext * context, ALuint bufferName, ALenum paramName, ALint * value)} */
    public static @NativeType("ALvoid") int alGetBufferiDirect(@NativeType("ALCcontext *") long context, @NativeType("ALuint") int bufferName, @NativeType("ALenum") int paramName) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            var value = stack.callocInt(1);
            nalGetBufferiDirect(context, bufferName, paramName, memAddress(value));
            return value.get(0);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ alBufferData ] ---

    /** {@code ALvoid alBufferData(ALuint bufferName, ALenum format, ALvoid const * data, ALsizei size, ALsizei frequency)} */
    public static void nalBufferData(int bufferName, int format, long data, int size, int frequency) {
        var __functionAddress = AL.getICD().alBufferData;
        $.BufferData(__functionAddress, bufferName, format, data, size, frequency);
    }

    /** {@code ALvoid alBufferData(ALuint bufferName, ALenum format, ALvoid const * data, ALsizei size, ALsizei frequency)} */
    public static @NativeType("ALvoid") void alBufferData(@NativeType("ALuint") int bufferName, @NativeType("ALenum") int format, @NativeType("ALvoid const *") ByteBuffer data, @NativeType("ALsizei") int frequency) {
        nalBufferData(bufferName, format, memAddress(data), data.remaining(), frequency);
    }

    /** {@code ALvoid alBufferData(ALuint bufferName, ALenum format, ALvoid const * data, ALsizei size, ALsizei frequency)} */
    public static @NativeType("ALvoid") void alBufferData(@NativeType("ALuint") int bufferName, @NativeType("ALenum") int format, @NativeType("ALvoid const *") ShortBuffer data, @NativeType("ALsizei") int frequency) {
        nalBufferData(bufferName, format, memAddress(data), data.remaining() << 1, frequency);
    }

    /** {@code ALvoid alBufferData(ALuint bufferName, ALenum format, ALvoid const * data, ALsizei size, ALsizei frequency)} */
    public static @NativeType("ALvoid") void alBufferData(@NativeType("ALuint") int bufferName, @NativeType("ALenum") int format, @NativeType("ALvoid const *") IntBuffer data, @NativeType("ALsizei") int frequency) {
        nalBufferData(bufferName, format, memAddress(data), data.remaining() << 2, frequency);
    }

    /** {@code ALvoid alBufferData(ALuint bufferName, ALenum format, ALvoid const * data, ALsizei size, ALsizei frequency)} */
    public static @NativeType("ALvoid") void alBufferData(@NativeType("ALuint") int bufferName, @NativeType("ALenum") int format, @NativeType("ALvoid const *") FloatBuffer data, @NativeType("ALsizei") int frequency) {
        nalBufferData(bufferName, format, memAddress(data), data.remaining() << 2, frequency);
    }

    // --- [ alBufferDataDirect ] ---

    /** {@code ALvoid alBufferDataDirect(ALCcontext * context, ALuint bufferName, ALenum format, ALvoid const * data, ALsizei size, ALsizei frequency)} */
    public static void nalBufferDataDirect(long context, int bufferName, int format, long data, int size, int frequency) {
        var __functionAddress = AL.getICD().alBufferDataDirect;
        $.BufferDataDirect(__functionAddress, context, bufferName, format, data, size, frequency);
    }

    /** {@code ALvoid alBufferDataDirect(ALCcontext * context, ALuint bufferName, ALenum format, ALvoid const * data, ALsizei size, ALsizei frequency)} */
    public static @NativeType("ALvoid") void alBufferDataDirect(@NativeType("ALCcontext *") long context, @NativeType("ALuint") int bufferName, @NativeType("ALenum") int format, @NativeType("ALvoid const *") ByteBuffer data, @NativeType("ALsizei") int frequency) {
        nalBufferDataDirect(context, bufferName, format, memAddress(data), data.remaining(), frequency);
    }

    /** {@code ALvoid alBufferDataDirect(ALCcontext * context, ALuint bufferName, ALenum format, ALvoid const * data, ALsizei size, ALsizei frequency)} */
    public static @NativeType("ALvoid") void alBufferDataDirect(@NativeType("ALCcontext *") long context, @NativeType("ALuint") int bufferName, @NativeType("ALenum") int format, @NativeType("ALvoid const *") ShortBuffer data, @NativeType("ALsizei") int frequency) {
        nalBufferDataDirect(context, bufferName, format, memAddress(data), data.remaining() << 1, frequency);
    }

    /** {@code ALvoid alBufferDataDirect(ALCcontext * context, ALuint bufferName, ALenum format, ALvoid const * data, ALsizei size, ALsizei frequency)} */
    public static @NativeType("ALvoid") void alBufferDataDirect(@NativeType("ALCcontext *") long context, @NativeType("ALuint") int bufferName, @NativeType("ALenum") int format, @NativeType("ALvoid const *") IntBuffer data, @NativeType("ALsizei") int frequency) {
        nalBufferDataDirect(context, bufferName, format, memAddress(data), data.remaining() << 2, frequency);
    }

    /** {@code ALvoid alBufferDataDirect(ALCcontext * context, ALuint bufferName, ALenum format, ALvoid const * data, ALsizei size, ALsizei frequency)} */
    public static @NativeType("ALvoid") void alBufferDataDirect(@NativeType("ALCcontext *") long context, @NativeType("ALuint") int bufferName, @NativeType("ALenum") int format, @NativeType("ALvoid const *") FloatBuffer data, @NativeType("ALsizei") int frequency) {
        nalBufferDataDirect(context, bufferName, format, memAddress(data), data.remaining() << 2, frequency);
    }

    // --- [ alGetEnumValue ] ---

    /** {@code ALenum alGetEnumValue(ALchar const * enumName)} */
    public static int nalGetEnumValue(long enumName) {
        var __functionAddress = AL.getICD().alGetEnumValue;
        return $.GetEnumValue(__functionAddress, enumName);
    }

    /** {@code ALenum alGetEnumValue(ALchar const * enumName)} */
    public static @NativeType("ALenum") int alGetEnumValue(@NativeType("ALchar const *") ByteBuffer enumName) {
        if (CHECKS) {
            checkNT1(enumName);
        }
        return nalGetEnumValue(memAddress(enumName));
    }

    /** {@code ALenum alGetEnumValue(ALchar const * enumName)} */
    public static @NativeType("ALenum") int alGetEnumValue(@NativeType("ALchar const *") CharSequence enumName) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nASCII(enumName, true);
            var enumNameEncoded = stack.getPointerAddress();
            return nalGetEnumValue(enumNameEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ alGetEnumValueDirect ] ---

    /** {@code ALenum alGetEnumValueDirect(ALCcontext * context, ALchar const * enumName)} */
    public static int nalGetEnumValueDirect(long context, long enumName) {
        var __functionAddress = AL.getICD().alGetEnumValueDirect;
        return $.GetEnumValueDirect(__functionAddress, context, enumName);
    }

    /** {@code ALenum alGetEnumValueDirect(ALCcontext * context, ALchar const * enumName)} */
    public static @NativeType("ALenum") int alGetEnumValueDirect(@NativeType("ALCcontext *") long context, @NativeType("ALchar const *") ByteBuffer enumName) {
        if (CHECKS) {
            checkNT1(enumName);
        }
        return nalGetEnumValueDirect(context, memAddress(enumName));
    }

    /** {@code ALenum alGetEnumValueDirect(ALCcontext * context, ALchar const * enumName)} */
    public static @NativeType("ALenum") int alGetEnumValueDirect(@NativeType("ALCcontext *") long context, @NativeType("ALchar const *") CharSequence enumName) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nASCII(enumName, true);
            var enumNameEncoded = stack.getPointerAddress();
            return nalGetEnumValueDirect(context, enumNameEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ alGetProcAddress ] ---

    /** {@code ALvoid * alGetProcAddress(ALchar const * funcName)} */
    public static long nalGetProcAddress(long funcName) {
        var __functionAddress = AL.getICD().alGetProcAddress;
        return $.GetProcAddress(__functionAddress, funcName);
    }

    /** {@code ALvoid * alGetProcAddress(ALchar const * funcName)} */
    public static @NativeType("ALvoid *") long alGetProcAddress(@NativeType("ALchar const *") ByteBuffer funcName) {
        if (CHECKS) {
            checkNT1(funcName);
        }
        return nalGetProcAddress(memAddress(funcName));
    }

    /** {@code ALvoid * alGetProcAddress(ALchar const * funcName)} */
    public static @NativeType("ALvoid *") long alGetProcAddress(@NativeType("ALchar const *") CharSequence funcName) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nASCII(funcName, true);
            var funcNameEncoded = stack.getPointerAddress();
            return nalGetProcAddress(funcNameEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ alGetProcAddressDirect ] ---

    /** {@code ALvoid * alGetProcAddressDirect(ALCcontext * context, ALchar const * funcName)} */
    public static long nalGetProcAddressDirect(long context, long funcName) {
        var __functionAddress = AL.getICD().alGetProcAddressDirect;
        return $.GetProcAddressDirect(__functionAddress, context, funcName);
    }

    /** {@code ALvoid * alGetProcAddressDirect(ALCcontext * context, ALchar const * funcName)} */
    public static @NativeType("ALvoid *") long alGetProcAddressDirect(@NativeType("ALCcontext *") long context, @NativeType("ALchar const *") ByteBuffer funcName) {
        if (CHECKS) {
            checkNT1(funcName);
        }
        return nalGetProcAddressDirect(context, memAddress(funcName));
    }

    /** {@code ALvoid * alGetProcAddressDirect(ALCcontext * context, ALchar const * funcName)} */
    public static @NativeType("ALvoid *") long alGetProcAddressDirect(@NativeType("ALCcontext *") long context, @NativeType("ALchar const *") CharSequence funcName) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nASCII(funcName, true);
            var funcNameEncoded = stack.getPointerAddress();
            return nalGetProcAddressDirect(context, funcNameEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ alIsExtensionPresent ] ---

    /** {@code ALCboolean alIsExtensionPresent(ALchar const * extName)} */
    public static boolean nalIsExtensionPresent(long extName) {
        var __functionAddress = AL.getICD().alIsExtensionPresent;
        return $.IsExtensionPresent(__functionAddress, extName);
    }

    /** {@code ALCboolean alIsExtensionPresent(ALchar const * extName)} */
    public static @NativeType("ALCboolean") boolean alIsExtensionPresent(@NativeType("ALchar const *") ByteBuffer extName) {
        if (CHECKS) {
            checkNT1(extName);
        }
        return nalIsExtensionPresent(memAddress(extName));
    }

    /** {@code ALCboolean alIsExtensionPresent(ALchar const * extName)} */
    public static @NativeType("ALCboolean") boolean alIsExtensionPresent(@NativeType("ALchar const *") CharSequence extName) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nASCII(extName, true);
            var extNameEncoded = stack.getPointerAddress();
            return nalIsExtensionPresent(extNameEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ alIsExtensionPresentDirect ] ---

    /** {@code ALCboolean alIsExtensionPresentDirect(ALCcontext * context, ALchar const * extName)} */
    public static boolean nalIsExtensionPresentDirect(long context, long extName) {
        var __functionAddress = AL.getICD().alIsExtensionPresentDirect;
        return $.IsExtensionPresentDirect(__functionAddress, context, extName);
    }

    /** {@code ALCboolean alIsExtensionPresentDirect(ALCcontext * context, ALchar const * extName)} */
    public static @NativeType("ALCboolean") boolean alIsExtensionPresentDirect(@NativeType("ALCcontext *") long context, @NativeType("ALchar const *") ByteBuffer extName) {
        if (CHECKS) {
            checkNT1(extName);
        }
        return nalIsExtensionPresentDirect(context, memAddress(extName));
    }

    /** {@code ALCboolean alIsExtensionPresentDirect(ALCcontext * context, ALchar const * extName)} */
    public static @NativeType("ALCboolean") boolean alIsExtensionPresentDirect(@NativeType("ALCcontext *") long context, @NativeType("ALchar const *") CharSequence extName) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nASCII(extName, true);
            var extNameEncoded = stack.getPointerAddress();
            return nalIsExtensionPresentDirect(context, extNameEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

}