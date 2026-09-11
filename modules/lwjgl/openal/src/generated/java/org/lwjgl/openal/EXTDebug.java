/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.openal;

import org.jspecify.annotations.*;

import java.lang.foreign.*;
import java.nio.*;

import org.lwjgl.*;
import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.Checks.*;
import static org.lwjgl.system.MemoryStack.*;
import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

public class EXTDebug {

    public static final Binding $ = ffmGenerate(Binding.class, ALC.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("al")
    public interface Binding {
        void DebugMessageCallbackEXT(MemorySegment __functionAddress, @FFMNullable @FFMPointer long callback, @FFMNullable @FFMPointer long userParam);
        void DebugMessageCallbackDirectEXT(MemorySegment __functionAddress, @FFMPointer long context, @FFMNullable @FFMPointer long callback, @FFMNullable @FFMPointer long userParam);
        void DebugMessageInsertEXT(MemorySegment __functionAddress, int source, int type, @FFMUnsigned int id, int severity, int length, @FFMPointer long message);
        void DebugMessageInsertDirectEXT(MemorySegment __functionAddress, @FFMPointer long context, int source, int type, @FFMUnsigned int id, int severity, int length, @FFMPointer long message);
        void DebugMessageControlEXT(MemorySegment __functionAddress, int source, int type, int severity, int count, @FFMNullable @FFMPointer long ids, boolean enable);
        void DebugMessageControlDirectEXT(MemorySegment __functionAddress, @FFMPointer long context, int source, int type, int severity, int count, @FFMNullable @FFMPointer long ids, boolean enable);
        void PushDebugGroupEXT(MemorySegment __functionAddress, int source, @FFMUnsigned int id, int length, @FFMPointer long message);
        void PushDebugGroupDirectEXT(MemorySegment __functionAddress, @FFMPointer long context, int source, @FFMUnsigned int id, int length, @FFMPointer long message);
        void PopDebugGroupEXT(MemorySegment __functionAddress);
        void PopDebugGroupDirectEXT(MemorySegment __functionAddress, @FFMPointer long context);
        int GetDebugMessageLogEXT(MemorySegment __functionAddress, @FFMUnsigned int count, int logBufSize, @FFMNullable @FFMPointer long sources, @FFMNullable @FFMPointer long types, @FFMNullable @FFMPointer long ids, @FFMNullable @FFMPointer long severities, @FFMNullable @FFMPointer long lengths, @FFMNullable @FFMPointer long logBuf);
        int GetDebugMessageLogDirectEXT(MemorySegment __functionAddress, @FFMPointer long context, @FFMUnsigned int count, int logBufSize, @FFMNullable @FFMPointer long sources, @FFMNullable @FFMPointer long types, @FFMNullable @FFMPointer long ids, @FFMNullable @FFMPointer long severities, @FFMNullable @FFMPointer long lengths, @FFMNullable @FFMPointer long logBuf);
        void ObjectLabelEXT(MemorySegment __functionAddress, int identifier, @FFMUnsigned int name, int length, @FFMPointer long label);
        void ObjectLabelDirectEXT(MemorySegment __functionAddress, @FFMPointer long context, int identifier, @FFMUnsigned int name, int length, @FFMPointer long label);
        void GetObjectLabelEXT(MemorySegment __functionAddress, int identifier, @FFMUnsigned int name, int bufSize, @FFMPointer long length, @FFMNullable @FFMPointer long label);
        void GetObjectLabelDirectEXT(MemorySegment __functionAddress, @FFMPointer long context, int identifier, @FFMUnsigned int name, int bufSize, @FFMPointer long length, @FFMNullable @FFMPointer long label);
        @FFMPointer long GetPointerEXT(MemorySegment __functionAddress, int pname);
        @FFMPointer long GetPointerDirectEXT(MemorySegment __functionAddress, @FFMPointer long context, int pname);
        void GetPointervEXT(MemorySegment __functionAddress, int pname, @FFMPointer long values);
        void GetPointervDirectEXT(MemorySegment __functionAddress, @FFMPointer long context, int pname, @FFMPointer long values);
    }

    public static final int ALC_CONTEXT_FLAGS_EXT = 0x19CF;

    public static final int ALC_CONTEXT_DEBUG_BIT_EXT = 0x1;

    public static final int AL_CONTEXT_FLAGS_EXT = 0x19CF;

    public static final int AL_CONTEXT_DEBUG_BIT_EXT = 0x1;

    public static final int AL_DEBUG_OUTPUT_EXT = 0x19B2;

    public static final int
        AL_DEBUG_CALLBACK_FUNCTION_EXT   = 0x19B3,
        AL_DEBUG_CALLBACK_USER_PARAM_EXT = 0x19B4;

    public static final int
        AL_DEBUG_SOURCE_API_EXT          = 0x19B5,
        AL_DEBUG_SOURCE_AUDIO_SYSTEM_EXT = 0x19B6,
        AL_DEBUG_SOURCE_THIRD_PARTY_EXT  = 0x19B7,
        AL_DEBUG_SOURCE_APPLICATION_EXT  = 0x19B8,
        AL_DEBUG_SOURCE_OTHER_EXT        = 0x19B9;

    public static final int
        AL_DEBUG_TYPE_ERROR_EXT               = 0x19BA,
        AL_DEBUG_TYPE_DEPRECATED_BEHAVIOR_EXT = 0x19BB,
        AL_DEBUG_TYPE_UNDEFINED_BEHAVIOR_EXT  = 0x19BC,
        AL_DEBUG_TYPE_PORTABILITY_EXT         = 0x19BD,
        AL_DEBUG_TYPE_PERFORMANCE_EXT         = 0x19BE,
        AL_DEBUG_TYPE_MARKER_EXT              = 0x19BF,
        AL_DEBUG_TYPE_OTHER_EXT               = 0x19C2;

    public static final int
        AL_DEBUG_TYPE_PUSH_GROUP_EXT = 0x19C0,
        AL_DEBUG_TYPE_POP_GROUP_EXT  = 0x19C1;

    public static final int
        AL_DEBUG_SEVERITY_HIGH_EXT         = 0x19C3,
        AL_DEBUG_SEVERITY_MEDIUM_EXT       = 0x19C4,
        AL_DEBUG_SEVERITY_LOW_EXT          = 0x19C5,
        AL_DEBUG_SEVERITY_NOTIFICATION_EXT = 0x19C6;

    public static final int AL_DONT_CARE_EXT = 0x2;

    public static final int
        AL_DEBUG_LOGGED_MESSAGES_EXT            = 0x19C7,
        AL_DEBUG_NEXT_LOGGED_MESSAGE_LENGTH_EXT = 0x19C8,
        AL_MAX_DEBUG_MESSAGE_LENGTH_EXT         = 0x19C9,
        AL_MAX_DEBUG_LOGGED_MESSAGES_EXT        = 0x19CA,
        AL_MAX_DEBUG_GROUP_STACK_DEPTH_EXT      = 0x19CB,
        AL_MAX_LABEL_LENGTH_EXT                 = 0x19CC;

    public static final int
        AL_STACK_OVERFLOW_EXT  = 0x19CD,
        AL_STACK_UNDERFLOW_EXT = 0x19CE;

    public static final int
        AL_BUFFER_EXT = 0x1009,
        AL_SOURCE_EXT = 0x19D0;

    public static final int
        AL_FILTER_EXT                = 0x19D1,
        AL_EFFECT_EXT                = 0x19D2,
        AL_AUXILIARY_EFFECT_SLOT_EXT = 0x19D3;

    protected EXTDebug() {
        throw new UnsupportedOperationException();
    }

    // --- [ alDebugMessageCallbackEXT ] ---

    /** {@code ALvoid alDebugMessageCallbackEXT(ALDEBUGPROCEXT callback, ALvoid * userParam)} */
    public static void nalDebugMessageCallbackEXT(long callback, long userParam) {
        var __functionAddress = AL.getICD().alDebugMessageCallbackEXT;
        $.DebugMessageCallbackEXT(__functionAddress, callback, userParam);
    }

    /** {@code ALvoid alDebugMessageCallbackEXT(ALDEBUGPROCEXT callback, ALvoid * userParam)} */
    public static @NativeType("ALvoid") void alDebugMessageCallbackEXT(@Nullable @NativeType("ALDEBUGPROCEXT") EXTDebugProc callback, @NativeType("ALvoid *") long userParam) {
        nalDebugMessageCallbackEXT(memAddressSafe(callback), userParam);
    }

    // --- [ alDebugMessageCallbackDirectEXT ] ---

    /** {@code ALvoid alDebugMessageCallbackDirectEXT(ALCcontext * context, ALDEBUGPROCEXT callback, ALvoid * userParam)} */
    public static void nalDebugMessageCallbackDirectEXT(long context, long callback, long userParam) {
        var __functionAddress = AL.getICD().alDebugMessageCallbackDirectEXT;
        $.DebugMessageCallbackDirectEXT(__functionAddress, context, callback, userParam);
    }

    /** {@code ALvoid alDebugMessageCallbackDirectEXT(ALCcontext * context, ALDEBUGPROCEXT callback, ALvoid * userParam)} */
    public static @NativeType("ALvoid") void alDebugMessageCallbackDirectEXT(@NativeType("ALCcontext *") long context, @Nullable @NativeType("ALDEBUGPROCEXT") EXTDebugProc callback, @NativeType("ALvoid *") long userParam) {
        nalDebugMessageCallbackDirectEXT(context, memAddressSafe(callback), userParam);
    }

    // --- [ alDebugMessageInsertEXT ] ---

    /** {@code ALvoid alDebugMessageInsertEXT(ALenum source, ALenum type, ALuint id, ALenum severity, ALsizei length, ALchar const * message)} */
    public static void nalDebugMessageInsertEXT(int source, int type, int id, int severity, int length, long message) {
        var __functionAddress = AL.getICD().alDebugMessageInsertEXT;
        $.DebugMessageInsertEXT(__functionAddress, source, type, id, severity, length, message);
    }

    /** {@code ALvoid alDebugMessageInsertEXT(ALenum source, ALenum type, ALuint id, ALenum severity, ALsizei length, ALchar const * message)} */
    public static @NativeType("ALvoid") void alDebugMessageInsertEXT(@NativeType("ALenum") int source, @NativeType("ALenum") int type, @NativeType("ALuint") int id, @NativeType("ALenum") int severity, @NativeType("ALchar const *") ByteBuffer message) {
        nalDebugMessageInsertEXT(source, type, id, severity, message.remaining(), memAddress(message));
    }

    /** {@code ALvoid alDebugMessageInsertEXT(ALenum source, ALenum type, ALuint id, ALenum severity, ALsizei length, ALchar const * message)} */
    public static @NativeType("ALvoid") void alDebugMessageInsertEXT(@NativeType("ALenum") int source, @NativeType("ALenum") int type, @NativeType("ALuint") int id, @NativeType("ALenum") int severity, @NativeType("ALchar const *") CharSequence message) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            var messageEncodedLength = stack.nUTF8(message, false);
            var messageEncoded = stack.getPointerAddress();
            nalDebugMessageInsertEXT(source, type, id, severity, messageEncodedLength, messageEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ alDebugMessageInsertDirectEXT ] ---

    /** {@code ALvoid alDebugMessageInsertDirectEXT(ALCcontext * context, ALenum source, ALenum type, ALuint id, ALenum severity, ALsizei length, ALchar const * message)} */
    public static void nalDebugMessageInsertDirectEXT(long context, int source, int type, int id, int severity, int length, long message) {
        var __functionAddress = AL.getICD().alDebugMessageInsertDirectEXT;
        $.DebugMessageInsertDirectEXT(__functionAddress, context, source, type, id, severity, length, message);
    }

    /** {@code ALvoid alDebugMessageInsertDirectEXT(ALCcontext * context, ALenum source, ALenum type, ALuint id, ALenum severity, ALsizei length, ALchar const * message)} */
    public static @NativeType("ALvoid") void alDebugMessageInsertDirectEXT(@NativeType("ALCcontext *") long context, @NativeType("ALenum") int source, @NativeType("ALenum") int type, @NativeType("ALuint") int id, @NativeType("ALenum") int severity, @NativeType("ALchar const *") ByteBuffer message) {
        nalDebugMessageInsertDirectEXT(context, source, type, id, severity, message.remaining(), memAddress(message));
    }

    /** {@code ALvoid alDebugMessageInsertDirectEXT(ALCcontext * context, ALenum source, ALenum type, ALuint id, ALenum severity, ALsizei length, ALchar const * message)} */
    public static @NativeType("ALvoid") void alDebugMessageInsertDirectEXT(@NativeType("ALCcontext *") long context, @NativeType("ALenum") int source, @NativeType("ALenum") int type, @NativeType("ALuint") int id, @NativeType("ALenum") int severity, @NativeType("ALchar const *") CharSequence message) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            var messageEncodedLength = stack.nUTF8(message, false);
            var messageEncoded = stack.getPointerAddress();
            nalDebugMessageInsertDirectEXT(context, source, type, id, severity, messageEncodedLength, messageEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ alDebugMessageControlEXT ] ---

    /** {@code ALvoid alDebugMessageControlEXT(ALenum source, ALenum type, ALenum severity, ALsizei count, ALuint const * ids, ALboolean enable)} */
    public static void nalDebugMessageControlEXT(int source, int type, int severity, int count, long ids, boolean enable) {
        var __functionAddress = AL.getICD().alDebugMessageControlEXT;
        $.DebugMessageControlEXT(__functionAddress, source, type, severity, count, ids, enable);
    }

    /** {@code ALvoid alDebugMessageControlEXT(ALenum source, ALenum type, ALenum severity, ALsizei count, ALuint const * ids, ALboolean enable)} */
    public static @NativeType("ALvoid") void alDebugMessageControlEXT(@NativeType("ALenum") int source, @NativeType("ALenum") int type, @NativeType("ALenum") int severity, @Nullable @NativeType("ALuint const *") IntBuffer ids, @NativeType("ALboolean") boolean enable) {
        nalDebugMessageControlEXT(source, type, severity, remainingSafe(ids), memAddressSafe(ids), enable);
    }

    // --- [ alDebugMessageControlDirectEXT ] ---

    /** {@code ALvoid alDebugMessageControlDirectEXT(ALCcontext * context, ALenum source, ALenum type, ALenum severity, ALsizei count, ALuint const * ids, ALboolean enable)} */
    public static void nalDebugMessageControlDirectEXT(long context, int source, int type, int severity, int count, long ids, boolean enable) {
        var __functionAddress = AL.getICD().alDebugMessageControlDirectEXT;
        $.DebugMessageControlDirectEXT(__functionAddress, context, source, type, severity, count, ids, enable);
    }

    /** {@code ALvoid alDebugMessageControlDirectEXT(ALCcontext * context, ALenum source, ALenum type, ALenum severity, ALsizei count, ALuint const * ids, ALboolean enable)} */
    public static @NativeType("ALvoid") void alDebugMessageControlDirectEXT(@NativeType("ALCcontext *") long context, @NativeType("ALenum") int source, @NativeType("ALenum") int type, @NativeType("ALenum") int severity, @Nullable @NativeType("ALuint const *") IntBuffer ids, @NativeType("ALboolean") boolean enable) {
        nalDebugMessageControlDirectEXT(context, source, type, severity, remainingSafe(ids), memAddressSafe(ids), enable);
    }

    // --- [ alPushDebugGroupEXT ] ---

    /** {@code ALvoid alPushDebugGroupEXT(ALenum source, ALuint id, ALsizei length, ALchar const * message)} */
    public static void nalPushDebugGroupEXT(int source, int id, int length, long message) {
        var __functionAddress = AL.getICD().alPushDebugGroupEXT;
        $.PushDebugGroupEXT(__functionAddress, source, id, length, message);
    }

    /** {@code ALvoid alPushDebugGroupEXT(ALenum source, ALuint id, ALsizei length, ALchar const * message)} */
    public static @NativeType("ALvoid") void alPushDebugGroupEXT(@NativeType("ALenum") int source, @NativeType("ALuint") int id, @NativeType("ALchar const *") ByteBuffer message) {
        nalPushDebugGroupEXT(source, id, message.remaining(), memAddress(message));
    }

    /** {@code ALvoid alPushDebugGroupEXT(ALenum source, ALuint id, ALsizei length, ALchar const * message)} */
    public static @NativeType("ALvoid") void alPushDebugGroupEXT(@NativeType("ALenum") int source, @NativeType("ALuint") int id, @NativeType("ALchar const *") CharSequence message) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            var messageEncodedLength = stack.nUTF8(message, false);
            var messageEncoded = stack.getPointerAddress();
            nalPushDebugGroupEXT(source, id, messageEncodedLength, messageEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ alPushDebugGroupDirectEXT ] ---

    /** {@code ALvoid alPushDebugGroupDirectEXT(ALCcontext * context, ALenum source, ALuint id, ALsizei length, ALchar const * message)} */
    public static void nalPushDebugGroupDirectEXT(long context, int source, int id, int length, long message) {
        var __functionAddress = AL.getICD().alPushDebugGroupDirectEXT;
        $.PushDebugGroupDirectEXT(__functionAddress, context, source, id, length, message);
    }

    /** {@code ALvoid alPushDebugGroupDirectEXT(ALCcontext * context, ALenum source, ALuint id, ALsizei length, ALchar const * message)} */
    public static @NativeType("ALvoid") void alPushDebugGroupDirectEXT(@NativeType("ALCcontext *") long context, @NativeType("ALenum") int source, @NativeType("ALuint") int id, @NativeType("ALchar const *") ByteBuffer message) {
        nalPushDebugGroupDirectEXT(context, source, id, message.remaining(), memAddress(message));
    }

    /** {@code ALvoid alPushDebugGroupDirectEXT(ALCcontext * context, ALenum source, ALuint id, ALsizei length, ALchar const * message)} */
    public static @NativeType("ALvoid") void alPushDebugGroupDirectEXT(@NativeType("ALCcontext *") long context, @NativeType("ALenum") int source, @NativeType("ALuint") int id, @NativeType("ALchar const *") CharSequence message) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            var messageEncodedLength = stack.nUTF8(message, false);
            var messageEncoded = stack.getPointerAddress();
            nalPushDebugGroupDirectEXT(context, source, id, messageEncodedLength, messageEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ alPopDebugGroupEXT ] ---

    /** {@code ALvoid alPopDebugGroupEXT(void)} */
    public static @NativeType("ALvoid") void alPopDebugGroupEXT() {
        var __functionAddress = AL.getICD().alPopDebugGroupEXT;
        $.PopDebugGroupEXT(__functionAddress);
    }

    // --- [ alPopDebugGroupDirectEXT ] ---

    /** {@code ALvoid alPopDebugGroupDirectEXT(ALCcontext * context)} */
    public static @NativeType("ALvoid") void alPopDebugGroupDirectEXT(@NativeType("ALCcontext *") long context) {
        var __functionAddress = AL.getICD().alPopDebugGroupDirectEXT;
        $.PopDebugGroupDirectEXT(__functionAddress, context);
    }

    // --- [ alGetDebugMessageLogEXT ] ---

    /** {@code ALuint alGetDebugMessageLogEXT(ALuint count, ALsizei logBufSize, ALenum * sources, ALenum * types, ALuint * ids, ALenum * severities, ALsizei * lengths, ALchar * logBuf)} */
    public static int nalGetDebugMessageLogEXT(int count, int logBufSize, long sources, long types, long ids, long severities, long lengths, long logBuf) {
        var __functionAddress = AL.getICD().alGetDebugMessageLogEXT;
        return $.GetDebugMessageLogEXT(__functionAddress, count, logBufSize, sources, types, ids, severities, lengths, logBuf);
    }

    /** {@code ALuint alGetDebugMessageLogEXT(ALuint count, ALsizei logBufSize, ALenum * sources, ALenum * types, ALuint * ids, ALenum * severities, ALsizei * lengths, ALchar * logBuf)} */
    public static @NativeType("ALuint") int alGetDebugMessageLogEXT(@Nullable @NativeType("ALenum *") IntBuffer sources, @Nullable @NativeType("ALenum *") IntBuffer types, @Nullable @NativeType("ALuint *") IntBuffer ids, @Nullable @NativeType("ALenum *") IntBuffer severities, @Nullable @NativeType("ALsizei *") IntBuffer lengths, @Nullable @NativeType("ALchar *") ByteBuffer logBuf) {
        if (CHECKS) {
            checkSafe(types, remainingSafe(sources));
            checkSafe(ids, remainingSafe(sources));
            checkSafe(severities, remainingSafe(sources));
            checkSafe(lengths, remainingSafe(sources));
        }
        return nalGetDebugMessageLogEXT(remainingSafe(sources), remainingSafe(logBuf), memAddressSafe(sources), memAddressSafe(types), memAddressSafe(ids), memAddressSafe(severities), memAddressSafe(lengths), memAddressSafe(logBuf));
    }

    // --- [ alGetDebugMessageLogDirectEXT ] ---

    /** {@code ALuint alGetDebugMessageLogDirectEXT(ALCcontext * context, ALuint count, ALsizei logBufSize, ALenum * sources, ALenum * types, ALuint * ids, ALenum * severities, ALsizei * lengths, ALchar * logBuf)} */
    public static int nalGetDebugMessageLogDirectEXT(long context, int count, int logBufSize, long sources, long types, long ids, long severities, long lengths, long logBuf) {
        var __functionAddress = AL.getICD().alGetDebugMessageLogDirectEXT;
        return $.GetDebugMessageLogDirectEXT(__functionAddress, context, count, logBufSize, sources, types, ids, severities, lengths, logBuf);
    }

    /** {@code ALuint alGetDebugMessageLogDirectEXT(ALCcontext * context, ALuint count, ALsizei logBufSize, ALenum * sources, ALenum * types, ALuint * ids, ALenum * severities, ALsizei * lengths, ALchar * logBuf)} */
    public static @NativeType("ALuint") int alGetDebugMessageLogDirectEXT(@NativeType("ALCcontext *") long context, @Nullable @NativeType("ALenum *") IntBuffer sources, @Nullable @NativeType("ALenum *") IntBuffer types, @Nullable @NativeType("ALuint *") IntBuffer ids, @Nullable @NativeType("ALenum *") IntBuffer severities, @Nullable @NativeType("ALsizei *") IntBuffer lengths, @Nullable @NativeType("ALchar *") ByteBuffer logBuf) {
        if (CHECKS) {
            checkSafe(types, remainingSafe(sources));
            checkSafe(ids, remainingSafe(sources));
            checkSafe(severities, remainingSafe(sources));
            checkSafe(lengths, remainingSafe(sources));
        }
        return nalGetDebugMessageLogDirectEXT(context, remainingSafe(sources), remainingSafe(logBuf), memAddressSafe(sources), memAddressSafe(types), memAddressSafe(ids), memAddressSafe(severities), memAddressSafe(lengths), memAddressSafe(logBuf));
    }

    // --- [ alObjectLabelEXT ] ---

    /** {@code ALvoid alObjectLabelEXT(ALenum identifier, ALuint name, ALsizei length, ALchar const * label)} */
    public static void nalObjectLabelEXT(int identifier, int name, int length, long label) {
        var __functionAddress = AL.getICD().alObjectLabelEXT;
        $.ObjectLabelEXT(__functionAddress, identifier, name, length, label);
    }

    /** {@code ALvoid alObjectLabelEXT(ALenum identifier, ALuint name, ALsizei length, ALchar const * label)} */
    public static @NativeType("ALvoid") void alObjectLabelEXT(@NativeType("ALenum") int identifier, @NativeType("ALuint") int name, @NativeType("ALchar const *") ByteBuffer label) {
        nalObjectLabelEXT(identifier, name, label.remaining(), memAddress(label));
    }

    /** {@code ALvoid alObjectLabelEXT(ALenum identifier, ALuint name, ALsizei length, ALchar const * label)} */
    public static @NativeType("ALvoid") void alObjectLabelEXT(@NativeType("ALenum") int identifier, @NativeType("ALuint") int name, @NativeType("ALchar const *") CharSequence label) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            var labelEncodedLength = stack.nUTF8(label, false);
            var labelEncoded = stack.getPointerAddress();
            nalObjectLabelEXT(identifier, name, labelEncodedLength, labelEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ alObjectLabelDirectEXT ] ---

    /** {@code ALvoid alObjectLabelDirectEXT(ALCcontext * context, ALenum identifier, ALuint name, ALsizei length, ALchar const * label)} */
    public static void nalObjectLabelDirectEXT(long context, int identifier, int name, int length, long label) {
        var __functionAddress = AL.getICD().alObjectLabelDirectEXT;
        $.ObjectLabelDirectEXT(__functionAddress, context, identifier, name, length, label);
    }

    /** {@code ALvoid alObjectLabelDirectEXT(ALCcontext * context, ALenum identifier, ALuint name, ALsizei length, ALchar const * label)} */
    public static @NativeType("ALvoid") void alObjectLabelDirectEXT(@NativeType("ALCcontext *") long context, @NativeType("ALenum") int identifier, @NativeType("ALuint") int name, @NativeType("ALchar const *") ByteBuffer label) {
        nalObjectLabelDirectEXT(context, identifier, name, label.remaining(), memAddress(label));
    }

    /** {@code ALvoid alObjectLabelDirectEXT(ALCcontext * context, ALenum identifier, ALuint name, ALsizei length, ALchar const * label)} */
    public static @NativeType("ALvoid") void alObjectLabelDirectEXT(@NativeType("ALCcontext *") long context, @NativeType("ALenum") int identifier, @NativeType("ALuint") int name, @NativeType("ALchar const *") CharSequence label) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            var labelEncodedLength = stack.nUTF8(label, false);
            var labelEncoded = stack.getPointerAddress();
            nalObjectLabelDirectEXT(context, identifier, name, labelEncodedLength, labelEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ alGetObjectLabelEXT ] ---

    /** {@code ALvoid alGetObjectLabelEXT(ALenum identifier, ALuint name, ALsizei bufSize, ALsizei * length, ALchar * label)} */
    public static void nalGetObjectLabelEXT(int identifier, int name, int bufSize, long length, long label) {
        var __functionAddress = AL.getICD().alGetObjectLabelEXT;
        $.GetObjectLabelEXT(__functionAddress, identifier, name, bufSize, length, label);
    }

    /** {@code ALvoid alGetObjectLabelEXT(ALenum identifier, ALuint name, ALsizei bufSize, ALsizei * length, ALchar * label)} */
    public static @NativeType("ALvoid") void alGetObjectLabelEXT(@NativeType("ALenum") int identifier, @NativeType("ALuint") int name, @NativeType("ALsizei *") IntBuffer length, @Nullable @NativeType("ALchar *") ByteBuffer label) {
        if (CHECKS) {
            check(length, 1);
        }
        nalGetObjectLabelEXT(identifier, name, remainingSafe(label), memAddress(length), memAddressSafe(label));
    }

    // --- [ alGetObjectLabelDirectEXT ] ---

    /** {@code ALvoid alGetObjectLabelDirectEXT(ALCcontext * context, ALenum identifier, ALuint name, ALsizei bufSize, ALsizei * length, ALchar * label)} */
    public static void nalGetObjectLabelDirectEXT(long context, int identifier, int name, int bufSize, long length, long label) {
        var __functionAddress = AL.getICD().alGetObjectLabelDirectEXT;
        $.GetObjectLabelDirectEXT(__functionAddress, context, identifier, name, bufSize, length, label);
    }

    /** {@code ALvoid alGetObjectLabelDirectEXT(ALCcontext * context, ALenum identifier, ALuint name, ALsizei bufSize, ALsizei * length, ALchar * label)} */
    public static @NativeType("ALvoid") void alGetObjectLabelDirectEXT(@NativeType("ALCcontext *") long context, @NativeType("ALenum") int identifier, @NativeType("ALuint") int name, @NativeType("ALsizei *") IntBuffer length, @Nullable @NativeType("ALchar *") ByteBuffer label) {
        if (CHECKS) {
            check(length, 1);
        }
        nalGetObjectLabelDirectEXT(context, identifier, name, remainingSafe(label), memAddress(length), memAddressSafe(label));
    }

    // --- [ alGetPointerEXT ] ---

    /** {@code ALvoid * alGetPointerEXT(ALenum pname)} */
    public static @NativeType("ALvoid *") long alGetPointerEXT(@NativeType("ALenum") int pname) {
        var __functionAddress = AL.getICD().alGetPointerEXT;
        return $.GetPointerEXT(__functionAddress, pname);
    }

    // --- [ alGetPointerDirectEXT ] ---

    /** {@code ALvoid * alGetPointerDirectEXT(ALCcontext * context, ALenum pname)} */
    public static @NativeType("ALvoid *") long alGetPointerDirectEXT(@NativeType("ALCcontext *") long context, @NativeType("ALenum") int pname) {
        var __functionAddress = AL.getICD().alGetPointerDirectEXT;
        return $.GetPointerDirectEXT(__functionAddress, context, pname);
    }

    // --- [ alGetPointervEXT ] ---

    /** {@code ALvoid alGetPointervEXT(ALenum pname, ALvoid ** values)} */
    public static void nalGetPointervEXT(int pname, long values) {
        var __functionAddress = AL.getICD().alGetPointervEXT;
        $.GetPointervEXT(__functionAddress, pname, values);
    }

    /** {@code ALvoid alGetPointervEXT(ALenum pname, ALvoid ** values)} */
    public static @NativeType("ALvoid") void alGetPointervEXT(@NativeType("ALenum") int pname, @NativeType("ALvoid **") PointerBuffer values) {
        if (CHECKS) {
            check(values, 1);
        }
        nalGetPointervEXT(pname, memAddress(values));
    }

    // --- [ alGetPointervDirectEXT ] ---

    /** {@code ALvoid alGetPointervDirectEXT(ALCcontext * context, ALenum pname, ALvoid ** values)} */
    public static void nalGetPointervDirectEXT(long context, int pname, long values) {
        var __functionAddress = AL.getICD().alGetPointervDirectEXT;
        $.GetPointervDirectEXT(__functionAddress, context, pname, values);
    }

    /** {@code ALvoid alGetPointervDirectEXT(ALCcontext * context, ALenum pname, ALvoid ** values)} */
    public static @NativeType("ALvoid") void alGetPointervDirectEXT(@NativeType("ALCcontext *") long context, @NativeType("ALenum") int pname, @NativeType("ALvoid **") PointerBuffer values) {
        if (CHECKS) {
            check(values, 1);
        }
        nalGetPointervDirectEXT(context, pname, memAddress(values));
    }

}