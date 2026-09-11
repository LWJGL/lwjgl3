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

public class SOFTBufferSubData {

    public static final Binding $ = ffmGenerate(Binding.class, ALC.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("al")
    public interface Binding {
        void BufferSubDataSOFT(MemorySegment __functionAddress, @FFMUnsigned int buffer, int format, @FFMPointer long data, int offset, int length);
        void BufferSubDataDirectSOFT(MemorySegment __functionAddress, @FFMPointer long context, @FFMUnsigned int buffer, int format, @FFMPointer long data, int offset, int length);
    }

    public static final int
        AL_BYTE_RW_OFFSETS_SOFT   = 0x1031,
        AL_SAMPLE_RW_OFFSETS_SOFT = 0x1032;

    protected SOFTBufferSubData() {
        throw new UnsupportedOperationException();
    }

    // --- [ alBufferSubDataSOFT ] ---

    /** {@code void alBufferSubDataSOFT(ALuint buffer, ALenum format, ALvoid const * data, ALsizei offset, ALsizei length)} */
    public static void nalBufferSubDataSOFT(int buffer, int format, long data, int offset, int length) {
        var __functionAddress = AL.getICD().alBufferSubDataSOFT;
        $.BufferSubDataSOFT(__functionAddress, buffer, format, data, offset, length);
    }

    /** {@code void alBufferSubDataSOFT(ALuint buffer, ALenum format, ALvoid const * data, ALsizei offset, ALsizei length)} */
    public static void alBufferSubDataSOFT(@NativeType("ALuint") int buffer, @NativeType("ALenum") int format, @NativeType("ALvoid const *") ByteBuffer data, @NativeType("ALsizei") int offset) {
        nalBufferSubDataSOFT(buffer, format, memAddress(data), offset, data.remaining());
    }

    /** {@code void alBufferSubDataSOFT(ALuint buffer, ALenum format, ALvoid const * data, ALsizei offset, ALsizei length)} */
    public static void alBufferSubDataSOFT(@NativeType("ALuint") int buffer, @NativeType("ALenum") int format, @NativeType("ALvoid const *") ShortBuffer data, @NativeType("ALsizei") int offset) {
        nalBufferSubDataSOFT(buffer, format, memAddress(data), offset, data.remaining() << 1);
    }

    /** {@code void alBufferSubDataSOFT(ALuint buffer, ALenum format, ALvoid const * data, ALsizei offset, ALsizei length)} */
    public static void alBufferSubDataSOFT(@NativeType("ALuint") int buffer, @NativeType("ALenum") int format, @NativeType("ALvoid const *") IntBuffer data, @NativeType("ALsizei") int offset) {
        nalBufferSubDataSOFT(buffer, format, memAddress(data), offset, data.remaining() << 2);
    }

    /** {@code void alBufferSubDataSOFT(ALuint buffer, ALenum format, ALvoid const * data, ALsizei offset, ALsizei length)} */
    public static void alBufferSubDataSOFT(@NativeType("ALuint") int buffer, @NativeType("ALenum") int format, @NativeType("ALvoid const *") FloatBuffer data, @NativeType("ALsizei") int offset) {
        nalBufferSubDataSOFT(buffer, format, memAddress(data), offset, data.remaining() << 2);
    }

    // --- [ alBufferSubDataDirectSOFT ] ---

    /** {@code void alBufferSubDataDirectSOFT(ALCcontext * context, ALuint buffer, ALenum format, ALvoid const * data, ALsizei offset, ALsizei length)} */
    public static void nalBufferSubDataDirectSOFT(long context, int buffer, int format, long data, int offset, int length) {
        var __functionAddress = AL.getICD().alBufferSubDataDirectSOFT;
        $.BufferSubDataDirectSOFT(__functionAddress, context, buffer, format, data, offset, length);
    }

    /** {@code void alBufferSubDataDirectSOFT(ALCcontext * context, ALuint buffer, ALenum format, ALvoid const * data, ALsizei offset, ALsizei length)} */
    public static void alBufferSubDataDirectSOFT(@NativeType("ALCcontext *") long context, @NativeType("ALuint") int buffer, @NativeType("ALenum") int format, @NativeType("ALvoid const *") ByteBuffer data, @NativeType("ALsizei") int offset) {
        nalBufferSubDataDirectSOFT(context, buffer, format, memAddress(data), offset, data.remaining());
    }

    /** {@code void alBufferSubDataDirectSOFT(ALCcontext * context, ALuint buffer, ALenum format, ALvoid const * data, ALsizei offset, ALsizei length)} */
    public static void alBufferSubDataDirectSOFT(@NativeType("ALCcontext *") long context, @NativeType("ALuint") int buffer, @NativeType("ALenum") int format, @NativeType("ALvoid const *") ShortBuffer data, @NativeType("ALsizei") int offset) {
        nalBufferSubDataDirectSOFT(context, buffer, format, memAddress(data), offset, data.remaining() << 1);
    }

    /** {@code void alBufferSubDataDirectSOFT(ALCcontext * context, ALuint buffer, ALenum format, ALvoid const * data, ALsizei offset, ALsizei length)} */
    public static void alBufferSubDataDirectSOFT(@NativeType("ALCcontext *") long context, @NativeType("ALuint") int buffer, @NativeType("ALenum") int format, @NativeType("ALvoid const *") IntBuffer data, @NativeType("ALsizei") int offset) {
        nalBufferSubDataDirectSOFT(context, buffer, format, memAddress(data), offset, data.remaining() << 2);
    }

    /** {@code void alBufferSubDataDirectSOFT(ALCcontext * context, ALuint buffer, ALenum format, ALvoid const * data, ALsizei offset, ALsizei length)} */
    public static void alBufferSubDataDirectSOFT(@NativeType("ALCcontext *") long context, @NativeType("ALuint") int buffer, @NativeType("ALenum") int format, @NativeType("ALvoid const *") FloatBuffer data, @NativeType("ALsizei") int offset) {
        nalBufferSubDataDirectSOFT(context, buffer, format, memAddress(data), offset, data.remaining() << 2);
    }

}