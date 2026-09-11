/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.openal;

import java.lang.foreign.*;
import java.util.*;
import java.util.function.IntFunction;

import org.lwjgl.*;
import org.lwjgl.system.*;

import static org.lwjgl.system.Checks.*;
import static org.lwjgl.system.MemoryUtil.*;

public final class ALCapabilities {

    // AL10
    public final MemorySegment
        alGetError,
        alGetErrorDirect,
        alEnable,
        alEnableDirect,
        alDisable,
        alDisableDirect,
        alIsEnabled,
        alIsEnabledDirect,
        alGetBoolean,
        alGetBooleanDirect,
        alGetInteger,
        alGetIntegerDirect,
        alGetFloat,
        alGetFloatDirect,
        alGetDouble,
        alGetDoubleDirect,
        alGetBooleanv,
        alGetBooleanvDirect,
        alGetIntegerv,
        alGetIntegervDirect,
        alGetFloatv,
        alGetFloatvDirect,
        alGetDoublev,
        alGetDoublevDirect,
        alGetString,
        alGetStringDirect,
        alDistanceModel,
        alDistanceModelDirect,
        alDopplerFactor,
        alDopplerFactorDirect,
        alDopplerVelocity,
        alListenerf,
        alListenerfDirect,
        alListeneri,
        alListeneriDirect,
        alListener3f,
        alListener3fDirect,
        alListenerfv,
        alListenerfvDirect,
        alGetListenerf,
        alGetListenerfDirect,
        alGetListeneri,
        alGetListeneriDirect,
        alGetListener3f,
        alGetListener3fDirect,
        alGetListenerfv,
        alGetListenerfvDirect,
        alGenSources,
        alGenSourcesDirect,
        alDeleteSources,
        alDeleteSourcesDirect,
        alIsSource,
        alIsSourceDirect,
        alSourcef,
        alSourcefDirect,
        alSource3f,
        alSource3fDirect,
        alSourcefv,
        alSourcefvDirect,
        alSourcei,
        alSourceiDirect,
        alGetSourcef,
        alGetSourcefDirect,
        alGetSource3f,
        alGetSource3fDirect,
        alGetSourcefv,
        alGetSourcefvDirect,
        alGetSourcei,
        alGetSourceiDirect,
        alGetSourceiv,
        alGetSourceivDirect,
        alSourceQueueBuffers,
        alSourceQueueBuffersDirect,
        alSourceUnqueueBuffers,
        alSourceUnqueueBuffersDirect,
        alSourcePlay,
        alSourcePlayDirect,
        alSourcePause,
        alSourcePauseDirect,
        alSourceStop,
        alSourceStopDirect,
        alSourceRewind,
        alSourceRewindDirect,
        alSourcePlayv,
        alSourcePlayvDirect,
        alSourcePausev,
        alSourcePausevDirect,
        alSourceStopv,
        alSourceStopvDirect,
        alSourceRewindv,
        alSourceRewindvDirect,
        alGenBuffers,
        alGenBuffersDirect,
        alDeleteBuffers,
        alDeleteBuffersDirect,
        alIsBuffer,
        alIsBufferDirect,
        alGetBufferf,
        alGetBufferfDirect,
        alGetBufferi,
        alGetBufferiDirect,
        alBufferData,
        alBufferDataDirect,
        alGetEnumValue,
        alGetEnumValueDirect,
        alGetProcAddress,
        alGetProcAddressDirect,
        alIsExtensionPresent,
        alIsExtensionPresentDirect;

    // AL11
    public final MemorySegment
        alListener3i,
        alListener3iDirect,
        alGetListener3i,
        alGetListener3iDirect,
        alGetListeneriv,
        alGetListenerivDirect,
        alSource3i,
        alSource3iDirect,
        alGetSource3i,
        alGetSource3iDirect,
        alListeneriv,
        alListenerivDirect,
        alSourceiv,
        alSourceivDirect,
        alBufferf,
        alBufferfDirect,
        alBuffer3f,
        alBuffer3fDirect,
        alBufferfv,
        alBufferfvDirect,
        alBufferi,
        alBufferiDirect,
        alBuffer3i,
        alBuffer3iDirect,
        alBufferiv,
        alBufferivDirect,
        alGetBuffer3i,
        alGetBuffer3iDirect,
        alGetBufferiv,
        alGetBufferivDirect,
        alGetBuffer3f,
        alGetBuffer3fDirect,
        alGetBufferfv,
        alGetBufferfvDirect,
        alSpeedOfSound,
        alSpeedOfSoundDirect;

    // EXT_debug
    public final MemorySegment
        alDebugMessageCallbackEXT,
        alDebugMessageCallbackDirectEXT,
        alDebugMessageInsertEXT,
        alDebugMessageInsertDirectEXT,
        alDebugMessageControlEXT,
        alDebugMessageControlDirectEXT,
        alPushDebugGroupEXT,
        alPushDebugGroupDirectEXT,
        alPopDebugGroupEXT,
        alPopDebugGroupDirectEXT,
        alGetDebugMessageLogEXT,
        alGetDebugMessageLogDirectEXT,
        alObjectLabelEXT,
        alObjectLabelDirectEXT,
        alGetObjectLabelEXT,
        alGetObjectLabelDirectEXT,
        alGetPointerEXT,
        alGetPointerDirectEXT,
        alGetPointervEXT,
        alGetPointervDirectEXT;

    // EXT_EFX
    public final MemorySegment
        alGenEffects,
        alGenEffectsDirect,
        alDeleteEffects,
        alDeleteEffectsDirect,
        alIsEffect,
        alIsEffectDirect,
        alEffecti,
        alEffectiDirect,
        alEffectiv,
        alEffectivDirect,
        alEffectf,
        alEffectfDirect,
        alEffectfv,
        alEffectfvDirect,
        alGetEffecti,
        alGetEffectiDirect,
        alGetEffectiv,
        alGetEffectivDirect,
        alGetEffectf,
        alGetEffectfDirect,
        alGetEffectfv,
        alGetEffectfvDirect,
        alGenFilters,
        alGenFiltersDirect,
        alDeleteFilters,
        alDeleteFiltersDirect,
        alIsFilter,
        alIsFilterDirect,
        alFilteri,
        alFilteriDirect,
        alFilteriv,
        alFilterivDirect,
        alFilterf,
        alFilterfDirect,
        alFilterfv,
        alFilterfvDirect,
        alGetFilteri,
        alGetFilteriDirect,
        alGetFilteriv,
        alGetFilterivDirect,
        alGetFilterf,
        alGetFilterfDirect,
        alGetFilterfv,
        alGetFilterfvDirect,
        alGenAuxiliaryEffectSlots,
        alGenAuxiliaryEffectSlotsDirect,
        alDeleteAuxiliaryEffectSlots,
        alDeleteAuxiliaryEffectSlotsDirect,
        alIsAuxiliaryEffectSlot,
        alIsAuxiliaryEffectSlotDirect,
        alAuxiliaryEffectSloti,
        alAuxiliaryEffectSlotiDirect,
        alAuxiliaryEffectSlotiv,
        alAuxiliaryEffectSlotivDirect,
        alAuxiliaryEffectSlotf,
        alAuxiliaryEffectSlotfDirect,
        alAuxiliaryEffectSlotfv,
        alAuxiliaryEffectSlotfvDirect,
        alGetAuxiliaryEffectSloti,
        alGetAuxiliaryEffectSlotiDirect,
        alGetAuxiliaryEffectSlotiv,
        alGetAuxiliaryEffectSlotivDirect,
        alGetAuxiliaryEffectSlotf,
        alGetAuxiliaryEffectSlotfDirect,
        alGetAuxiliaryEffectSlotfv,
        alGetAuxiliaryEffectSlotfvDirect;

    // EXT_STATIC_BUFFER
    public final MemorySegment
        alBufferDataStatic,
        alBufferDataStaticDirect;

    // SOFT_buffer_samples
    public final MemorySegment
        alBufferSamplesSOFT,
        alBufferSubSamplesSOFT,
        alGetBufferSamplesSOFT,
        alIsBufferFormatSupportedSOFT;

    // SOFT_buffer_sub_data
    public final MemorySegment
        alBufferSubDataSOFT,
        alBufferSubDataDirectSOFT;

    // SOFT_callback_buffer
    public final MemorySegment
        alBufferCallbackSOFT,
        alBufferCallbackDirectSOFT,
        alGetBufferPtrSOFT,
        alGetBufferPtrDirectSOFT,
        alGetBuffer3PtrSOFT,
        alGetBuffer3PtrDirectSOFT,
        alGetBufferPtrvSOFT,
        alGetBufferPtrvDirectSOFT;

    // SOFT_deferred_updates
    public final MemorySegment
        alDeferUpdatesSOFT,
        alDeferUpdatesDirectSOFT,
        alProcessUpdatesSOFT,
        alProcessUpdatesDirectSOFT;

    // SOFT_events
    public final MemorySegment
        alEventControlSOFT,
        alEventControlDirectSOFT,
        alEventCallbackSOFT,
        alEventCallbackDirectSOFT,
        alGetPointerSOFT,
        alGetPointerDirectSOFT,
        alGetPointervSOFT,
        alGetPointervDirectSOFT;

    // SOFT_source_latency
    public final MemorySegment
        alSourcedSOFT,
        alSourcedDirectSOFT,
        alSource3dSOFT,
        alSource3dDirectSOFT,
        alSourcedvSOFT,
        alSourcedvDirectSOFT,
        alGetSourcedSOFT,
        alGetSourcedDirectSOFT,
        alGetSource3dSOFT,
        alGetSource3dDirectSOFT,
        alGetSourcedvSOFT,
        alGetSourcedvDirectSOFT,
        alSourcei64SOFT,
        alSourcei64DirectSOFT,
        alSource3i64SOFT,
        alSource3i64DirectSOFT,
        alSourcei64vSOFT,
        alSourcei64vDirectSOFT,
        alGetSourcei64SOFT,
        alGetSourcei64DirectSOFT,
        alGetSource3i64SOFT,
        alGetSource3i64DirectSOFT,
        alGetSourcei64vSOFT,
        alGetSourcei64vDirectSOFT;

    // SOFT_source_resampler
    public final MemorySegment
        alGetStringiSOFT,
        alGetStringiDirectSOFT;

    // SOFT_source_start_delay
    public final MemorySegment
        alSourcePlayAtTimeSOFT,
        alSourcePlayAtTimeDirectSOFT,
        alSourcePlayAtTimevSOFT,
        alSourcePlayAtTimevDirectSOFT;

    /** When true, {@code AL10} is supported. */
    public final boolean OpenAL10;
    /** When true, {@code AL11} is supported. */
    public final boolean OpenAL11;
    /** When true, {@code EXT_32bit_formats} is supported. */
    public final boolean AL_EXT_32bit_formats;
    /** When true, {@code EXT_ALAW} is supported. */
    public final boolean AL_EXT_ALAW;
    /** When true, {@code EXT_BFORMAT} is supported. */
    public final boolean AL_EXT_BFORMAT;
    /** When true, {@code EXT_debug} is supported. */
    public final boolean AL_EXT_debug;
    /** When true, {@code EXT_direct_context} is supported. */
    public final boolean AL_EXT_direct_context;
    /** When true, {@code EXT_DOUBLE} is supported. */
    public final boolean AL_EXT_DOUBLE;
    /** When true, {@code EXT_EFX} is supported. */
    public final boolean ALC_EXT_EFX;
    /** When true, {@code EXT_EXPONENT_DISTANCE} is supported. */
    public final boolean AL_EXT_EXPONENT_DISTANCE;
    /** When true, {@code EXT_FLOAT32} is supported. */
    public final boolean AL_EXT_FLOAT32;
    /** When true, {@code EXT_IMA4} is supported. */
    public final boolean AL_EXT_IMA4;
    /** When true, {@code EXT_LINEAR_DISTANCE} is supported. */
    public final boolean AL_EXT_LINEAR_DISTANCE;
    /** When true, {@code EXT_MCFORMATS} is supported. */
    public final boolean AL_EXT_MCFORMATS;
    /** When true, {@code EXT_MULAW} is supported. */
    public final boolean AL_EXT_MULAW;
    /** When true, {@code EXT_MULAW_BFORMAT} is supported. */
    public final boolean AL_EXT_MULAW_BFORMAT;
    /** When true, {@code EXT_MULAW_MCFORMATS} is supported. */
    public final boolean AL_EXT_MULAW_MCFORMATS;
    /** When true, {@code EXT_OFFSET} is supported. */
    public final boolean AL_EXT_OFFSET;
    /** When true, {@code EXT_source_distance_model} is supported. */
    public final boolean AL_EXT_source_distance_model;
    /** When true, {@code EXT_SOURCE_RADIUS} is supported. */
    public final boolean AL_EXT_SOURCE_RADIUS;
    /** When true, {@code EXT_STATIC_BUFFER} is supported. */
    public final boolean AL_EXT_STATIC_BUFFER;
    /** When true, {@code EXT_STEREO_ANGLES} is supported. */
    public final boolean AL_EXT_STEREO_ANGLES;
    /** When true, {@code EXT_vorbis} is supported. */
    public final boolean AL_EXT_vorbis;
    /** When true, {@code LOKI_IMA_ADPCM} is supported. */
    public final boolean AL_LOKI_IMA_ADPCM;
    /** When true, {@code LOKI_quadriphonic} is supported. */
    public final boolean AL_LOKI_quadriphonic;
    /** When true, {@code LOKI_WAVE_format} is supported. */
    public final boolean AL_LOKI_WAVE_format;
    /** When true, {@code SOFT_bformat_ex} is supported. */
    public final boolean AL_SOFT_bformat_ex;
    /** When true, {@code SOFT_bformat_hoa} is supported. */
    public final boolean AL_SOFT_bformat_hoa;
    /** When true, {@code SOFT_block_alignment} is supported. */
    public final boolean AL_SOFT_block_alignment;
    /** When true, {@code SOFT_buffer_length_query} is supported. */
    public final boolean AL_SOFT_buffer_length_query;
    /** When true, {@code SOFT_buffer_samples} is supported. */
    public final boolean AL_SOFT_buffer_samples;
    /** When true, {@code SOFT_buffer_sub_data} is supported. */
    public final boolean AL_SOFT_buffer_sub_data;
    /** When true, {@code SOFT_callback_buffer} is supported. */
    public final boolean AL_SOFT_callback_buffer;
    /** When true, {@code SOFT_deferred_updates} is supported. */
    public final boolean AL_SOFT_deferred_updates;
    /** When true, {@code SOFT_direct_channels} is supported. */
    public final boolean AL_SOFT_direct_channels;
    /** When true, {@code SOFT_direct_channels_remix} is supported. */
    public final boolean AL_SOFT_direct_channels_remix;
    /** When true, {@code SOFT_effect_target} is supported. */
    public final boolean AL_SOFT_effect_target;
    /** When true, {@code SOFT_events} is supported. */
    public final boolean AL_SOFT_events;
    /** When true, {@code SOFT_gain_clamp_ex} is supported. */
    public final boolean AL_SOFT_gain_clamp_ex;
    /** When true, {@code SOFT_loop_points} is supported. */
    public final boolean AL_SOFT_loop_points;
    /** When true, {@code SOFT_MSADPCM} is supported. */
    public final boolean AL_SOFT_MSADPCM;
    /** When true, {@code SOFT_source_latency} is supported. */
    public final boolean AL_SOFT_source_latency;
    /** When true, {@code SOFT_source_length} is supported. */
    public final boolean AL_SOFT_source_length;
    /** When true, {@code SOFT_source_resampler} is supported. */
    public final boolean AL_SOFT_source_resampler;
    /** When true, {@code SOFT_source_spatialize} is supported. */
    public final boolean AL_SOFT_source_spatialize;
    /** When true, {@code SOFT_source_start_delay} is supported. */
    public final boolean AL_SOFT_source_start_delay;
    /** When true, {@code SOFT_UHJ} is supported. */
    public final boolean AL_SOFT_UHJ;
    /** When true, {@code SOFT_UHJ_ex} is supported. */
    public final boolean AL_SOFT_UHJ_ex;
    /** When true, {@code SOFTX_hold_on_disconnect} is supported. */
    public final boolean AL_SOFTX_hold_on_disconnect;

    /** Off-heap array of the above function addresses. */
    final PointerBuffer addresses;

    ALCapabilities(FunctionProvider provider, Set<String> ext, IntFunction<PointerBuffer> bufferFactory) {
        var caps = bufferFactory.apply(289);

        OpenAL10 = check_AL10(provider, caps, ext);
        OpenAL11 = check_AL11(provider, caps, ext);
        AL_EXT_32bit_formats = ext.contains("AL_EXT_32bit_formats");
        AL_EXT_ALAW = ext.contains("AL_EXT_ALAW");
        AL_EXT_BFORMAT = ext.contains("AL_EXT_BFORMAT");
        AL_EXT_debug = check_EXT_debug(provider, caps, ext);
        AL_EXT_direct_context = ext.contains("AL_EXT_direct_context");
        AL_EXT_DOUBLE = ext.contains("AL_EXT_DOUBLE");
        ALC_EXT_EFX = check_EXT_EFX(provider, caps, ext);
        AL_EXT_EXPONENT_DISTANCE = ext.contains("AL_EXT_EXPONENT_DISTANCE");
        AL_EXT_FLOAT32 = ext.contains("AL_EXT_FLOAT32");
        AL_EXT_IMA4 = ext.contains("AL_EXT_IMA4");
        AL_EXT_LINEAR_DISTANCE = ext.contains("AL_EXT_LINEAR_DISTANCE");
        AL_EXT_MCFORMATS = ext.contains("AL_EXT_MCFORMATS");
        AL_EXT_MULAW = ext.contains("AL_EXT_MULAW");
        AL_EXT_MULAW_BFORMAT = ext.contains("AL_EXT_MULAW_BFORMAT");
        AL_EXT_MULAW_MCFORMATS = ext.contains("AL_EXT_MULAW_MCFORMATS");
        AL_EXT_OFFSET = ext.contains("AL_EXT_OFFSET");
        AL_EXT_source_distance_model = ext.contains("AL_EXT_source_distance_model");
        AL_EXT_SOURCE_RADIUS = ext.contains("AL_EXT_SOURCE_RADIUS");
        AL_EXT_STATIC_BUFFER = check_EXT_STATIC_BUFFER(provider, caps, ext);
        AL_EXT_STEREO_ANGLES = ext.contains("AL_EXT_STEREO_ANGLES");
        AL_EXT_vorbis = ext.contains("AL_EXT_vorbis");
        AL_LOKI_IMA_ADPCM = ext.contains("AL_LOKI_IMA_ADPCM");
        AL_LOKI_quadriphonic = ext.contains("AL_LOKI_quadriphonic");
        AL_LOKI_WAVE_format = ext.contains("AL_LOKI_WAVE_format");
        AL_SOFT_bformat_ex = ext.contains("AL_SOFT_bformat_ex");
        AL_SOFT_bformat_hoa = ext.contains("AL_SOFT_bformat_hoa");
        AL_SOFT_block_alignment = ext.contains("AL_SOFT_block_alignment");
        AL_SOFT_buffer_length_query = ext.contains("AL_SOFT_buffer_length_query");
        AL_SOFT_buffer_samples = check_SOFT_buffer_samples(provider, caps, ext);
        AL_SOFT_buffer_sub_data = check_SOFT_buffer_sub_data(provider, caps, ext);
        AL_SOFT_callback_buffer = check_SOFT_callback_buffer(provider, caps, ext);
        AL_SOFT_deferred_updates = check_SOFT_deferred_updates(provider, caps, ext);
        AL_SOFT_direct_channels = ext.contains("AL_SOFT_direct_channels");
        AL_SOFT_direct_channels_remix = ext.contains("AL_SOFT_direct_channels_remix");
        AL_SOFT_effect_target = ext.contains("AL_SOFT_effect_target");
        AL_SOFT_events = check_SOFT_events(provider, caps, ext);
        AL_SOFT_gain_clamp_ex = ext.contains("AL_SOFT_gain_clamp_ex");
        AL_SOFT_loop_points = ext.contains("AL_SOFT_loop_points");
        AL_SOFT_MSADPCM = ext.contains("AL_SOFT_MSADPCM");
        AL_SOFT_source_latency = check_SOFT_source_latency(provider, caps, ext);
        AL_SOFT_source_length = ext.contains("AL_SOFT_source_length");
        AL_SOFT_source_resampler = check_SOFT_source_resampler(provider, caps, ext);
        AL_SOFT_source_spatialize = ext.contains("AL_SOFT_source_spatialize");
        AL_SOFT_source_start_delay = check_SOFT_source_start_delay(provider, caps, ext);
        AL_SOFT_UHJ = ext.contains("AL_SOFT_UHJ");
        AL_SOFT_UHJ_ex = ext.contains("AL_SOFT_UHJ_ex");
        AL_SOFTX_hold_on_disconnect = ext.contains("AL_SOFTX_hold_on_disconnect");

        alGetError = get(caps, 0);
        alGetErrorDirect = get(caps, 1);
        alEnable = get(caps, 2);
        alEnableDirect = get(caps, 3);
        alDisable = get(caps, 4);
        alDisableDirect = get(caps, 5);
        alIsEnabled = get(caps, 6);
        alIsEnabledDirect = get(caps, 7);
        alGetBoolean = get(caps, 8);
        alGetBooleanDirect = get(caps, 9);
        alGetInteger = get(caps, 10);
        alGetIntegerDirect = get(caps, 11);
        alGetFloat = get(caps, 12);
        alGetFloatDirect = get(caps, 13);
        alGetDouble = get(caps, 14);
        alGetDoubleDirect = get(caps, 15);
        alGetBooleanv = get(caps, 16);
        alGetBooleanvDirect = get(caps, 17);
        alGetIntegerv = get(caps, 18);
        alGetIntegervDirect = get(caps, 19);
        alGetFloatv = get(caps, 20);
        alGetFloatvDirect = get(caps, 21);
        alGetDoublev = get(caps, 22);
        alGetDoublevDirect = get(caps, 23);
        alGetString = get(caps, 24);
        alGetStringDirect = get(caps, 25);
        alDistanceModel = get(caps, 26);
        alDistanceModelDirect = get(caps, 27);
        alDopplerFactor = get(caps, 28);
        alDopplerFactorDirect = get(caps, 29);
        alDopplerVelocity = get(caps, 30);
        alListenerf = get(caps, 31);
        alListenerfDirect = get(caps, 32);
        alListeneri = get(caps, 33);
        alListeneriDirect = get(caps, 34);
        alListener3f = get(caps, 35);
        alListener3fDirect = get(caps, 36);
        alListenerfv = get(caps, 37);
        alListenerfvDirect = get(caps, 38);
        alGetListenerf = get(caps, 39);
        alGetListenerfDirect = get(caps, 40);
        alGetListeneri = get(caps, 41);
        alGetListeneriDirect = get(caps, 42);
        alGetListener3f = get(caps, 43);
        alGetListener3fDirect = get(caps, 44);
        alGetListenerfv = get(caps, 45);
        alGetListenerfvDirect = get(caps, 46);
        alGenSources = get(caps, 47);
        alGenSourcesDirect = get(caps, 48);
        alDeleteSources = get(caps, 49);
        alDeleteSourcesDirect = get(caps, 50);
        alIsSource = get(caps, 51);
        alIsSourceDirect = get(caps, 52);
        alSourcef = get(caps, 53);
        alSourcefDirect = get(caps, 54);
        alSource3f = get(caps, 55);
        alSource3fDirect = get(caps, 56);
        alSourcefv = get(caps, 57);
        alSourcefvDirect = get(caps, 58);
        alSourcei = get(caps, 59);
        alSourceiDirect = get(caps, 60);
        alGetSourcef = get(caps, 61);
        alGetSourcefDirect = get(caps, 62);
        alGetSource3f = get(caps, 63);
        alGetSource3fDirect = get(caps, 64);
        alGetSourcefv = get(caps, 65);
        alGetSourcefvDirect = get(caps, 66);
        alGetSourcei = get(caps, 67);
        alGetSourceiDirect = get(caps, 68);
        alGetSourceiv = get(caps, 69);
        alGetSourceivDirect = get(caps, 70);
        alSourceQueueBuffers = get(caps, 71);
        alSourceQueueBuffersDirect = get(caps, 72);
        alSourceUnqueueBuffers = get(caps, 73);
        alSourceUnqueueBuffersDirect = get(caps, 74);
        alSourcePlay = get(caps, 75);
        alSourcePlayDirect = get(caps, 76);
        alSourcePause = get(caps, 77);
        alSourcePauseDirect = get(caps, 78);
        alSourceStop = get(caps, 79);
        alSourceStopDirect = get(caps, 80);
        alSourceRewind = get(caps, 81);
        alSourceRewindDirect = get(caps, 82);
        alSourcePlayv = get(caps, 83);
        alSourcePlayvDirect = get(caps, 84);
        alSourcePausev = get(caps, 85);
        alSourcePausevDirect = get(caps, 86);
        alSourceStopv = get(caps, 87);
        alSourceStopvDirect = get(caps, 88);
        alSourceRewindv = get(caps, 89);
        alSourceRewindvDirect = get(caps, 90);
        alGenBuffers = get(caps, 91);
        alGenBuffersDirect = get(caps, 92);
        alDeleteBuffers = get(caps, 93);
        alDeleteBuffersDirect = get(caps, 94);
        alIsBuffer = get(caps, 95);
        alIsBufferDirect = get(caps, 96);
        alGetBufferf = get(caps, 97);
        alGetBufferfDirect = get(caps, 98);
        alGetBufferi = get(caps, 99);
        alGetBufferiDirect = get(caps, 100);
        alBufferData = get(caps, 101);
        alBufferDataDirect = get(caps, 102);
        alGetEnumValue = get(caps, 103);
        alGetEnumValueDirect = get(caps, 104);
        alGetProcAddress = get(caps, 105);
        alGetProcAddressDirect = get(caps, 106);
        alIsExtensionPresent = get(caps, 107);
        alIsExtensionPresentDirect = get(caps, 108);
        alListener3i = get(caps, 109);
        alListener3iDirect = get(caps, 110);
        alGetListener3i = get(caps, 111);
        alGetListener3iDirect = get(caps, 112);
        alGetListeneriv = get(caps, 113);
        alGetListenerivDirect = get(caps, 114);
        alSource3i = get(caps, 115);
        alSource3iDirect = get(caps, 116);
        alGetSource3i = get(caps, 117);
        alGetSource3iDirect = get(caps, 118);
        alListeneriv = get(caps, 119);
        alListenerivDirect = get(caps, 120);
        alSourceiv = get(caps, 121);
        alSourceivDirect = get(caps, 122);
        alBufferf = get(caps, 123);
        alBufferfDirect = get(caps, 124);
        alBuffer3f = get(caps, 125);
        alBuffer3fDirect = get(caps, 126);
        alBufferfv = get(caps, 127);
        alBufferfvDirect = get(caps, 128);
        alBufferi = get(caps, 129);
        alBufferiDirect = get(caps, 130);
        alBuffer3i = get(caps, 131);
        alBuffer3iDirect = get(caps, 132);
        alBufferiv = get(caps, 133);
        alBufferivDirect = get(caps, 134);
        alGetBuffer3i = get(caps, 135);
        alGetBuffer3iDirect = get(caps, 136);
        alGetBufferiv = get(caps, 137);
        alGetBufferivDirect = get(caps, 138);
        alGetBuffer3f = get(caps, 139);
        alGetBuffer3fDirect = get(caps, 140);
        alGetBufferfv = get(caps, 141);
        alGetBufferfvDirect = get(caps, 142);
        alSpeedOfSound = get(caps, 143);
        alSpeedOfSoundDirect = get(caps, 144);
        alDebugMessageCallbackEXT = get(caps, 145);
        alDebugMessageCallbackDirectEXT = get(caps, 146);
        alDebugMessageInsertEXT = get(caps, 147);
        alDebugMessageInsertDirectEXT = get(caps, 148);
        alDebugMessageControlEXT = get(caps, 149);
        alDebugMessageControlDirectEXT = get(caps, 150);
        alPushDebugGroupEXT = get(caps, 151);
        alPushDebugGroupDirectEXT = get(caps, 152);
        alPopDebugGroupEXT = get(caps, 153);
        alPopDebugGroupDirectEXT = get(caps, 154);
        alGetDebugMessageLogEXT = get(caps, 155);
        alGetDebugMessageLogDirectEXT = get(caps, 156);
        alObjectLabelEXT = get(caps, 157);
        alObjectLabelDirectEXT = get(caps, 158);
        alGetObjectLabelEXT = get(caps, 159);
        alGetObjectLabelDirectEXT = get(caps, 160);
        alGetPointerEXT = get(caps, 161);
        alGetPointerDirectEXT = get(caps, 162);
        alGetPointervEXT = get(caps, 163);
        alGetPointervDirectEXT = get(caps, 164);
        alGenEffects = get(caps, 165);
        alGenEffectsDirect = get(caps, 166);
        alDeleteEffects = get(caps, 167);
        alDeleteEffectsDirect = get(caps, 168);
        alIsEffect = get(caps, 169);
        alIsEffectDirect = get(caps, 170);
        alEffecti = get(caps, 171);
        alEffectiDirect = get(caps, 172);
        alEffectiv = get(caps, 173);
        alEffectivDirect = get(caps, 174);
        alEffectf = get(caps, 175);
        alEffectfDirect = get(caps, 176);
        alEffectfv = get(caps, 177);
        alEffectfvDirect = get(caps, 178);
        alGetEffecti = get(caps, 179);
        alGetEffectiDirect = get(caps, 180);
        alGetEffectiv = get(caps, 181);
        alGetEffectivDirect = get(caps, 182);
        alGetEffectf = get(caps, 183);
        alGetEffectfDirect = get(caps, 184);
        alGetEffectfv = get(caps, 185);
        alGetEffectfvDirect = get(caps, 186);
        alGenFilters = get(caps, 187);
        alGenFiltersDirect = get(caps, 188);
        alDeleteFilters = get(caps, 189);
        alDeleteFiltersDirect = get(caps, 190);
        alIsFilter = get(caps, 191);
        alIsFilterDirect = get(caps, 192);
        alFilteri = get(caps, 193);
        alFilteriDirect = get(caps, 194);
        alFilteriv = get(caps, 195);
        alFilterivDirect = get(caps, 196);
        alFilterf = get(caps, 197);
        alFilterfDirect = get(caps, 198);
        alFilterfv = get(caps, 199);
        alFilterfvDirect = get(caps, 200);
        alGetFilteri = get(caps, 201);
        alGetFilteriDirect = get(caps, 202);
        alGetFilteriv = get(caps, 203);
        alGetFilterivDirect = get(caps, 204);
        alGetFilterf = get(caps, 205);
        alGetFilterfDirect = get(caps, 206);
        alGetFilterfv = get(caps, 207);
        alGetFilterfvDirect = get(caps, 208);
        alGenAuxiliaryEffectSlots = get(caps, 209);
        alGenAuxiliaryEffectSlotsDirect = get(caps, 210);
        alDeleteAuxiliaryEffectSlots = get(caps, 211);
        alDeleteAuxiliaryEffectSlotsDirect = get(caps, 212);
        alIsAuxiliaryEffectSlot = get(caps, 213);
        alIsAuxiliaryEffectSlotDirect = get(caps, 214);
        alAuxiliaryEffectSloti = get(caps, 215);
        alAuxiliaryEffectSlotiDirect = get(caps, 216);
        alAuxiliaryEffectSlotiv = get(caps, 217);
        alAuxiliaryEffectSlotivDirect = get(caps, 218);
        alAuxiliaryEffectSlotf = get(caps, 219);
        alAuxiliaryEffectSlotfDirect = get(caps, 220);
        alAuxiliaryEffectSlotfv = get(caps, 221);
        alAuxiliaryEffectSlotfvDirect = get(caps, 222);
        alGetAuxiliaryEffectSloti = get(caps, 223);
        alGetAuxiliaryEffectSlotiDirect = get(caps, 224);
        alGetAuxiliaryEffectSlotiv = get(caps, 225);
        alGetAuxiliaryEffectSlotivDirect = get(caps, 226);
        alGetAuxiliaryEffectSlotf = get(caps, 227);
        alGetAuxiliaryEffectSlotfDirect = get(caps, 228);
        alGetAuxiliaryEffectSlotfv = get(caps, 229);
        alGetAuxiliaryEffectSlotfvDirect = get(caps, 230);
        alBufferDataStatic = get(caps, 231);
        alBufferDataStaticDirect = get(caps, 232);
        alBufferSamplesSOFT = get(caps, 233);
        alBufferSubSamplesSOFT = get(caps, 234);
        alGetBufferSamplesSOFT = get(caps, 235);
        alIsBufferFormatSupportedSOFT = get(caps, 236);
        alBufferSubDataSOFT = get(caps, 237);
        alBufferSubDataDirectSOFT = get(caps, 238);
        alBufferCallbackSOFT = get(caps, 239);
        alBufferCallbackDirectSOFT = get(caps, 240);
        alGetBufferPtrSOFT = get(caps, 241);
        alGetBufferPtrDirectSOFT = get(caps, 242);
        alGetBuffer3PtrSOFT = get(caps, 243);
        alGetBuffer3PtrDirectSOFT = get(caps, 244);
        alGetBufferPtrvSOFT = get(caps, 245);
        alGetBufferPtrvDirectSOFT = get(caps, 246);
        alDeferUpdatesSOFT = get(caps, 247);
        alDeferUpdatesDirectSOFT = get(caps, 248);
        alProcessUpdatesSOFT = get(caps, 249);
        alProcessUpdatesDirectSOFT = get(caps, 250);
        alEventControlSOFT = get(caps, 251);
        alEventControlDirectSOFT = get(caps, 252);
        alEventCallbackSOFT = get(caps, 253);
        alEventCallbackDirectSOFT = get(caps, 254);
        alGetPointerSOFT = get(caps, 255);
        alGetPointerDirectSOFT = get(caps, 256);
        alGetPointervSOFT = get(caps, 257);
        alGetPointervDirectSOFT = get(caps, 258);
        alSourcedSOFT = get(caps, 259);
        alSourcedDirectSOFT = get(caps, 260);
        alSource3dSOFT = get(caps, 261);
        alSource3dDirectSOFT = get(caps, 262);
        alSourcedvSOFT = get(caps, 263);
        alSourcedvDirectSOFT = get(caps, 264);
        alGetSourcedSOFT = get(caps, 265);
        alGetSourcedDirectSOFT = get(caps, 266);
        alGetSource3dSOFT = get(caps, 267);
        alGetSource3dDirectSOFT = get(caps, 268);
        alGetSourcedvSOFT = get(caps, 269);
        alGetSourcedvDirectSOFT = get(caps, 270);
        alSourcei64SOFT = get(caps, 271);
        alSourcei64DirectSOFT = get(caps, 272);
        alSource3i64SOFT = get(caps, 273);
        alSource3i64DirectSOFT = get(caps, 274);
        alSourcei64vSOFT = get(caps, 275);
        alSourcei64vDirectSOFT = get(caps, 276);
        alGetSourcei64SOFT = get(caps, 277);
        alGetSourcei64DirectSOFT = get(caps, 278);
        alGetSource3i64SOFT = get(caps, 279);
        alGetSource3i64DirectSOFT = get(caps, 280);
        alGetSourcei64vSOFT = get(caps, 281);
        alGetSourcei64vDirectSOFT = get(caps, 282);
        alGetStringiSOFT = get(caps, 283);
        alGetStringiDirectSOFT = get(caps, 284);
        alSourcePlayAtTimeSOFT = get(caps, 285);
        alSourcePlayAtTimeDirectSOFT = get(caps, 286);
        alSourcePlayAtTimevSOFT = get(caps, 287);
        alSourcePlayAtTimevDirectSOFT = get(caps, 288);

        addresses = ThreadLocalUtil.setupAddressBuffer(caps);
    }

    private static MemorySegment get(PointerBuffer caps, int index) {
        var address = caps.get(index);
        return address == NULL ? MemorySegment.NULL : MemorySegment.ofAddress(address);
    }

    /** Returns the buffer of OpenAL function pointers. */
    public PointerBuffer getAddressBuffer() {
        return addresses;
    }

    private static boolean check_AL10(FunctionProvider provider, PointerBuffer caps, Set<String> ext) {
        if (!ext.contains("OpenAL10")) {
            return false;
        }

        return checkFunctions(provider, caps, new int[] {
            0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38,
            39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, 62, 63, 64, 65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75,
            76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 91, 92, 93, 94, 95, 96, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108
        },
            "alGetError", "alGetErrorDirect", "alEnable", "alEnableDirect", "alDisable", "alDisableDirect", "alIsEnabled", "alIsEnabledDirect", "alGetBoolean",
            "alGetBooleanDirect", "alGetInteger", "alGetIntegerDirect", "alGetFloat", "alGetFloatDirect", "alGetDouble", "alGetDoubleDirect", "alGetBooleanv",
            "alGetBooleanvDirect", "alGetIntegerv", "alGetIntegervDirect", "alGetFloatv", "alGetFloatvDirect", "alGetDoublev", "alGetDoublevDirect",
            "alGetString", "alGetStringDirect", "alDistanceModel", "alDistanceModelDirect", "alDopplerFactor", "alDopplerFactorDirect", "alDopplerVelocity",
            "alListenerf", "alListenerfDirect", "alListeneri", "alListeneriDirect", "alListener3f", "alListener3fDirect", "alListenerfv", "alListenerfvDirect",
            "alGetListenerf", "alGetListenerfDirect", "alGetListeneri", "alGetListeneriDirect", "alGetListener3f", "alGetListener3fDirect", "alGetListenerfv",
            "alGetListenerfvDirect", "alGenSources", "alGenSourcesDirect", "alDeleteSources", "alDeleteSourcesDirect", "alIsSource", "alIsSourceDirect",
            "alSourcef", "alSourcefDirect", "alSource3f", "alSource3fDirect", "alSourcefv", "alSourcefvDirect", "alSourcei", "alSourceiDirect", "alGetSourcef",
            "alGetSourcefDirect", "alGetSource3f", "alGetSource3fDirect", "alGetSourcefv", "alGetSourcefvDirect", "alGetSourcei", "alGetSourceiDirect",
            "alGetSourceiv", "alGetSourceivDirect", "alSourceQueueBuffers", "alSourceQueueBuffersDirect", "alSourceUnqueueBuffers",
            "alSourceUnqueueBuffersDirect", "alSourcePlay", "alSourcePlayDirect", "alSourcePause", "alSourcePauseDirect", "alSourceStop", "alSourceStopDirect",
            "alSourceRewind", "alSourceRewindDirect", "alSourcePlayv", "alSourcePlayvDirect", "alSourcePausev", "alSourcePausevDirect", "alSourceStopv",
            "alSourceStopvDirect", "alSourceRewindv", "alSourceRewindvDirect", "alGenBuffers", "alGenBuffersDirect", "alDeleteBuffers", "alDeleteBuffersDirect",
            "alIsBuffer", "alIsBufferDirect", "alGetBufferf", "alGetBufferfDirect", "alGetBufferi", "alGetBufferiDirect", "alBufferData", "alBufferDataDirect",
            "alGetEnumValue", "alGetEnumValueDirect", "alGetProcAddress", "alGetProcAddressDirect", "alIsExtensionPresent", "alIsExtensionPresentDirect"
        ) || reportMissing("AL", "OpenAL10");
    }

    private static boolean check_AL11(FunctionProvider provider, PointerBuffer caps, Set<String> ext) {
        if (!ext.contains("OpenAL11")) {
            return false;
        }

        return checkFunctions(provider, caps, new int[] {
            109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 123, 124, 125, 126, 127, 128, 129, 130, 131, 132, 133, 134, 135, 136, 137,
            138, 139, 140, 141, 142, 143, 144
        },
            "alListener3i", "alListener3iDirect", "alGetListener3i", "alGetListener3iDirect", "alGetListeneriv", "alGetListenerivDirect", "alSource3i",
            "alSource3iDirect", "alGetSource3i", "alGetSource3iDirect", "alListeneriv", "alListenerivDirect", "alSourceiv", "alSourceivDirect", "alBufferf",
            "alBufferfDirect", "alBuffer3f", "alBuffer3fDirect", "alBufferfv", "alBufferfvDirect", "alBufferi", "alBufferiDirect", "alBuffer3i",
            "alBuffer3iDirect", "alBufferiv", "alBufferivDirect", "alGetBuffer3i", "alGetBuffer3iDirect", "alGetBufferiv", "alGetBufferivDirect",
            "alGetBuffer3f", "alGetBuffer3fDirect", "alGetBufferfv", "alGetBufferfvDirect", "alSpeedOfSound", "alSpeedOfSoundDirect"
        ) || reportMissing("AL", "OpenAL11");
    }

    private static boolean check_EXT_debug(FunctionProvider provider, PointerBuffer caps, Set<String> ext) {
        if (!ext.contains("AL_EXT_debug")) {
            return false;
        }

        return checkFunctions(provider, caps, new int[] {
            145, 146, 147, 148, 149, 150, 151, 152, 153, 154, 155, 156, 157, 158, 159, 160, 161, 162, 163, 164
        },
            "alDebugMessageCallbackEXT", "alDebugMessageCallbackDirectEXT", "alDebugMessageInsertEXT", "alDebugMessageInsertDirectEXT",
            "alDebugMessageControlEXT", "alDebugMessageControlDirectEXT", "alPushDebugGroupEXT", "alPushDebugGroupDirectEXT", "alPopDebugGroupEXT",
            "alPopDebugGroupDirectEXT", "alGetDebugMessageLogEXT", "alGetDebugMessageLogDirectEXT", "alObjectLabelEXT", "alObjectLabelDirectEXT",
            "alGetObjectLabelEXT", "alGetObjectLabelDirectEXT", "alGetPointerEXT", "alGetPointerDirectEXT", "alGetPointervEXT", "alGetPointervDirectEXT"
        ) || reportMissing("AL", "AL_EXT_debug");
    }

    private static boolean check_EXT_EFX(FunctionProvider provider, PointerBuffer caps, Set<String> ext) {
        if (!ext.contains("ALC_EXT_EFX")) {
            return false;
        }

        return checkFunctions(provider, caps, new int[] {
            165, 166, 167, 168, 169, 170, 171, 172, 173, 174, 175, 176, 177, 178, 179, 180, 181, 182, 183, 184, 185, 186, 187, 188, 189, 190, 191, 192, 193,
            194, 195, 196, 197, 198, 199, 200, 201, 202, 203, 204, 205, 206, 207, 208, 209, 210, 211, 212, 213, 214, 215, 216, 217, 218, 219, 220, 221, 222,
            223, 224, 225, 226, 227, 228, 229, 230
        },
            "alGenEffects", "alGenEffectsDirect", "alDeleteEffects", "alDeleteEffectsDirect", "alIsEffect", "alIsEffectDirect", "alEffecti", "alEffectiDirect",
            "alEffectiv", "alEffectivDirect", "alEffectf", "alEffectfDirect", "alEffectfv", "alEffectfvDirect", "alGetEffecti", "alGetEffectiDirect",
            "alGetEffectiv", "alGetEffectivDirect", "alGetEffectf", "alGetEffectfDirect", "alGetEffectfv", "alGetEffectfvDirect", "alGenFilters",
            "alGenFiltersDirect", "alDeleteFilters", "alDeleteFiltersDirect", "alIsFilter", "alIsFilterDirect", "alFilteri", "alFilteriDirect", "alFilteriv",
            "alFilterivDirect", "alFilterf", "alFilterfDirect", "alFilterfv", "alFilterfvDirect", "alGetFilteri", "alGetFilteriDirect", "alGetFilteriv",
            "alGetFilterivDirect", "alGetFilterf", "alGetFilterfDirect", "alGetFilterfv", "alGetFilterfvDirect", "alGenAuxiliaryEffectSlots",
            "alGenAuxiliaryEffectSlotsDirect", "alDeleteAuxiliaryEffectSlots", "alDeleteAuxiliaryEffectSlotsDirect", "alIsAuxiliaryEffectSlot",
            "alIsAuxiliaryEffectSlotDirect", "alAuxiliaryEffectSloti", "alAuxiliaryEffectSlotiDirect", "alAuxiliaryEffectSlotiv",
            "alAuxiliaryEffectSlotivDirect", "alAuxiliaryEffectSlotf", "alAuxiliaryEffectSlotfDirect", "alAuxiliaryEffectSlotfv",
            "alAuxiliaryEffectSlotfvDirect", "alGetAuxiliaryEffectSloti", "alGetAuxiliaryEffectSlotiDirect", "alGetAuxiliaryEffectSlotiv",
            "alGetAuxiliaryEffectSlotivDirect", "alGetAuxiliaryEffectSlotf", "alGetAuxiliaryEffectSlotfDirect", "alGetAuxiliaryEffectSlotfv",
            "alGetAuxiliaryEffectSlotfvDirect"
        ) || reportMissing("AL", "ALC_EXT_EFX");
    }

    private static boolean check_EXT_STATIC_BUFFER(FunctionProvider provider, PointerBuffer caps, Set<String> ext) {
        if (!ext.contains("AL_EXT_STATIC_BUFFER")) {
            return false;
        }

        return checkFunctions(provider, caps, new int[] {
            231, 232
        },
            "alBufferDataStatic", "alBufferDataStaticDirect"
        ) || reportMissing("AL", "AL_EXT_STATIC_BUFFER");
    }

    private static boolean check_SOFT_buffer_samples(FunctionProvider provider, PointerBuffer caps, Set<String> ext) {
        if (!ext.contains("AL_SOFT_buffer_samples")) {
            return false;
        }

        return checkFunctions(provider, caps, new int[] {
            233, 234, 235, 236
        },
            "alBufferSamplesSOFT", "alBufferSubSamplesSOFT", "alGetBufferSamplesSOFT", "alIsBufferFormatSupportedSOFT"
        ) || reportMissing("AL", "AL_SOFT_buffer_samples");
    }

    private static boolean check_SOFT_buffer_sub_data(FunctionProvider provider, PointerBuffer caps, Set<String> ext) {
        if (!ext.contains("AL_SOFT_buffer_sub_data")) {
            return false;
        }

        return checkFunctions(provider, caps, new int[] {
            237, 238
        },
            "alBufferSubDataSOFT", "alBufferSubDataDirectSOFT"
        ) || reportMissing("AL", "AL_SOFT_buffer_sub_data");
    }

    private static boolean check_SOFT_callback_buffer(FunctionProvider provider, PointerBuffer caps, Set<String> ext) {
        if (!ext.contains("AL_SOFT_callback_buffer")) {
            return false;
        }

        return checkFunctions(provider, caps, new int[] {
            239, 240, 241, 242, 243, 244, 245, 246
        },
            "alBufferCallbackSOFT", "alBufferCallbackDirectSOFT", "alGetBufferPtrSOFT", "alGetBufferPtrDirectSOFT", "alGetBuffer3PtrSOFT",
            "alGetBuffer3PtrDirectSOFT", "alGetBufferPtrvSOFT", "alGetBufferPtrvDirectSOFT"
        ) || reportMissing("AL", "AL_SOFT_callback_buffer");
    }

    private static boolean check_SOFT_deferred_updates(FunctionProvider provider, PointerBuffer caps, Set<String> ext) {
        if (!ext.contains("AL_SOFT_deferred_updates")) {
            return false;
        }

        return checkFunctions(provider, caps, new int[] {
            247, 248, 249, 250
        },
            "alDeferUpdatesSOFT", "alDeferUpdatesDirectSOFT", "alProcessUpdatesSOFT", "alProcessUpdatesDirectSOFT"
        ) || reportMissing("AL", "AL_SOFT_deferred_updates");
    }

    private static boolean check_SOFT_events(FunctionProvider provider, PointerBuffer caps, Set<String> ext) {
        if (!ext.contains("AL_SOFT_events")) {
            return false;
        }

        return checkFunctions(provider, caps, new int[] {
            251, 252, 253, 254, 255, 256, 257, 258
        },
            "alEventControlSOFT", "alEventControlDirectSOFT", "alEventCallbackSOFT", "alEventCallbackDirectSOFT", "alGetPointerSOFT", "alGetPointerDirectSOFT",
            "alGetPointervSOFT", "alGetPointervDirectSOFT"
        ) || reportMissing("AL", "AL_SOFT_events");
    }

    private static boolean check_SOFT_source_latency(FunctionProvider provider, PointerBuffer caps, Set<String> ext) {
        if (!ext.contains("AL_SOFT_source_latency")) {
            return false;
        }

        return checkFunctions(provider, caps, new int[] {
            259, 260, 261, 262, 263, 264, 265, 266, 267, 268, 269, 270, 271, 272, 273, 274, 275, 276, 277, 278, 279, 280, 281, 282
        },
            "alSourcedSOFT", "alSourcedDirectSOFT", "alSource3dSOFT", "alSource3dDirectSOFT", "alSourcedvSOFT", "alSourcedvDirectSOFT", "alGetSourcedSOFT",
            "alGetSourcedDirectSOFT", "alGetSource3dSOFT", "alGetSource3dDirectSOFT", "alGetSourcedvSOFT", "alGetSourcedvDirectSOFT", "alSourcei64SOFT",
            "alSourcei64DirectSOFT", "alSource3i64SOFT", "alSource3i64DirectSOFT", "alSourcei64vSOFT", "alSourcei64vDirectSOFT", "alGetSourcei64SOFT",
            "alGetSourcei64DirectSOFT", "alGetSource3i64SOFT", "alGetSource3i64DirectSOFT", "alGetSourcei64vSOFT", "alGetSourcei64vDirectSOFT"
        ) || reportMissing("AL", "AL_SOFT_source_latency");
    }

    private static boolean check_SOFT_source_resampler(FunctionProvider provider, PointerBuffer caps, Set<String> ext) {
        if (!ext.contains("AL_SOFT_source_resampler")) {
            return false;
        }

        return checkFunctions(provider, caps, new int[] {
            283, 284
        },
            "alGetStringiSOFT", "alGetStringiDirectSOFT"
        ) || reportMissing("AL", "AL_SOFT_source_resampler");
    }

    private static boolean check_SOFT_source_start_delay(FunctionProvider provider, PointerBuffer caps, Set<String> ext) {
        if (!ext.contains("AL_SOFT_source_start_delay")) {
            return false;
        }

        return checkFunctions(provider, caps, new int[] {
            285, 286, 287, 288
        },
            "alSourcePlayAtTimeSOFT", "alSourcePlayAtTimeDirectSOFT", "alSourcePlayAtTimevSOFT", "alSourcePlayAtTimevDirectSOFT"
        ) || reportMissing("AL", "AL_SOFT_source_start_delay");
    }

}
