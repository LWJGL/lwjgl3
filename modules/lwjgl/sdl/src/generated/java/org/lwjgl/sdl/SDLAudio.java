/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.sdl;

import org.jspecify.annotations.*;

import java.nio.*;

import org.lwjgl.*;
import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.Checks.*;
import static org.lwjgl.system.MemoryStack.*;
import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

public class SDLAudio {

    public static final Binding $ = ffmGenerate(Binding.class, SDL.LIBRARY_CONFIG);

    @FFMPrefix("SDL_")
    public interface Binding {
        int GetNumAudioDrivers();
        @FFMPointer long GetAudioDriver(int index);
        @FFMPointer long GetCurrentAudioDriver();
        @FFMPointer long GetAudioPlaybackDevices(@FFMPointer long count);
        @FFMPointer long GetAudioRecordingDevices(@FFMPointer long count);
        @FFMPointer long GetAudioDeviceName(@FFMUnsigned int devid);
        boolean GetAudioDeviceFormat(@FFMUnsigned int devid, @FFMPointer long spec, @FFMPointer long sample_frames);
        @FFMPointer long GetAudioDeviceChannelMap(@FFMUnsigned int devid, @FFMPointer long count);
        int OpenAudioDevice(@FFMUnsigned int devid, @FFMNullable @FFMPointer long spec);
        boolean IsAudioDevicePhysical(@FFMUnsigned int devid);
        boolean IsAudioDevicePlayback(@FFMUnsigned int devid);
        boolean PauseAudioDevice(@FFMUnsigned int devid);
        boolean ResumeAudioDevice(@FFMUnsigned int devid);
        boolean AudioDevicePaused(@FFMUnsigned int devid);
        float GetAudioDeviceGain(@FFMUnsigned int devid);
        boolean SetAudioDeviceGain(@FFMUnsigned int devid, float gain);
        void CloseAudioDevice(@FFMUnsigned int devid);
        boolean BindAudioStreams(@FFMUnsigned int devid, @FFMPointer long streams, int num_streams);
        boolean BindAudioStream(@FFMUnsigned int devid, @FFMPointer long stream);
        void UnbindAudioStreams(@FFMNullable @FFMPointer long streams, int num_streams);
        void UnbindAudioStream(@FFMNullable @FFMPointer long stream);
        int GetAudioStreamDevice(@FFMPointer long stream);
        @FFMPointer long CreateAudioStream(@FFMNullable @FFMPointer long src_spec, @FFMNullable @FFMPointer long dst_spec);
        int GetAudioStreamProperties(@FFMPointer long stream);
        boolean GetAudioStreamFormat(@FFMPointer long stream, @FFMNullable @FFMPointer long src_spec, @FFMNullable @FFMPointer long dst_spec);
        boolean SetAudioStreamFormat(@FFMPointer long stream, @FFMNullable @FFMPointer long src_spec, @FFMNullable @FFMPointer long dst_spec);
        float GetAudioStreamFrequencyRatio(@FFMPointer long stream);
        boolean SetAudioStreamFrequencyRatio(@FFMPointer long stream, float ratio);
        float GetAudioStreamGain(@FFMPointer long stream);
        boolean SetAudioStreamGain(@FFMPointer long stream, float gain);
        @FFMPointer long GetAudioStreamInputChannelMap(@FFMPointer long stream, @FFMPointer long count);
        @FFMPointer long GetAudioStreamOutputChannelMap(@FFMPointer long stream, @FFMPointer long count);
        boolean SetAudioStreamInputChannelMap(@FFMPointer long stream, @FFMNullable @FFMPointer long chmap, int count);
        boolean SetAudioStreamOutputChannelMap(@FFMPointer long stream, @FFMNullable @FFMPointer long chmap, int count);
        boolean PutAudioStreamData(@FFMPointer long stream, @FFMPointer long buf, int len);
        boolean PutAudioStreamDataNoCopy(@FFMPointer long stream, @FFMPointer long buf, int len, @FFMNullable @FFMPointer long callback, @FFMNullable @FFMPointer long userdata);
        boolean PutAudioStreamPlanarData(@FFMPointer long stream, @FFMPointer long channel_buffers, int num_channels, int num_samples);
        int GetAudioStreamData(@FFMPointer long stream, @FFMPointer long buf, int len);
        int GetAudioStreamAvailable(@FFMPointer long stream);
        int GetAudioStreamQueued(@FFMPointer long stream);
        boolean FlushAudioStream(@FFMPointer long stream);
        boolean ClearAudioStream(@FFMPointer long stream);
        boolean PauseAudioStreamDevice(@FFMPointer long stream);
        boolean ResumeAudioStreamDevice(@FFMPointer long stream);
        boolean AudioStreamDevicePaused(@FFMPointer long stream);
        boolean LockAudioStream(@FFMPointer long stream);
        boolean UnlockAudioStream(@FFMPointer long stream);
        boolean SetAudioStreamGetCallback(@FFMPointer long stream, @FFMNullable @FFMPointer long callback, @FFMNullable @FFMPointer long userdata);
        boolean SetAudioStreamPutCallback(@FFMPointer long stream, @FFMNullable @FFMPointer long callback, @FFMNullable @FFMPointer long userdata);
        void DestroyAudioStream(@FFMPointer long stream);
        @FFMPointer long OpenAudioDeviceStream(@FFMUnsigned int devid, @FFMNullable @FFMPointer long spec, @FFMNullable @FFMPointer long callback, @FFMNullable @FFMPointer long userdata);
        boolean SetAudioPostmixCallback(@FFMUnsigned int devid, @FFMNullable @FFMPointer long callback, @FFMNullable @FFMPointer long userdata);
        boolean LoadWAV_IO(@FFMPointer long src, boolean closeio, @FFMPointer long spec, @FFMPointer long audio_buf, @FFMPointer long audio_len);
        boolean LoadWAV(@FFMPointer long path, @FFMPointer long spec, @FFMPointer long audio_buf, @FFMPointer long audio_len);
        boolean MixAudio(@FFMPointer long dst, @FFMPointer long src, @FFMUnsigned int format, @FFMUnsigned int len, float volume);
        boolean ConvertAudioSamples(@FFMNullable @FFMPointer long src_spec, @FFMPointer long src_data, int src_len, @FFMNullable @FFMPointer long dst_spec, @FFMPointer long dst_data, @FFMPointer long dst_len);
        @FFMPointer long GetAudioFormatName(@FFMUnsigned int format);
        int GetSilenceValueForFormat(@FFMUnsigned int format);
    }

    public static final int
        SDL_AUDIO_MASK_BITSIZE    = 0xFF,
        SDL_AUDIO_MASK_FLOAT      = 1 << 8,
        SDL_AUDIO_MASK_BIG_ENDIAN = 1 << 12,
        SDL_AUDIO_MASK_SIGNED     = 1 << 15;

    public static final int
        SDL_AUDIO_UNKNOWN = 0x0000,
        SDL_AUDIO_U8      = 0x0008,
        SDL_AUDIO_S8      = 0x8008,
        SDL_AUDIO_S16LE   = 0x8010,
        SDL_AUDIO_S16BE   = 0x9010,
        SDL_AUDIO_S32LE   = 0x8020,
        SDL_AUDIO_S32BE   = 0x9020,
        SDL_AUDIO_F32LE   = 0x8120,
        SDL_AUDIO_F32BE   = 0x9120,
        SDL_AUDIO_S16     = ByteOrder.nativeOrder() == ByteOrder.LITTLE_ENDIAN ? SDL_AUDIO_S16LE : SDL_AUDIO_S16BE,
        SDL_AUDIO_S32     = ByteOrder.nativeOrder() == ByteOrder.LITTLE_ENDIAN ? SDL_AUDIO_S32LE : SDL_AUDIO_S32BE,
        SDL_AUDIO_F32     = ByteOrder.nativeOrder() == ByteOrder.LITTLE_ENDIAN ? SDL_AUDIO_F32LE : SDL_AUDIO_F32BE;

    public static final int
        SDL_AUDIO_DEVICE_DEFAULT_PLAYBACK  = 0xFFFFFFFF,
        SDL_AUDIO_DEVICE_DEFAULT_RECORDING = 0xFFFFFFFE;

    public static final String SDL_PROP_AUDIOSTREAM_AUTO_CLEANUP_BOOLEAN = "SDL.audiostream.auto_cleanup";

    protected SDLAudio() {
        throw new UnsupportedOperationException();
    }

    // --- [ SDL_DEFINE_AUDIO_FORMAT ] ---

    /** {@code uint32_t SDL_DEFINE_AUDIO_FORMAT(uint32_t signed, uint32_t bigendian, uint32_t flt, uint32_t size)} */
    public static @NativeType("uint32_t") int SDL_DEFINE_AUDIO_FORMAT(@NativeType("uint32_t") int signed, @NativeType("uint32_t") int bigendian, @NativeType("uint32_t") int flt, @NativeType("uint32_t") int size) {
        return ((signed & 1) << 15) | ((bigendian & 1) << 12) | ((flt & 1) << 8) | (size & SDL_AUDIO_MASK_BITSIZE);
    }

    // --- [ SDL_AUDIO_BITSIZE ] ---

    /** {@code uint32_t SDL_AUDIO_BITSIZE(SDL_AudioFormat x)} */
    public static @NativeType("uint32_t") int SDL_AUDIO_BITSIZE(@NativeType("SDL_AudioFormat") int x) {
        return x & SDL_AUDIO_MASK_BITSIZE;
    }

    // --- [ SDL_AUDIO_BYTESIZE ] ---

    /** {@code uint32_t SDL_AUDIO_BYTESIZE(SDL_AudioFormat x)} */
    public static @NativeType("uint32_t") int SDL_AUDIO_BYTESIZE(@NativeType("SDL_AudioFormat") int x) {
        return SDL_AUDIO_BITSIZE(x) / 8;
    }

    // --- [ SDL_AUDIO_ISFLOAT ] ---

    /** {@code bool SDL_AUDIO_ISFLOAT(SDL_AudioFormat x)} */
    public static @NativeType("bool") boolean SDL_AUDIO_ISFLOAT(@NativeType("SDL_AudioFormat") int x) {
        return (x & SDL_AUDIO_MASK_FLOAT) != 0;
    }

    // --- [ SDL_AUDIO_ISBIGENDIAN ] ---

    /** {@code bool SDL_AUDIO_ISBIGENDIAN(SDL_AudioFormat x)} */
    public static @NativeType("bool") boolean SDL_AUDIO_ISBIGENDIAN(@NativeType("SDL_AudioFormat") int x) {
        return (x & SDL_AUDIO_MASK_BIG_ENDIAN) != 0;
    }

    // --- [ SDL_AUDIO_ISLITTLEENDIAN ] ---

    /** {@code bool SDL_AUDIO_ISLITTLEENDIAN(SDL_AudioFormat x)} */
    public static @NativeType("bool") boolean SDL_AUDIO_ISLITTLEENDIAN(@NativeType("SDL_AudioFormat") int x) {
        return !SDL_AUDIO_ISBIGENDIAN(x);
    }

    // --- [ SDL_AUDIO_ISSIGNED ] ---

    /** {@code bool SDL_AUDIO_ISSIGNED(SDL_AudioFormat x)} */
    public static @NativeType("bool") boolean SDL_AUDIO_ISSIGNED(@NativeType("SDL_AudioFormat") int x) {
        return (x & SDL_AUDIO_MASK_SIGNED) != 0;
    }

    // --- [ SDL_AUDIO_ISINT ] ---

    /** {@code bool SDL_AUDIO_ISINT(SDL_AudioFormat x)} */
    public static @NativeType("bool") boolean SDL_AUDIO_ISINT(@NativeType("SDL_AudioFormat") int x) {
        return !SDL_AUDIO_ISFLOAT(x);
    }

    // --- [ SDL_AUDIO_ISUNSIGNED ] ---

    /** {@code bool SDL_AUDIO_ISUNSIGNED(SDL_AudioFormat x)} */
    public static @NativeType("bool") boolean SDL_AUDIO_ISUNSIGNED(@NativeType("SDL_AudioFormat") int x) {
        return !SDL_AUDIO_ISSIGNED(x);
    }

    // --- [ SDL_AUDIO_FRAMESIZE ] ---

    /** {@code uint32_t SDL_AUDIO_FRAMESIZE(SDL_AudioSpec x)} */
    public static @NativeType("uint32_t") int SDL_AUDIO_FRAMESIZE(SDL_AudioSpec x) {
        return SDL_AUDIO_BYTESIZE(x.format()) * x.channels();
    }

    // --- [ SDL_GetNumAudioDrivers ] ---

    /** {@code int SDL_GetNumAudioDrivers(void)} */
    public static int SDL_GetNumAudioDrivers() {
        return $.GetNumAudioDrivers();
    }

    // --- [ SDL_GetAudioDriver ] ---

    /** {@code char const * SDL_GetAudioDriver(int index)} */
    public static @Nullable @NativeType("char const *") String SDL_GetAudioDriver(int index) {
        var __result = $.GetAudioDriver(index);
        return memASCIISafe(__result);
    }

    // --- [ SDL_GetCurrentAudioDriver ] ---

    /** {@code char const * SDL_GetCurrentAudioDriver(void)} */
    public static @Nullable @NativeType("char const *") String SDL_GetCurrentAudioDriver() {
        var __result = $.GetCurrentAudioDriver();
        return memASCIISafe(__result);
    }

    // --- [ SDL_GetAudioPlaybackDevices ] ---

    /** {@code SDL_AudioDeviceID * SDL_GetAudioPlaybackDevices(int * count)} */
    public static @Nullable @NativeType("SDL_AudioDeviceID *") IntBuffer SDL_GetAudioPlaybackDevices() {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        var count = stack.callocInt(1);
        try {
            var __result = $.GetAudioPlaybackDevices(memAddress(count));
            return memIntBufferSafe(__result, count.get(0));
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ SDL_GetAudioRecordingDevices ] ---

    /** {@code SDL_AudioDeviceID * SDL_GetAudioRecordingDevices(int * count)} */
    public static @Nullable @NativeType("SDL_AudioDeviceID *") IntBuffer SDL_GetAudioRecordingDevices() {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        var count = stack.callocInt(1);
        try {
            var __result = $.GetAudioRecordingDevices(memAddress(count));
            return memIntBufferSafe(__result, count.get(0));
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ SDL_GetAudioDeviceName ] ---

    /** {@code char const * SDL_GetAudioDeviceName(SDL_AudioDeviceID devid)} */
    public static @Nullable @NativeType("char const *") String SDL_GetAudioDeviceName(@NativeType("SDL_AudioDeviceID") int devid) {
        var __result = $.GetAudioDeviceName(devid);
        return memUTF8Safe(__result);
    }

    // --- [ SDL_GetAudioDeviceFormat ] ---

    /** {@code bool SDL_GetAudioDeviceFormat(SDL_AudioDeviceID devid, SDL_AudioSpec * spec, int * sample_frames)} */
    public static @NativeType("bool") boolean SDL_GetAudioDeviceFormat(@NativeType("SDL_AudioDeviceID") int devid, @NativeType("SDL_AudioSpec *") SDL_AudioSpec spec, @NativeType("int *") IntBuffer sample_frames) {
        if (CHECKS) {
            check(sample_frames, 1);
        }
        return $.GetAudioDeviceFormat(devid, spec.address(), memAddress(sample_frames));
    }

    // --- [ SDL_GetAudioDeviceChannelMap ] ---

    /** {@code int * SDL_GetAudioDeviceChannelMap(SDL_AudioDeviceID devid, int * count)} */
    public static @Nullable @NativeType("int *") IntBuffer SDL_GetAudioDeviceChannelMap(@NativeType("SDL_AudioDeviceID") int devid) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        var count = stack.callocInt(1);
        try {
            var __result = $.GetAudioDeviceChannelMap(devid, memAddress(count));
            return memIntBufferSafe(__result, count.get(0));
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ SDL_OpenAudioDevice ] ---

    /** {@code SDL_AudioDeviceID SDL_OpenAudioDevice(SDL_AudioDeviceID devid, SDL_AudioSpec const * spec)} */
    public static @NativeType("SDL_AudioDeviceID") int SDL_OpenAudioDevice(@NativeType("SDL_AudioDeviceID") int devid, @Nullable @NativeType("SDL_AudioSpec const *") SDL_AudioSpec spec) {
        return $.OpenAudioDevice(devid, memAddressSafe(spec));
    }

    // --- [ SDL_IsAudioDevicePhysical ] ---

    /** {@code bool SDL_IsAudioDevicePhysical(SDL_AudioDeviceID devid)} */
    public static @NativeType("bool") boolean SDL_IsAudioDevicePhysical(@NativeType("SDL_AudioDeviceID") int devid) {
        return $.IsAudioDevicePhysical(devid);
    }

    // --- [ SDL_IsAudioDevicePlayback ] ---

    /** {@code bool SDL_IsAudioDevicePlayback(SDL_AudioDeviceID devid)} */
    public static @NativeType("bool") boolean SDL_IsAudioDevicePlayback(@NativeType("SDL_AudioDeviceID") int devid) {
        return $.IsAudioDevicePlayback(devid);
    }

    // --- [ SDL_PauseAudioDevice ] ---

    /** {@code bool SDL_PauseAudioDevice(SDL_AudioDeviceID devid)} */
    public static @NativeType("bool") boolean SDL_PauseAudioDevice(@NativeType("SDL_AudioDeviceID") int devid) {
        return $.PauseAudioDevice(devid);
    }

    // --- [ SDL_ResumeAudioDevice ] ---

    /** {@code bool SDL_ResumeAudioDevice(SDL_AudioDeviceID devid)} */
    public static @NativeType("bool") boolean SDL_ResumeAudioDevice(@NativeType("SDL_AudioDeviceID") int devid) {
        return $.ResumeAudioDevice(devid);
    }

    // --- [ SDL_AudioDevicePaused ] ---

    /** {@code bool SDL_AudioDevicePaused(SDL_AudioDeviceID devid)} */
    public static @NativeType("bool") boolean SDL_AudioDevicePaused(@NativeType("SDL_AudioDeviceID") int devid) {
        return $.AudioDevicePaused(devid);
    }

    // --- [ SDL_GetAudioDeviceGain ] ---

    /** {@code float SDL_GetAudioDeviceGain(SDL_AudioDeviceID devid)} */
    public static float SDL_GetAudioDeviceGain(@NativeType("SDL_AudioDeviceID") int devid) {
        return $.GetAudioDeviceGain(devid);
    }

    // --- [ SDL_SetAudioDeviceGain ] ---

    /** {@code bool SDL_SetAudioDeviceGain(SDL_AudioDeviceID devid, float gain)} */
    public static @NativeType("bool") boolean SDL_SetAudioDeviceGain(@NativeType("SDL_AudioDeviceID") int devid, float gain) {
        return $.SetAudioDeviceGain(devid, gain);
    }

    // --- [ SDL_CloseAudioDevice ] ---

    /** {@code void SDL_CloseAudioDevice(SDL_AudioDeviceID devid)} */
    public static void SDL_CloseAudioDevice(@NativeType("SDL_AudioDeviceID") int devid) {
        $.CloseAudioDevice(devid);
    }

    // --- [ SDL_BindAudioStreams ] ---

    /** {@code bool SDL_BindAudioStreams(SDL_AudioDeviceID devid, SDL_AudioStream * const * streams, int num_streams)} */
    public static @NativeType("bool") boolean SDL_BindAudioStreams(@NativeType("SDL_AudioDeviceID") int devid, @NativeType("SDL_AudioStream * const *") PointerBuffer streams) {
        return $.BindAudioStreams(devid, memAddress(streams), streams.remaining());
    }

    // --- [ SDL_BindAudioStream ] ---

    /** {@code bool SDL_BindAudioStream(SDL_AudioDeviceID devid, SDL_AudioStream * stream)} */
    public static @NativeType("bool") boolean SDL_BindAudioStream(@NativeType("SDL_AudioDeviceID") int devid, @NativeType("SDL_AudioStream *") long stream) {
        return $.BindAudioStream(devid, stream);
    }

    // --- [ SDL_UnbindAudioStreams ] ---

    /** {@code void SDL_UnbindAudioStreams(SDL_AudioStream * const * streams, int num_streams)} */
    public static void SDL_UnbindAudioStreams(@Nullable @NativeType("SDL_AudioStream * const *") PointerBuffer streams) {
        $.UnbindAudioStreams(memAddressSafe(streams), remainingSafe(streams));
    }

    // --- [ SDL_UnbindAudioStream ] ---

    /** {@code void SDL_UnbindAudioStream(SDL_AudioStream * stream)} */
    public static void SDL_UnbindAudioStream(@NativeType("SDL_AudioStream *") long stream) {
        $.UnbindAudioStream(stream);
    }

    // --- [ SDL_GetAudioStreamDevice ] ---

    /** {@code SDL_AudioDeviceID SDL_GetAudioStreamDevice(SDL_AudioStream * stream)} */
    public static @NativeType("SDL_AudioDeviceID") int SDL_GetAudioStreamDevice(@NativeType("SDL_AudioStream *") long stream) {
        return $.GetAudioStreamDevice(stream);
    }

    // --- [ SDL_CreateAudioStream ] ---

    /** {@code SDL_AudioStream * SDL_CreateAudioStream(SDL_AudioSpec const * src_spec, SDL_AudioSpec const * dst_spec)} */
    public static @NativeType("SDL_AudioStream *") long SDL_CreateAudioStream(@Nullable @NativeType("SDL_AudioSpec const *") SDL_AudioSpec src_spec, @Nullable @NativeType("SDL_AudioSpec const *") SDL_AudioSpec dst_spec) {
        return $.CreateAudioStream(memAddressSafe(src_spec), memAddressSafe(dst_spec));
    }

    // --- [ SDL_GetAudioStreamProperties ] ---

    /** {@code SDL_PropertiesID SDL_GetAudioStreamProperties(SDL_AudioStream * stream)} */
    public static @NativeType("SDL_PropertiesID") int SDL_GetAudioStreamProperties(@NativeType("SDL_AudioStream *") long stream) {
        return $.GetAudioStreamProperties(stream);
    }

    // --- [ SDL_GetAudioStreamFormat ] ---

    /** {@code bool SDL_GetAudioStreamFormat(SDL_AudioStream * stream, SDL_AudioSpec * src_spec, SDL_AudioSpec * dst_spec)} */
    public static @NativeType("bool") boolean SDL_GetAudioStreamFormat(@NativeType("SDL_AudioStream *") long stream, @Nullable @NativeType("SDL_AudioSpec *") SDL_AudioSpec src_spec, @Nullable @NativeType("SDL_AudioSpec *") SDL_AudioSpec dst_spec) {
        return $.GetAudioStreamFormat(stream, memAddressSafe(src_spec), memAddressSafe(dst_spec));
    }

    // --- [ SDL_SetAudioStreamFormat ] ---

    /** {@code bool SDL_SetAudioStreamFormat(SDL_AudioStream * stream, SDL_AudioSpec const * src_spec, SDL_AudioSpec const * dst_spec)} */
    public static @NativeType("bool") boolean SDL_SetAudioStreamFormat(@NativeType("SDL_AudioStream *") long stream, @Nullable @NativeType("SDL_AudioSpec const *") SDL_AudioSpec src_spec, @Nullable @NativeType("SDL_AudioSpec const *") SDL_AudioSpec dst_spec) {
        return $.SetAudioStreamFormat(stream, memAddressSafe(src_spec), memAddressSafe(dst_spec));
    }

    // --- [ SDL_GetAudioStreamFrequencyRatio ] ---

    /** {@code float SDL_GetAudioStreamFrequencyRatio(SDL_AudioStream * stream)} */
    public static float SDL_GetAudioStreamFrequencyRatio(@NativeType("SDL_AudioStream *") long stream) {
        return $.GetAudioStreamFrequencyRatio(stream);
    }

    // --- [ SDL_SetAudioStreamFrequencyRatio ] ---

    /** {@code bool SDL_SetAudioStreamFrequencyRatio(SDL_AudioStream * stream, float ratio)} */
    public static @NativeType("bool") boolean SDL_SetAudioStreamFrequencyRatio(@NativeType("SDL_AudioStream *") long stream, float ratio) {
        return $.SetAudioStreamFrequencyRatio(stream, ratio);
    }

    // --- [ SDL_GetAudioStreamGain ] ---

    /** {@code float SDL_GetAudioStreamGain(SDL_AudioStream * stream)} */
    public static float SDL_GetAudioStreamGain(@NativeType("SDL_AudioStream *") long stream) {
        return $.GetAudioStreamGain(stream);
    }

    // --- [ SDL_SetAudioStreamGain ] ---

    /** {@code bool SDL_SetAudioStreamGain(SDL_AudioStream * stream, float gain)} */
    public static @NativeType("bool") boolean SDL_SetAudioStreamGain(@NativeType("SDL_AudioStream *") long stream, float gain) {
        return $.SetAudioStreamGain(stream, gain);
    }

    // --- [ SDL_GetAudioStreamInputChannelMap ] ---

    /** {@code int * SDL_GetAudioStreamInputChannelMap(SDL_AudioStream * stream, int * count)} */
    public static @Nullable @NativeType("int *") IntBuffer SDL_GetAudioStreamInputChannelMap(@NativeType("SDL_AudioStream *") long stream) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        var count = stack.callocInt(1);
        try {
            var __result = $.GetAudioStreamInputChannelMap(stream, memAddress(count));
            return memIntBufferSafe(__result, count.get(0));
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ SDL_GetAudioStreamOutputChannelMap ] ---

    /** {@code int * SDL_GetAudioStreamOutputChannelMap(SDL_AudioStream * stream, int * count)} */
    public static @Nullable @NativeType("int *") IntBuffer SDL_GetAudioStreamOutputChannelMap(@NativeType("SDL_AudioStream *") long stream) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        var count = stack.callocInt(1);
        try {
            var __result = $.GetAudioStreamOutputChannelMap(stream, memAddress(count));
            return memIntBufferSafe(__result, count.get(0));
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ SDL_SetAudioStreamInputChannelMap ] ---

    /** {@code bool SDL_SetAudioStreamInputChannelMap(SDL_AudioStream * stream, int const * chmap, int count)} */
    public static @NativeType("bool") boolean SDL_SetAudioStreamInputChannelMap(@NativeType("SDL_AudioStream *") long stream, @Nullable @NativeType("int const *") IntBuffer chmap) {
        return $.SetAudioStreamInputChannelMap(stream, memAddressSafe(chmap), remainingSafe(chmap));
    }

    // --- [ SDL_SetAudioStreamOutputChannelMap ] ---

    /** {@code bool SDL_SetAudioStreamOutputChannelMap(SDL_AudioStream * stream, int const * chmap, int count)} */
    public static @NativeType("bool") boolean SDL_SetAudioStreamOutputChannelMap(@NativeType("SDL_AudioStream *") long stream, @Nullable @NativeType("int const *") IntBuffer chmap) {
        return $.SetAudioStreamOutputChannelMap(stream, memAddressSafe(chmap), remainingSafe(chmap));
    }

    // --- [ SDL_PutAudioStreamData ] ---

    /** {@code bool SDL_PutAudioStreamData(SDL_AudioStream * stream, void const * buf, int len)} */
    public static @NativeType("bool") boolean SDL_PutAudioStreamData(@NativeType("SDL_AudioStream *") long stream, @NativeType("void const *") ByteBuffer buf) {
        return $.PutAudioStreamData(stream, memAddress(buf), buf.remaining());
    }

    // --- [ SDL_PutAudioStreamDataNoCopy ] ---

    /** {@code bool SDL_PutAudioStreamDataNoCopy(SDL_AudioStream * stream, void const * buf, int len, SDL_AudioStreamDataCompleteCallback callback, void * userdata)} */
    public static @NativeType("bool") boolean SDL_PutAudioStreamDataNoCopy(@NativeType("SDL_AudioStream *") long stream, @NativeType("void const *") ByteBuffer buf, @Nullable SDL_AudioStreamDataCompleteCallback callback, @NativeType("void *") long userdata) {
        return $.PutAudioStreamDataNoCopy(stream, memAddress(buf), buf.remaining(), memAddressSafe(callback), userdata);
    }

    // --- [ SDL_PutAudioStreamPlanarData ] ---

    /** {@code bool SDL_PutAudioStreamPlanarData(SDL_AudioStream * stream, void const * const * channel_buffers, int num_channels, int num_samples)} */
    public static @NativeType("bool") boolean SDL_PutAudioStreamPlanarData(@NativeType("SDL_AudioStream *") long stream, @NativeType("void const * const *") PointerBuffer channel_buffers, int num_channels, int num_samples) {
        return $.PutAudioStreamPlanarData(stream, memAddress(channel_buffers), num_channels, num_samples);
    }

    // --- [ SDL_GetAudioStreamData ] ---

    /** {@code int SDL_GetAudioStreamData(SDL_AudioStream * stream, void * buf, int len)} */
    public static int SDL_GetAudioStreamData(@NativeType("SDL_AudioStream *") long stream, @NativeType("void *") ByteBuffer buf) {
        return $.GetAudioStreamData(stream, memAddress(buf), buf.remaining());
    }

    // --- [ SDL_GetAudioStreamAvailable ] ---

    /** {@code int SDL_GetAudioStreamAvailable(SDL_AudioStream * stream)} */
    public static int SDL_GetAudioStreamAvailable(@NativeType("SDL_AudioStream *") long stream) {
        return $.GetAudioStreamAvailable(stream);
    }

    // --- [ SDL_GetAudioStreamQueued ] ---

    /** {@code int SDL_GetAudioStreamQueued(SDL_AudioStream * stream)} */
    public static int SDL_GetAudioStreamQueued(@NativeType("SDL_AudioStream *") long stream) {
        return $.GetAudioStreamQueued(stream);
    }

    // --- [ SDL_FlushAudioStream ] ---

    /** {@code bool SDL_FlushAudioStream(SDL_AudioStream * stream)} */
    public static @NativeType("bool") boolean SDL_FlushAudioStream(@NativeType("SDL_AudioStream *") long stream) {
        return $.FlushAudioStream(stream);
    }

    // --- [ SDL_ClearAudioStream ] ---

    /** {@code bool SDL_ClearAudioStream(SDL_AudioStream * stream)} */
    public static @NativeType("bool") boolean SDL_ClearAudioStream(@NativeType("SDL_AudioStream *") long stream) {
        return $.ClearAudioStream(stream);
    }

    // --- [ SDL_PauseAudioStreamDevice ] ---

    /** {@code bool SDL_PauseAudioStreamDevice(SDL_AudioStream * stream)} */
    public static @NativeType("bool") boolean SDL_PauseAudioStreamDevice(@NativeType("SDL_AudioStream *") long stream) {
        return $.PauseAudioStreamDevice(stream);
    }

    // --- [ SDL_ResumeAudioStreamDevice ] ---

    /** {@code bool SDL_ResumeAudioStreamDevice(SDL_AudioStream * stream)} */
    public static @NativeType("bool") boolean SDL_ResumeAudioStreamDevice(@NativeType("SDL_AudioStream *") long stream) {
        return $.ResumeAudioStreamDevice(stream);
    }

    // --- [ SDL_AudioStreamDevicePaused ] ---

    /** {@code bool SDL_AudioStreamDevicePaused(SDL_AudioStream * stream)} */
    public static @NativeType("bool") boolean SDL_AudioStreamDevicePaused(@NativeType("SDL_AudioStream *") long stream) {
        return $.AudioStreamDevicePaused(stream);
    }

    // --- [ SDL_LockAudioStream ] ---

    /** {@code bool SDL_LockAudioStream(SDL_AudioStream * stream)} */
    public static @NativeType("bool") boolean SDL_LockAudioStream(@NativeType("SDL_AudioStream *") long stream) {
        return $.LockAudioStream(stream);
    }

    // --- [ SDL_UnlockAudioStream ] ---

    /** {@code bool SDL_UnlockAudioStream(SDL_AudioStream * stream)} */
    public static @NativeType("bool") boolean SDL_UnlockAudioStream(@NativeType("SDL_AudioStream *") long stream) {
        return $.UnlockAudioStream(stream);
    }

    // --- [ SDL_SetAudioStreamGetCallback ] ---

    /** {@code bool SDL_SetAudioStreamGetCallback(SDL_AudioStream * stream, SDL_AudioStreamCallback callback, void * userdata)} */
    public static @NativeType("bool") boolean SDL_SetAudioStreamGetCallback(@NativeType("SDL_AudioStream *") long stream, @Nullable SDL_AudioStreamCallback callback, @NativeType("void *") long userdata) {
        return $.SetAudioStreamGetCallback(stream, memAddressSafe(callback), userdata);
    }

    // --- [ SDL_SetAudioStreamPutCallback ] ---

    /** {@code bool SDL_SetAudioStreamPutCallback(SDL_AudioStream * stream, SDL_AudioStreamCallback callback, void * userdata)} */
    public static @NativeType("bool") boolean SDL_SetAudioStreamPutCallback(@NativeType("SDL_AudioStream *") long stream, @Nullable SDL_AudioStreamCallback callback, @NativeType("void *") long userdata) {
        return $.SetAudioStreamPutCallback(stream, memAddressSafe(callback), userdata);
    }

    // --- [ SDL_DestroyAudioStream ] ---

    /** {@code void SDL_DestroyAudioStream(SDL_AudioStream * stream)} */
    public static void SDL_DestroyAudioStream(@NativeType("SDL_AudioStream *") long stream) {
        $.DestroyAudioStream(stream);
    }

    // --- [ SDL_OpenAudioDeviceStream ] ---

    /** {@code SDL_AudioStream * SDL_OpenAudioDeviceStream(SDL_AudioDeviceID devid, SDL_AudioSpec const * spec, SDL_AudioStreamCallback callback, void * userdata)} */
    public static @NativeType("SDL_AudioStream *") long SDL_OpenAudioDeviceStream(@NativeType("SDL_AudioDeviceID") int devid, @Nullable @NativeType("SDL_AudioSpec const *") SDL_AudioSpec spec, @Nullable SDL_AudioStreamCallback callback, @NativeType("void *") long userdata) {
        return $.OpenAudioDeviceStream(devid, memAddressSafe(spec), memAddressSafe(callback), userdata);
    }

    // --- [ SDL_SetAudioPostmixCallback ] ---

    /** {@code bool SDL_SetAudioPostmixCallback(SDL_AudioDeviceID devid, SDL_AudioPostmixCallback callback, void * userdata)} */
    public static @NativeType("bool") boolean SDL_SetAudioPostmixCallback(@NativeType("SDL_AudioDeviceID") int devid, @Nullable SDL_AudioPostmixCallback callback, @NativeType("void *") long userdata) {
        return $.SetAudioPostmixCallback(devid, memAddressSafe(callback), userdata);
    }

    // --- [ SDL_LoadWAV_IO ] ---

    /** {@code bool SDL_LoadWAV_IO(SDL_IOStream * src, bool closeio, SDL_AudioSpec * spec, Uint8 ** audio_buf, Uint32 * audio_len)} */
    public static @NativeType("bool") boolean SDL_LoadWAV_IO(@NativeType("SDL_IOStream *") long src, @NativeType("bool") boolean closeio, @NativeType("SDL_AudioSpec *") SDL_AudioSpec spec, @NativeType("Uint8 **") PointerBuffer audio_buf, @NativeType("Uint32 *") IntBuffer audio_len) {
        if (CHECKS) {
            check(audio_buf, 1);
            check(audio_len, 1);
        }
        return $.LoadWAV_IO(src, closeio, spec.address(), memAddress(audio_buf), memAddress(audio_len));
    }

    // --- [ SDL_LoadWAV ] ---

    /** {@code bool SDL_LoadWAV(char const * path, SDL_AudioSpec * spec, Uint8 ** audio_buf, Uint32 * audio_len)} */
    public static @NativeType("bool") boolean SDL_LoadWAV(@NativeType("char const *") ByteBuffer path, @NativeType("SDL_AudioSpec *") SDL_AudioSpec spec, @NativeType("Uint8 **") PointerBuffer audio_buf, @NativeType("Uint32 *") IntBuffer audio_len) {
        if (CHECKS) {
            checkNT1(path);
            check(audio_buf, 1);
            check(audio_len, 1);
        }
        return $.LoadWAV(memAddress(path), spec.address(), memAddress(audio_buf), memAddress(audio_len));
    }

    /** {@code bool SDL_LoadWAV(char const * path, SDL_AudioSpec * spec, Uint8 ** audio_buf, Uint32 * audio_len)} */
    public static @NativeType("bool") boolean SDL_LoadWAV(@NativeType("char const *") CharSequence path, @NativeType("SDL_AudioSpec *") SDL_AudioSpec spec, @NativeType("Uint8 **") PointerBuffer audio_buf, @NativeType("Uint32 *") IntBuffer audio_len) {
        if (CHECKS) {
            check(audio_buf, 1);
            check(audio_len, 1);
        }
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(path, true);
            var pathEncoded = stack.getPointerAddress();
            return $.LoadWAV(pathEncoded, spec.address(), memAddress(audio_buf), memAddress(audio_len));
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ SDL_MixAudio ] ---

    /** {@code bool SDL_MixAudio(Uint8 * dst, Uint8 const * src, SDL_AudioFormat format, Uint32 len, float volume)} */
    public static @NativeType("bool") boolean SDL_MixAudio(@NativeType("Uint8 *") ByteBuffer dst, @NativeType("Uint8 const *") ByteBuffer src, @NativeType("SDL_AudioFormat") int format, float volume) {
        if (CHECKS) {
            check(dst, src.remaining());
        }
        return $.MixAudio(memAddress(dst), memAddress(src), format, src.remaining(), volume);
    }

    // --- [ SDL_ConvertAudioSamples ] ---

    /** {@code bool SDL_ConvertAudioSamples(SDL_AudioSpec const * src_spec, Uint8 const * src_data, int src_len, SDL_AudioSpec const * dst_spec, Uint8 ** dst_data, int * dst_len)} */
    public static @NativeType("bool") boolean SDL_ConvertAudioSamples(@Nullable @NativeType("SDL_AudioSpec const *") SDL_AudioSpec src_spec, @NativeType("Uint8 const *") ByteBuffer src_data, @Nullable @NativeType("SDL_AudioSpec const *") SDL_AudioSpec dst_spec, @NativeType("Uint8 **") PointerBuffer dst_data, @NativeType("int *") IntBuffer dst_len) {
        if (CHECKS) {
            check(dst_data, 1);
            check(dst_len, 1);
        }
        return $.ConvertAudioSamples(memAddressSafe(src_spec), memAddress(src_data), src_data.remaining(), memAddressSafe(dst_spec), memAddress(dst_data), memAddress(dst_len));
    }

    // --- [ SDL_GetAudioFormatName ] ---

    /** {@code char const * SDL_GetAudioFormatName(SDL_AudioFormat format)} */
    public static @Nullable @NativeType("char const *") String SDL_GetAudioFormatName(@NativeType("SDL_AudioFormat") int format) {
        var __result = $.GetAudioFormatName(format);
        return memASCIISafe(__result);
    }

    // --- [ SDL_GetSilenceValueForFormat ] ---

    /** {@code int SDL_GetSilenceValueForFormat(SDL_AudioFormat format)} */
    public static int SDL_GetSilenceValueForFormat(@NativeType("SDL_AudioFormat") int format) {
        return $.GetSilenceValueForFormat(format);
    }

}