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

import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

public class EXTStaticBuffer {

    public static final Binding $ = ffmGenerate(Binding.class, ALC.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("al")
    public interface Binding {
        void BufferDataStatic(MemorySegment __functionAddress, int buffer, int format, @FFMPointer long data, int len, int freq);
        void BufferDataStaticDirect(MemorySegment __functionAddress, @FFMPointer long context, int buffer, int format, @FFMPointer long data, int len, int freq);
    }

    protected EXTStaticBuffer() {
        throw new UnsupportedOperationException();
    }

    // --- [ alBufferDataStatic ] ---

    /** {@code ALvoid alBufferDataStatic(ALint buffer, ALenum format, ALvoid * data, ALsizei len, ALsizei freq)} */
    public static void nalBufferDataStatic(int buffer, int format, long data, int len, int freq) {
        var __functionAddress = AL.getICD().alBufferDataStatic;
        $.BufferDataStatic(__functionAddress, buffer, format, data, len, freq);
    }

    /** {@code ALvoid alBufferDataStatic(ALint buffer, ALenum format, ALvoid * data, ALsizei len, ALsizei freq)} */
    public static @NativeType("ALvoid") void alBufferDataStatic(@NativeType("ALint") int buffer, @NativeType("ALenum") int format, @NativeType("ALvoid *") ByteBuffer data, @NativeType("ALsizei") int freq) {
        nalBufferDataStatic(buffer, format, memAddress(data), data.remaining(), freq);
    }

    /** {@code ALvoid alBufferDataStatic(ALint buffer, ALenum format, ALvoid * data, ALsizei len, ALsizei freq)} */
    public static @NativeType("ALvoid") void alBufferDataStatic(@NativeType("ALint") int buffer, @NativeType("ALenum") int format, @NativeType("ALvoid *") ShortBuffer data, @NativeType("ALsizei") int freq) {
        nalBufferDataStatic(buffer, format, memAddress(data), data.remaining() << 1, freq);
    }

    /** {@code ALvoid alBufferDataStatic(ALint buffer, ALenum format, ALvoid * data, ALsizei len, ALsizei freq)} */
    public static @NativeType("ALvoid") void alBufferDataStatic(@NativeType("ALint") int buffer, @NativeType("ALenum") int format, @NativeType("ALvoid *") IntBuffer data, @NativeType("ALsizei") int freq) {
        nalBufferDataStatic(buffer, format, memAddress(data), data.remaining() << 2, freq);
    }

    /** {@code ALvoid alBufferDataStatic(ALint buffer, ALenum format, ALvoid * data, ALsizei len, ALsizei freq)} */
    public static @NativeType("ALvoid") void alBufferDataStatic(@NativeType("ALint") int buffer, @NativeType("ALenum") int format, @NativeType("ALvoid *") FloatBuffer data, @NativeType("ALsizei") int freq) {
        nalBufferDataStatic(buffer, format, memAddress(data), data.remaining() << 2, freq);
    }

    // --- [ alBufferDataStaticDirect ] ---

    /** {@code ALvoid alBufferDataStaticDirect(ALCcontext * context, ALint buffer, ALenum format, ALvoid * data, ALsizei len, ALsizei freq)} */
    public static void nalBufferDataStaticDirect(long context, int buffer, int format, long data, int len, int freq) {
        var __functionAddress = AL.getICD().alBufferDataStaticDirect;
        $.BufferDataStaticDirect(__functionAddress, context, buffer, format, data, len, freq);
    }

    /** {@code ALvoid alBufferDataStaticDirect(ALCcontext * context, ALint buffer, ALenum format, ALvoid * data, ALsizei len, ALsizei freq)} */
    public static @NativeType("ALvoid") void alBufferDataStaticDirect(@NativeType("ALCcontext *") long context, @NativeType("ALint") int buffer, @NativeType("ALenum") int format, @NativeType("ALvoid *") ByteBuffer data, @NativeType("ALsizei") int freq) {
        nalBufferDataStaticDirect(context, buffer, format, memAddress(data), data.remaining(), freq);
    }

    /** {@code ALvoid alBufferDataStaticDirect(ALCcontext * context, ALint buffer, ALenum format, ALvoid * data, ALsizei len, ALsizei freq)} */
    public static @NativeType("ALvoid") void alBufferDataStaticDirect(@NativeType("ALCcontext *") long context, @NativeType("ALint") int buffer, @NativeType("ALenum") int format, @NativeType("ALvoid *") ShortBuffer data, @NativeType("ALsizei") int freq) {
        nalBufferDataStaticDirect(context, buffer, format, memAddress(data), data.remaining() << 1, freq);
    }

    /** {@code ALvoid alBufferDataStaticDirect(ALCcontext * context, ALint buffer, ALenum format, ALvoid * data, ALsizei len, ALsizei freq)} */
    public static @NativeType("ALvoid") void alBufferDataStaticDirect(@NativeType("ALCcontext *") long context, @NativeType("ALint") int buffer, @NativeType("ALenum") int format, @NativeType("ALvoid *") IntBuffer data, @NativeType("ALsizei") int freq) {
        nalBufferDataStaticDirect(context, buffer, format, memAddress(data), data.remaining() << 2, freq);
    }

    /** {@code ALvoid alBufferDataStaticDirect(ALCcontext * context, ALint buffer, ALenum format, ALvoid * data, ALsizei len, ALsizei freq)} */
    public static @NativeType("ALvoid") void alBufferDataStaticDirect(@NativeType("ALCcontext *") long context, @NativeType("ALint") int buffer, @NativeType("ALenum") int format, @NativeType("ALvoid *") FloatBuffer data, @NativeType("ALsizei") int freq) {
        nalBufferDataStaticDirect(context, buffer, format, memAddress(data), data.remaining() << 2, freq);
    }

}