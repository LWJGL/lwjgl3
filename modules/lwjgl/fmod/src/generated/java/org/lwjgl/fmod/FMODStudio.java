/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.fmod;

import org.jspecify.annotations.*;

import java.lang.invoke.*;
import java.nio.*;

import org.lwjgl.*;
import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.APIUtil.*;
import static org.lwjgl.system.Checks.*;
import static org.lwjgl.system.MemoryStack.*;
import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

public class FMODStudio {

    static final class LazyInit {
        static final FFMConfig BINDER_CONFIG = ffmConfigBuilder(MethodHandles.lookup()).build();
    }

    static {
        // Make sure fmod is loaded first, fmodstudio depends on it.
        FMOD.getLibrary();
    }

    private static final SharedLibrary FMODSTUDIO = Library.loadNative(FMODStudio.class, "org.lwjgl.fmod", Configuration.FMOD_STUDIO_LIBRARY_NAME, "fmodstudio");

    static final FFMConfig LIBRARY_CONFIG = apiGetFFMConfig(FMODSTUDIO, LazyInit.BINDER_CONFIG);

    public static final Binding $ = ffmGenerate(Binding.class, LIBRARY_CONFIG);

    @FFMPrefix("FMOD_Studio_")
    public interface Binding {
        int ParseID(@FFMPointer long idstring, @FFMPointer long id);
        int System_Create(@FFMPointer long system, @FFMUnsigned int headerversion);
        int System_IsValid(@FFMPointer long system);
        int System_SetAdvancedSettings(@FFMPointer long system, @FFMPointer long settings);
        int System_GetAdvancedSettings(@FFMPointer long system, @FFMPointer long settings);
        int System_Initialize(@FFMPointer long system, int maxchannels, @FFMUnsigned int studioflags, @FFMUnsigned int flags, @FFMNullable @FFMPointer long extradriverdata);
        int System_Release(@FFMPointer long system);
        int System_Update(@FFMPointer long system);
        int System_GetCoreSystem(@FFMPointer long system, @FFMPointer long coresystem);
        int System_GetEvent(@FFMPointer long system, @FFMPointer long pathOrID, @FFMPointer long event);
        int System_GetBus(@FFMPointer long system, @FFMPointer long pathOrID, @FFMPointer long bus);
        int System_GetVCA(@FFMPointer long system, @FFMPointer long pathOrID, @FFMPointer long vca);
        int System_GetBank(@FFMPointer long system, @FFMPointer long pathOrID, @FFMPointer long bank);
        int System_GetEventByID(@FFMPointer long system, @FFMPointer long id, @FFMPointer long event);
        int System_GetBusByID(@FFMPointer long system, @FFMPointer long id, @FFMPointer long bus);
        int System_GetVCAByID(@FFMPointer long system, @FFMPointer long id, @FFMPointer long vca);
        int System_GetBankByID(@FFMPointer long system, @FFMPointer long id, @FFMPointer long bank);
        int System_GetSoundInfo(@FFMPointer long system, @FFMPointer long key, @FFMPointer long info);
        int System_GetParameterDescriptionByName(@FFMPointer long system, @FFMPointer long name, @FFMPointer long parameter);
        int System_GetParameterDescriptionByID(@FFMPointer long system, @FFMByValue FMOD_STUDIO_PARAMETER_ID.FFM id, @FFMPointer long parameter);
        int System_GetParameterLabelByName(@FFMPointer long system, @FFMPointer long name, int labelindex, @FFMNullable @FFMPointer long label, int size, @FFMNullable @FFMPointer long retrieved);
        int System_GetParameterLabelByID(@FFMPointer long system, @FFMByValue FMOD_STUDIO_PARAMETER_ID.FFM id, int labelindex, @FFMNullable @FFMPointer long label, int size, @FFMNullable @FFMPointer long retrieved);
        int System_GetParameterByID(@FFMPointer long system, @FFMByValue FMOD_STUDIO_PARAMETER_ID.FFM id, @FFMNullable @FFMPointer long value, @FFMNullable @FFMPointer long finalvalue);
        int System_SetParameterByID(@FFMPointer long system, @FFMByValue FMOD_STUDIO_PARAMETER_ID.FFM id, float value, int ignoreseekspeed);
        int System_SetParameterByIDWithLabel(@FFMPointer long system, @FFMByValue FMOD_STUDIO_PARAMETER_ID.FFM id, @FFMPointer long label, int ignoreseekspeed);
        int System_SetParametersByIDs(@FFMPointer long system, @FFMPointer long ids, @FFMPointer long values, int count, int ignoreseekspeed);
        int System_GetParameterByName(@FFMPointer long system, @FFMPointer long name, @FFMNullable @FFMPointer long value, @FFMNullable @FFMPointer long finalvalue);
        int System_SetParameterByName(@FFMPointer long system, @FFMPointer long name, float value, int ignoreseekspeed);
        int System_SetParameterByNameWithLabel(@FFMPointer long system, @FFMPointer long name, @FFMPointer long label, int ignoreseekspeed);
        int System_LookupID(@FFMPointer long system, @FFMPointer long path, @FFMPointer long id);
        int System_LookupPath(@FFMPointer long system, @FFMPointer long id, @FFMNullable @FFMPointer long path, int size, @FFMNullable @FFMPointer long retrieved);
        int System_GetNumListeners(@FFMPointer long system, @FFMPointer long numlisteners);
        int System_SetNumListeners(@FFMPointer long system, int numlisteners);
        int System_GetListenerAttributes(@FFMPointer long system, int index, @FFMPointer long attributes, @FFMNullable @FFMPointer long attenuationposition);
        int System_SetListenerAttributes(@FFMPointer long system, int index, @FFMPointer long attributes, @FFMNullable @FFMPointer long attenuationposition);
        int System_GetListenerWeight(@FFMPointer long system, int index, @FFMPointer long weight);
        int System_SetListenerWeight(@FFMPointer long system, int index, float weight);
        int System_LoadBankFile(@FFMPointer long system, @FFMPointer long filename, @FFMUnsigned int flags, @FFMPointer long bank);
        int System_LoadBankMemory(@FFMPointer long system, @FFMPointer long buffer, int length, @FFMUnsigned int mode, @FFMUnsigned int flags, @FFMPointer long bank);
        int System_LoadBankCustom(@FFMPointer long system, @FFMPointer long info, @FFMUnsigned int flags, @FFMPointer long bank);
        int System_RegisterPlugin(@FFMPointer long system, @FFMPointer long description);
        int System_UnregisterPlugin(@FFMPointer long system, @FFMPointer long name);
        int System_UnloadAll(@FFMPointer long system);
        int System_FlushCommands(@FFMPointer long system);
        int System_FlushSampleLoading(@FFMPointer long system);
        int System_StartCommandCapture(@FFMPointer long system, @FFMPointer long filename, @FFMUnsigned int flags);
        int System_StopCommandCapture(@FFMPointer long system);
        int System_LoadCommandReplay(@FFMPointer long system, @FFMPointer long filename, @FFMUnsigned int flags, @FFMPointer long replay);
        int System_GetBankCount(@FFMPointer long system, @FFMPointer long count);
        int System_GetBankList(@FFMPointer long system, @FFMPointer long array, int capacity, @FFMNullable @FFMPointer long count);
        int System_GetParameterDescriptionCount(@FFMPointer long system, @FFMPointer long count);
        int System_GetParameterDescriptionList(@FFMPointer long system, @FFMPointer long array, int capacity, @FFMNullable @FFMPointer long count);
        int System_GetCPUUsage(@FFMPointer long system, @FFMNullable @FFMPointer long usage, @FFMNullable @FFMPointer long usage_core);
        int System_GetBufferUsage(@FFMPointer long system, @FFMPointer long usage);
        int System_ResetBufferUsage(@FFMPointer long system);
        int System_SetCallback(@FFMPointer long system, @FFMNullable @FFMPointer long callback, @FFMUnsigned int callbackmask);
        int System_SetUserData(@FFMPointer long system, @FFMNullable @FFMPointer long userdata);
        int System_GetUserData(@FFMPointer long system, @FFMPointer long userdata);
        int System_GetMemoryUsage(@FFMPointer long system, @FFMPointer long memoryusage);
        int EventDescription_IsValid(@FFMPointer long eventdescription);
        int EventDescription_GetID(@FFMPointer long eventdescription, @FFMPointer long id);
        int EventDescription_GetPath(@FFMPointer long eventdescription, @FFMNullable @FFMPointer long path, int size, @FFMNullable @FFMPointer long retrieved);
        int EventDescription_GetParameterDescriptionCount(@FFMPointer long eventdescription, @FFMPointer long count);
        int EventDescription_GetParameterDescriptionByIndex(@FFMPointer long eventdescription, int index, @FFMPointer long parameter);
        int EventDescription_GetParameterDescriptionByName(@FFMPointer long eventdescription, @FFMPointer long name, @FFMPointer long parameter);
        int EventDescription_GetParameterDescriptionByID(@FFMPointer long eventdescription, @FFMByValue FMOD_STUDIO_PARAMETER_ID.FFM id, @FFMPointer long parameter);
        int EventDescription_GetParameterLabelByIndex(@FFMPointer long eventdescription, int index, int labelindex, @FFMNullable @FFMPointer long label, int size, @FFMNullable @FFMPointer long retrieved);
        int EventDescription_GetParameterLabelByName(@FFMPointer long eventdescription, @FFMPointer long name, int labelindex, @FFMNullable @FFMPointer long label, int size, @FFMNullable @FFMPointer long retrieved);
        int EventDescription_GetParameterLabelByID(@FFMPointer long eventdescription, @FFMByValue FMOD_STUDIO_PARAMETER_ID.FFM id, int labelindex, @FFMNullable @FFMPointer long label, int size, @FFMNullable @FFMPointer long retrieved);
        int EventDescription_GetUserPropertyCount(@FFMPointer long eventdescription, @FFMPointer long count);
        int EventDescription_GetUserPropertyByIndex(@FFMPointer long eventdescription, int index, @FFMPointer long property);
        int EventDescription_GetUserProperty(@FFMPointer long eventdescription, @FFMPointer long name, @FFMPointer long property);
        int EventDescription_GetLength(@FFMPointer long eventdescription, @FFMPointer long length);
        int EventDescription_GetMinMaxDistance(@FFMPointer long eventdescription, @FFMNullable @FFMPointer long min, @FFMNullable @FFMPointer long max);
        int EventDescription_GetSoundSize(@FFMPointer long eventdescription, @FFMPointer long size);
        int EventDescription_IsSnapshot(@FFMPointer long eventdescription, @FFMPointer long snapshot);
        int EventDescription_IsOneshot(@FFMPointer long eventdescription, @FFMPointer long oneshot);
        int EventDescription_IsStream(@FFMPointer long eventdescription, @FFMPointer long isStream);
        int EventDescription_Is3D(@FFMPointer long eventdescription, @FFMPointer long is3D);
        int EventDescription_IsDopplerEnabled(@FFMPointer long eventdescription, @FFMPointer long doppler);
        int EventDescription_HasSustainPoint(@FFMPointer long eventdescription, @FFMPointer long sustainPoint);
        int EventDescription_CreateInstance(@FFMPointer long eventdescription, @FFMPointer long instance);
        int EventDescription_GetInstanceCount(@FFMPointer long eventdescription, @FFMPointer long count);
        int EventDescription_GetInstanceList(@FFMPointer long eventdescription, @FFMPointer long array, int capacity, @FFMNullable @FFMPointer long count);
        int EventDescription_LoadSampleData(@FFMPointer long eventdescription);
        int EventDescription_UnloadSampleData(@FFMPointer long eventdescription);
        int EventDescription_GetSampleLoadingState(@FFMPointer long eventdescription, @FFMPointer long state);
        int EventDescription_ReleaseAllInstances(@FFMPointer long eventdescription);
        int EventDescription_SetCallback(@FFMPointer long eventdescription, @FFMNullable @FFMPointer long callback, @FFMUnsigned int callbackmask);
        int EventDescription_GetUserData(@FFMPointer long eventdescription, @FFMPointer long userdata);
        int EventDescription_SetUserData(@FFMPointer long eventdescription, @FFMNullable @FFMPointer long userdata);
        int EventInstance_IsValid(@FFMPointer long eventinstance);
        int EventInstance_GetDescription(@FFMPointer long eventinstance, @FFMPointer long description);
        int EventInstance_GetSystem(@FFMPointer long eventinstance, @FFMPointer long system);
        int EventInstance_GetVolume(@FFMPointer long eventinstance, @FFMNullable @FFMPointer long volume, @FFMNullable @FFMPointer long finalvolume);
        int EventInstance_SetVolume(@FFMPointer long eventinstance, float volume);
        int EventInstance_GetPitch(@FFMPointer long eventinstance, @FFMNullable @FFMPointer long pitch, @FFMNullable @FFMPointer long finalpitch);
        int EventInstance_SetPitch(@FFMPointer long eventinstance, float pitch);
        int EventInstance_Get3DAttributes(@FFMPointer long eventinstance, @FFMPointer long attributes);
        int EventInstance_Set3DAttributes(@FFMPointer long eventinstance, @FFMPointer long attributes);
        int EventInstance_GetListenerMask(@FFMPointer long eventinstance, @FFMPointer long mask);
        int EventInstance_SetListenerMask(@FFMPointer long eventinstance, @FFMUnsigned int mask);
        int EventInstance_GetProperty(@FFMPointer long eventinstance, @FFMUnsigned int index, @FFMPointer long value);
        int EventInstance_SetProperty(@FFMPointer long eventinstance, @FFMUnsigned int index, float value);
        int EventInstance_GetReverbLevel(@FFMPointer long eventinstance, int index, @FFMPointer long level);
        int EventInstance_SetReverbLevel(@FFMPointer long eventinstance, int index, float level);
        int EventInstance_GetPaused(@FFMPointer long eventinstance, @FFMPointer long paused);
        int EventInstance_SetPaused(@FFMPointer long eventinstance, int paused);
        int EventInstance_Start(@FFMPointer long eventinstance);
        int EventInstance_Stop(@FFMPointer long eventinstance, @FFMUnsigned int mode);
        int EventInstance_GetTimelinePosition(@FFMPointer long eventinstance, @FFMPointer long position);
        int EventInstance_SetTimelinePosition(@FFMPointer long eventinstance, int position);
        int EventInstance_GetPlaybackState(@FFMPointer long eventinstance, @FFMPointer long state);
        int EventInstance_GetChannelGroup(@FFMPointer long eventinstance, @FFMPointer long group);
        int EventInstance_GetMinMaxDistance(@FFMPointer long eventinstance, @FFMNullable @FFMPointer long min, @FFMNullable @FFMPointer long max);
        int EventInstance_Release(@FFMPointer long eventinstance);
        int EventInstance_IsVirtual(@FFMPointer long eventinstance, @FFMPointer long virtualstate);
        int EventInstance_GetParameterByName(@FFMPointer long eventinstance, @FFMPointer long name, @FFMNullable @FFMPointer long value, @FFMNullable @FFMPointer long finalvalue);
        int EventInstance_SetParameterByName(@FFMPointer long eventinstance, @FFMPointer long name, float value, int ignoreseekspeed);
        int EventInstance_SetParameterByNameWithLabel(@FFMPointer long eventinstance, @FFMPointer long name, @FFMPointer long label, int ignoreseekspeed);
        int EventInstance_GetParameterByID(@FFMPointer long eventinstance, @FFMByValue FMOD_STUDIO_PARAMETER_ID.FFM id, @FFMNullable @FFMPointer long value, @FFMNullable @FFMPointer long finalvalue);
        int EventInstance_SetParameterByID(@FFMPointer long eventinstance, @FFMByValue FMOD_STUDIO_PARAMETER_ID.FFM id, float value, int ignoreseekspeed);
        int EventInstance_SetParameterByIDWithLabel(@FFMPointer long eventinstance, @FFMByValue FMOD_STUDIO_PARAMETER_ID.FFM id, @FFMPointer long label, int ignoreseekspeed);
        int EventInstance_SetParametersByIDs(@FFMPointer long eventinstance, @FFMPointer long ids, @FFMPointer long values, int count, int ignoreseekspeed);
        int EventInstance_KeyOff(@FFMPointer long eventinstance);
        int EventInstance_SetCallback(@FFMPointer long eventinstance, @FFMNullable @FFMPointer long callback, @FFMUnsigned int callbackmask);
        int EventInstance_GetUserData(@FFMPointer long eventinstance, @FFMPointer long userdata);
        int EventInstance_SetUserData(@FFMPointer long eventinstance, @FFMNullable @FFMPointer long userdata);
        int EventInstance_GetCPUUsage(@FFMPointer long eventinstance, @FFMNullable @FFMPointer long exclusive, @FFMNullable @FFMPointer long inclusive);
        int EventInstance_GetMemoryUsage(@FFMPointer long eventinstance, @FFMPointer long memoryusage);
        int Bus_IsValid(@FFMPointer long bus);
        int Bus_GetID(@FFMPointer long bus, @FFMPointer long id);
        int Bus_GetPath(@FFMPointer long bus, @FFMNullable @FFMPointer long path, int size, @FFMNullable @FFMPointer long retrieved);
        int Bus_GetVolume(@FFMPointer long bus, @FFMNullable @FFMPointer long volume, @FFMNullable @FFMPointer long finalvolume);
        int Bus_SetVolume(@FFMPointer long bus, float volume);
        int Bus_GetPaused(@FFMPointer long bus, @FFMPointer long paused);
        int Bus_SetPaused(@FFMPointer long bus, int paused);
        int Bus_GetMute(@FFMPointer long bus, @FFMPointer long mute);
        int Bus_SetMute(@FFMPointer long bus, int mute);
        int Bus_StopAllEvents(@FFMPointer long bus, @FFMUnsigned int mode);
        int Bus_GetPortIndex(@FFMPointer long bus, @FFMPointer long index);
        int Bus_SetPortIndex(@FFMPointer long bus, long index);
        int Bus_LockChannelGroup(@FFMPointer long bus);
        int Bus_UnlockChannelGroup(@FFMPointer long bus);
        int Bus_GetChannelGroup(@FFMPointer long bus, @FFMPointer long group);
        int Bus_GetCPUUsage(@FFMPointer long bus, @FFMNullable @FFMPointer long exclusive, @FFMNullable @FFMPointer long inclusive);
        int Bus_GetMemoryUsage(@FFMPointer long bus, @FFMPointer long memoryusage);
        int VCA_IsValid(@FFMPointer long vca);
        int VCA_GetID(@FFMPointer long vca, @FFMPointer long id);
        int VCA_GetPath(@FFMPointer long vca, @FFMNullable @FFMPointer long path, int size, @FFMNullable @FFMPointer long retrieved);
        int VCA_GetVolume(@FFMPointer long vca, @FFMNullable @FFMPointer long volume, @FFMNullable @FFMPointer long finalvolume);
        int VCA_SetVolume(@FFMPointer long vca, float volume);
        int Bank_IsValid(@FFMPointer long bank);
        int Bank_GetID(@FFMPointer long bank, @FFMPointer long id);
        int Bank_GetPath(@FFMPointer long bank, @FFMNullable @FFMPointer long path, int size, @FFMNullable @FFMPointer long retrieved);
        int Bank_Unload(@FFMPointer long bank);
        int Bank_LoadSampleData(@FFMPointer long bank);
        int Bank_UnloadSampleData(@FFMPointer long bank);
        int Bank_GetLoadingState(@FFMPointer long bank, @FFMPointer long state);
        int Bank_GetSampleLoadingState(@FFMPointer long bank, @FFMPointer long state);
        int Bank_GetStringCount(@FFMPointer long bank, @FFMPointer long count);
        int Bank_GetStringInfo(@FFMPointer long bank, int index, @FFMNullable @FFMPointer long id, @FFMNullable @FFMPointer long path, int size, @FFMNullable @FFMPointer long retrieved);
        int Bank_GetEventCount(@FFMPointer long bank, @FFMPointer long count);
        int Bank_GetEventList(@FFMPointer long bank, @FFMPointer long array, int capacity, @FFMNullable @FFMPointer long count);
        int Bank_GetBusCount(@FFMPointer long bank, @FFMPointer long count);
        int Bank_GetBusList(@FFMPointer long bank, @FFMPointer long array, int capacity, @FFMNullable @FFMPointer long count);
        int Bank_GetVCACount(@FFMPointer long bank, @FFMPointer long count);
        int Bank_GetVCAList(@FFMPointer long bank, @FFMPointer long array, int capacity, @FFMPointer long count);
        int Bank_GetUserData(@FFMPointer long bank, @FFMPointer long userdata);
        int Bank_SetUserData(@FFMPointer long bank, @FFMNullable @FFMPointer long userdata);
        int CommandReplay_IsValid(@FFMPointer long replay);
        int CommandReplay_GetSystem(@FFMPointer long replay, @FFMPointer long system);
        int CommandReplay_GetLength(@FFMPointer long replay, @FFMPointer long length);
        int CommandReplay_GetCommandCount(@FFMPointer long replay, @FFMPointer long count);
        int CommandReplay_GetCommandInfo(@FFMPointer long replay, int commandindex, @FFMPointer long info);
        int CommandReplay_GetCommandString(@FFMPointer long replay, int commandindex, @FFMPointer long buffer, int length);
        int CommandReplay_GetCommandAtTime(@FFMPointer long replay, float time, @FFMPointer long commandindex);
        int CommandReplay_SetBankPath(@FFMPointer long replay, @FFMPointer long bankPath);
        int CommandReplay_Start(@FFMPointer long replay);
        int CommandReplay_Stop(@FFMPointer long replay);
        int CommandReplay_SeekToTime(@FFMPointer long replay, float time);
        int CommandReplay_SeekToCommand(@FFMPointer long replay, int commandindex);
        int CommandReplay_GetPaused(@FFMPointer long replay, @FFMPointer long paused);
        int CommandReplay_SetPaused(@FFMPointer long replay, int paused);
        int CommandReplay_GetPlaybackState(@FFMPointer long replay, @FFMPointer long state);
        int CommandReplay_GetCurrentCommand(@FFMPointer long replay, @FFMNullable @FFMPointer long commandindex, @FFMNullable @FFMPointer long currenttime);
        int CommandReplay_Release(@FFMPointer long replay);
        int CommandReplay_SetFrameCallback(@FFMPointer long replay, @FFMNullable @FFMPointer long callback);
        int CommandReplay_SetLoadBankCallback(@FFMPointer long replay, @FFMNullable @FFMPointer long callback);
        int CommandReplay_SetCreateInstanceCallback(@FFMPointer long replay, @FFMNullable @FFMPointer long callback);
        int CommandReplay_GetUserData(@FFMPointer long replay, @FFMPointer long userdata);
        int CommandReplay_SetUserData(@FFMPointer long replay, @FFMNullable @FFMPointer long userdata);
    }

    /** Returns the FMODSTUDIO {@link SharedLibrary}. */
    public static SharedLibrary getLibrary() {
        return FMODSTUDIO;
    }

    public static final int FMOD_STUDIO_LOAD_MEMORY_ALIGNMENT = 32;

    public static final int
        FMOD_STUDIO_INIT_NORMAL                = 0x0,
        FMOD_STUDIO_INIT_LIVEUPDATE            = 0x1,
        FMOD_STUDIO_INIT_ALLOW_MISSING_PLUGINS = 0x2,
        FMOD_STUDIO_INIT_SYNCHRONOUS_UPDATE    = 0x4,
        FMOD_STUDIO_INIT_DEFERRED_CALLBACKS    = 0x8,
        FMOD_STUDIO_INIT_LOAD_FROM_UPDATE      = 0x10,
        FMOD_STUDIO_INIT_MEMORY_TRACKING       = 0x20;

    public static final int
        FMOD_STUDIO_PARAMETER_READONLY  = 0x1,
        FMOD_STUDIO_PARAMETER_AUTOMATIC = 0x2,
        FMOD_STUDIO_PARAMETER_GLOBAL    = 0x4,
        FMOD_STUDIO_PARAMETER_DISCRETE  = 0x8,
        FMOD_STUDIO_PARAMETER_LABELED   = 0x10;

    public static final int
        FMOD_STUDIO_SYSTEM_CALLBACK_PREUPDATE               = 0x1,
        FMOD_STUDIO_SYSTEM_CALLBACK_POSTUPDATE              = 0x2,
        FMOD_STUDIO_SYSTEM_CALLBACK_BANK_UNLOAD             = 0x4,
        FMOD_STUDIO_SYSTEM_CALLBACK_LIVEUPDATE_CONNECTED    = 0x8,
        FMOD_STUDIO_SYSTEM_CALLBACK_LIVEUPDATE_DISCONNECTED = 0x10,
        FMOD_STUDIO_SYSTEM_CALLBACK_ALL                     = 0xFFFFFFFF;

    public static final int
        FMOD_STUDIO_EVENT_CALLBACK_CREATED                  = 0x1,
        FMOD_STUDIO_EVENT_CALLBACK_DESTROYED                = 0x2,
        FMOD_STUDIO_EVENT_CALLBACK_STARTING                 = 0x4,
        FMOD_STUDIO_EVENT_CALLBACK_STARTED                  = 0x8,
        FMOD_STUDIO_EVENT_CALLBACK_RESTARTED                = 0x10,
        FMOD_STUDIO_EVENT_CALLBACK_STOPPED                  = 0x20,
        FMOD_STUDIO_EVENT_CALLBACK_START_FAILED             = 0x40,
        FMOD_STUDIO_EVENT_CALLBACK_CREATE_PROGRAMMER_SOUND  = 0x80,
        FMOD_STUDIO_EVENT_CALLBACK_DESTROY_PROGRAMMER_SOUND = 0x100,
        FMOD_STUDIO_EVENT_CALLBACK_PLUGIN_CREATED           = 0x200,
        FMOD_STUDIO_EVENT_CALLBACK_PLUGIN_DESTROYED         = 0x400,
        FMOD_STUDIO_EVENT_CALLBACK_TIMELINE_MARKER          = 0x800,
        FMOD_STUDIO_EVENT_CALLBACK_TIMELINE_BEAT            = 0x1000,
        FMOD_STUDIO_EVENT_CALLBACK_SOUND_PLAYED             = 0x2000,
        FMOD_STUDIO_EVENT_CALLBACK_SOUND_STOPPED            = 0x4000,
        FMOD_STUDIO_EVENT_CALLBACK_REAL_TO_VIRTUAL          = 0x8000,
        FMOD_STUDIO_EVENT_CALLBACK_VIRTUAL_TO_REAL          = 0x10000,
        FMOD_STUDIO_EVENT_CALLBACK_START_EVENT_COMMAND      = 0x20000,
        FMOD_STUDIO_EVENT_CALLBACK_NESTED_TIMELINE_BEAT     = 0x40000,
        FMOD_STUDIO_EVENT_CALLBACK_ALL                      = 0xFFFFFFFF;

    public static final int
        FMOD_STUDIO_LOAD_BANK_NORMAL             = 0x0,
        FMOD_STUDIO_LOAD_BANK_NONBLOCKING        = 0x1,
        FMOD_STUDIO_LOAD_BANK_DECOMPRESS_SAMPLES = 0x2,
        FMOD_STUDIO_LOAD_BANK_UNENCRYPTED        = 0x4;

    public static final int
        FMOD_STUDIO_COMMANDCAPTURE_NORMAL             = 0x0,
        FMOD_STUDIO_COMMANDCAPTURE_FILEFLUSH          = 0x1,
        FMOD_STUDIO_COMMANDCAPTURE_SKIP_INITIAL_STATE = 0x2;

    public static final int
        FMOD_STUDIO_COMMANDREPLAY_NORMAL         = 0x0,
        FMOD_STUDIO_COMMANDREPLAY_SKIP_CLEANUP   = 0x1,
        FMOD_STUDIO_COMMANDREPLAY_FAST_FORWARD   = 0x2,
        FMOD_STUDIO_COMMANDREPLAY_SKIP_BANK_LOAD = 0x4;

    public static final int
        FMOD_STUDIO_LOADING_STATE_UNLOADING = 0,
        FMOD_STUDIO_LOADING_STATE_UNLOADED  = 1,
        FMOD_STUDIO_LOADING_STATE_LOADING   = 2,
        FMOD_STUDIO_LOADING_STATE_LOADED    = 3,
        FMOD_STUDIO_LOADING_STATE_ERROR     = 4;

    public static final int
        FMOD_STUDIO_LOAD_MEMORY       = 0,
        FMOD_STUDIO_LOAD_MEMORY_POINT = 1;

    public static final int
        FMOD_STUDIO_PARAMETER_GAME_CONTROLLED                = 0,
        FMOD_STUDIO_PARAMETER_AUTOMATIC_DISTANCE             = 1,
        FMOD_STUDIO_PARAMETER_AUTOMATIC_EVENT_CONE_ANGLE     = 2,
        FMOD_STUDIO_PARAMETER_AUTOMATIC_EVENT_ORIENTATION    = 3,
        FMOD_STUDIO_PARAMETER_AUTOMATIC_DIRECTION            = 4,
        FMOD_STUDIO_PARAMETER_AUTOMATIC_ELEVATION            = 5,
        FMOD_STUDIO_PARAMETER_AUTOMATIC_LISTENER_ORIENTATION = 6,
        FMOD_STUDIO_PARAMETER_AUTOMATIC_SPEED                = 7,
        FMOD_STUDIO_PARAMETER_AUTOMATIC_SPEED_ABSOLUTE       = 8,
        FMOD_STUDIO_PARAMETER_AUTOMATIC_DISTANCE_NORMALIZED  = 9,
        FMOD_STUDIO_PARAMETER_MAX                            = 10;

    public static final int
        FMOD_STUDIO_USER_PROPERTY_TYPE_INTEGER = 0,
        FMOD_STUDIO_USER_PROPERTY_TYPE_BOOLEAN = 1,
        FMOD_STUDIO_USER_PROPERTY_TYPE_FLOAT   = 2,
        FMOD_STUDIO_USER_PROPERTY_TYPE_STRING  = 3;

    public static final int
        FMOD_STUDIO_EVENT_PROPERTY_CHANNELPRIORITY    = 0,
        FMOD_STUDIO_EVENT_PROPERTY_SCHEDULE_DELAY     = 1,
        FMOD_STUDIO_EVENT_PROPERTY_SCHEDULE_LOOKAHEAD = 2,
        FMOD_STUDIO_EVENT_PROPERTY_MINIMUM_DISTANCE   = 3,
        FMOD_STUDIO_EVENT_PROPERTY_MAXIMUM_DISTANCE   = 4,
        FMOD_STUDIO_EVENT_PROPERTY_COOLDOWN           = 5,
        FMOD_STUDIO_EVENT_PROPERTY_MAX                = 6;

    public static final int
        FMOD_STUDIO_PLAYBACK_PLAYING    = 0,
        FMOD_STUDIO_PLAYBACK_SUSTAINING = 1,
        FMOD_STUDIO_PLAYBACK_STOPPED    = 2,
        FMOD_STUDIO_PLAYBACK_STARTING   = 3,
        FMOD_STUDIO_PLAYBACK_STOPPING   = 4;

    public static final int
        FMOD_STUDIO_STOP_ALLOWFADEOUT = 0,
        FMOD_STUDIO_STOP_IMMEDIATE    = 1;

    public static final int
        FMOD_STUDIO_INSTANCETYPE_NONE              = 0,
        FMOD_STUDIO_INSTANCETYPE_SYSTEM            = 1,
        FMOD_STUDIO_INSTANCETYPE_EVENTDESCRIPTION  = 2,
        FMOD_STUDIO_INSTANCETYPE_EVENTINSTANCE     = 3,
        FMOD_STUDIO_INSTANCETYPE_PARAMETERINSTANCE = 4,
        FMOD_STUDIO_INSTANCETYPE_BUS               = 5,
        FMOD_STUDIO_INSTANCETYPE_VCA               = 6,
        FMOD_STUDIO_INSTANCETYPE_BANK              = 7,
        FMOD_STUDIO_INSTANCETYPE_COMMANDREPLAY     = 8;

    protected FMODStudio() {
        throw new UnsupportedOperationException();
    }

    // --- [ FMOD_Studio_ParseID ] ---

    /** {@code FMOD_RESULT FMOD_Studio_ParseID(char const * idstring, FMOD_GUID * id)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Studio_ParseID(@NativeType("char const *") ByteBuffer idstring, @NativeType("FMOD_GUID *") FMOD_GUID id) {
        if (CHECKS) {
            checkNT1(idstring);
        }
        return $.ParseID(memAddress(idstring), id.address());
    }

    /** {@code FMOD_RESULT FMOD_Studio_ParseID(char const * idstring, FMOD_GUID * id)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Studio_ParseID(@NativeType("char const *") CharSequence idstring, @NativeType("FMOD_GUID *") FMOD_GUID id) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(idstring, true);
            var idstringEncoded = stack.getPointerAddress();
            return $.ParseID(idstringEncoded, id.address());
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ FMOD_Studio_System_Create ] ---

    /** {@code FMOD_RESULT FMOD_Studio_System_Create(FMOD_STUDIO_SYSTEM ** system, unsigned int headerversion)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Studio_System_Create(@NativeType("FMOD_STUDIO_SYSTEM **") PointerBuffer system, @NativeType("unsigned int") int headerversion) {
        if (CHECKS) {
            check(system, 1);
        }
        return $.System_Create(memAddress(system), headerversion);
    }

    // --- [ FMOD_Studio_System_IsValid ] ---

    /** {@code FMOD_BOOL FMOD_Studio_System_IsValid(FMOD_STUDIO_SYSTEM * system)} */
    public static @NativeType("FMOD_BOOL") int FMOD_Studio_System_IsValid(@NativeType("FMOD_STUDIO_SYSTEM *") long system) {
        return $.System_IsValid(system);
    }

    // --- [ FMOD_Studio_System_SetAdvancedSettings ] ---

    /** {@code FMOD_RESULT FMOD_Studio_System_SetAdvancedSettings(FMOD_STUDIO_SYSTEM * system, FMOD_STUDIO_ADVANCEDSETTINGS * settings)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Studio_System_SetAdvancedSettings(@NativeType("FMOD_STUDIO_SYSTEM *") long system, @NativeType("FMOD_STUDIO_ADVANCEDSETTINGS *") FMOD_STUDIO_ADVANCEDSETTINGS settings) {
        return $.System_SetAdvancedSettings(system, settings.address());
    }

    // --- [ FMOD_Studio_System_GetAdvancedSettings ] ---

    /** {@code FMOD_RESULT FMOD_Studio_System_GetAdvancedSettings(FMOD_STUDIO_SYSTEM * system, FMOD_STUDIO_ADVANCEDSETTINGS * settings)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Studio_System_GetAdvancedSettings(@NativeType("FMOD_STUDIO_SYSTEM *") long system, @NativeType("FMOD_STUDIO_ADVANCEDSETTINGS *") FMOD_STUDIO_ADVANCEDSETTINGS settings) {
        return $.System_GetAdvancedSettings(system, settings.address());
    }

    // --- [ FMOD_Studio_System_Initialize ] ---

    /** {@code FMOD_RESULT FMOD_Studio_System_Initialize(FMOD_STUDIO_SYSTEM * system, int maxchannels, FMOD_STUDIO_INITFLAGS studioflags, FMOD_INITFLAGS flags, void * extradriverdata)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Studio_System_Initialize(@NativeType("FMOD_STUDIO_SYSTEM *") long system, int maxchannels, @NativeType("FMOD_STUDIO_INITFLAGS") int studioflags, @NativeType("FMOD_INITFLAGS") int flags, @NativeType("void *") long extradriverdata) {
        return $.System_Initialize(system, maxchannels, studioflags, flags, extradriverdata);
    }

    // --- [ FMOD_Studio_System_Release ] ---

    /** {@code FMOD_RESULT FMOD_Studio_System_Release(FMOD_STUDIO_SYSTEM * system)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Studio_System_Release(@NativeType("FMOD_STUDIO_SYSTEM *") long system) {
        return $.System_Release(system);
    }

    // --- [ FMOD_Studio_System_Update ] ---

    /** {@code FMOD_RESULT FMOD_Studio_System_Update(FMOD_STUDIO_SYSTEM * system)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Studio_System_Update(@NativeType("FMOD_STUDIO_SYSTEM *") long system) {
        return $.System_Update(system);
    }

    // --- [ FMOD_Studio_System_GetCoreSystem ] ---

    /** {@code FMOD_RESULT FMOD_Studio_System_GetCoreSystem(FMOD_STUDIO_SYSTEM * system, FMOD_SYSTEM ** coresystem)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Studio_System_GetCoreSystem(@NativeType("FMOD_STUDIO_SYSTEM *") long system, @NativeType("FMOD_SYSTEM **") PointerBuffer coresystem) {
        if (CHECKS) {
            check(coresystem, 1);
        }
        return $.System_GetCoreSystem(system, memAddress(coresystem));
    }

    // --- [ FMOD_Studio_System_GetEvent ] ---

    /** {@code FMOD_RESULT FMOD_Studio_System_GetEvent(FMOD_STUDIO_SYSTEM * system, char const * pathOrID, FMOD_STUDIO_EVENTDESCRIPTION ** event)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Studio_System_GetEvent(@NativeType("FMOD_STUDIO_SYSTEM *") long system, @NativeType("char const *") ByteBuffer pathOrID, @NativeType("FMOD_STUDIO_EVENTDESCRIPTION **") PointerBuffer event) {
        if (CHECKS) {
            checkNT1(pathOrID);
            check(event, 1);
        }
        return $.System_GetEvent(system, memAddress(pathOrID), memAddress(event));
    }

    /** {@code FMOD_RESULT FMOD_Studio_System_GetEvent(FMOD_STUDIO_SYSTEM * system, char const * pathOrID, FMOD_STUDIO_EVENTDESCRIPTION ** event)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Studio_System_GetEvent(@NativeType("FMOD_STUDIO_SYSTEM *") long system, @NativeType("char const *") CharSequence pathOrID, @NativeType("FMOD_STUDIO_EVENTDESCRIPTION **") PointerBuffer event) {
        if (CHECKS) {
            check(event, 1);
        }
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(pathOrID, true);
            var pathOrIDEncoded = stack.getPointerAddress();
            return $.System_GetEvent(system, pathOrIDEncoded, memAddress(event));
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ FMOD_Studio_System_GetBus ] ---

    /** {@code FMOD_RESULT FMOD_Studio_System_GetBus(FMOD_STUDIO_SYSTEM * system, char const * pathOrID, FMOD_STUDIO_BUS ** bus)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Studio_System_GetBus(@NativeType("FMOD_STUDIO_SYSTEM *") long system, @NativeType("char const *") ByteBuffer pathOrID, @NativeType("FMOD_STUDIO_BUS **") PointerBuffer bus) {
        if (CHECKS) {
            checkNT1(pathOrID);
            check(bus, 1);
        }
        return $.System_GetBus(system, memAddress(pathOrID), memAddress(bus));
    }

    /** {@code FMOD_RESULT FMOD_Studio_System_GetBus(FMOD_STUDIO_SYSTEM * system, char const * pathOrID, FMOD_STUDIO_BUS ** bus)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Studio_System_GetBus(@NativeType("FMOD_STUDIO_SYSTEM *") long system, @NativeType("char const *") CharSequence pathOrID, @NativeType("FMOD_STUDIO_BUS **") PointerBuffer bus) {
        if (CHECKS) {
            check(bus, 1);
        }
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(pathOrID, true);
            var pathOrIDEncoded = stack.getPointerAddress();
            return $.System_GetBus(system, pathOrIDEncoded, memAddress(bus));
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ FMOD_Studio_System_GetVCA ] ---

    /** {@code FMOD_RESULT FMOD_Studio_System_GetVCA(FMOD_STUDIO_SYSTEM * system, char const * pathOrID, FMOD_STUDIO_VCA ** vca)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Studio_System_GetVCA(@NativeType("FMOD_STUDIO_SYSTEM *") long system, @NativeType("char const *") ByteBuffer pathOrID, @NativeType("FMOD_STUDIO_VCA **") PointerBuffer vca) {
        if (CHECKS) {
            checkNT1(pathOrID);
            check(vca, 1);
        }
        return $.System_GetVCA(system, memAddress(pathOrID), memAddress(vca));
    }

    /** {@code FMOD_RESULT FMOD_Studio_System_GetVCA(FMOD_STUDIO_SYSTEM * system, char const * pathOrID, FMOD_STUDIO_VCA ** vca)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Studio_System_GetVCA(@NativeType("FMOD_STUDIO_SYSTEM *") long system, @NativeType("char const *") CharSequence pathOrID, @NativeType("FMOD_STUDIO_VCA **") PointerBuffer vca) {
        if (CHECKS) {
            check(vca, 1);
        }
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(pathOrID, true);
            var pathOrIDEncoded = stack.getPointerAddress();
            return $.System_GetVCA(system, pathOrIDEncoded, memAddress(vca));
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ FMOD_Studio_System_GetBank ] ---

    /** {@code FMOD_RESULT FMOD_Studio_System_GetBank(FMOD_STUDIO_SYSTEM * system, char const * pathOrID, FMOD_STUDIO_BANK ** bank)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Studio_System_GetBank(@NativeType("FMOD_STUDIO_SYSTEM *") long system, @NativeType("char const *") ByteBuffer pathOrID, @NativeType("FMOD_STUDIO_BANK **") PointerBuffer bank) {
        if (CHECKS) {
            checkNT1(pathOrID);
            check(bank, 1);
        }
        return $.System_GetBank(system, memAddress(pathOrID), memAddress(bank));
    }

    /** {@code FMOD_RESULT FMOD_Studio_System_GetBank(FMOD_STUDIO_SYSTEM * system, char const * pathOrID, FMOD_STUDIO_BANK ** bank)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Studio_System_GetBank(@NativeType("FMOD_STUDIO_SYSTEM *") long system, @NativeType("char const *") CharSequence pathOrID, @NativeType("FMOD_STUDIO_BANK **") PointerBuffer bank) {
        if (CHECKS) {
            check(bank, 1);
        }
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(pathOrID, true);
            var pathOrIDEncoded = stack.getPointerAddress();
            return $.System_GetBank(system, pathOrIDEncoded, memAddress(bank));
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ FMOD_Studio_System_GetEventByID ] ---

    /** {@code FMOD_RESULT FMOD_Studio_System_GetEventByID(FMOD_STUDIO_SYSTEM * system, FMOD_GUID const * id, FMOD_STUDIO_EVENTDESCRIPTION ** event)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Studio_System_GetEventByID(@NativeType("FMOD_STUDIO_SYSTEM *") long system, @NativeType("FMOD_GUID const *") FMOD_GUID id, @NativeType("FMOD_STUDIO_EVENTDESCRIPTION **") PointerBuffer event) {
        if (CHECKS) {
            check(event, 1);
        }
        return $.System_GetEventByID(system, id.address(), memAddress(event));
    }

    // --- [ FMOD_Studio_System_GetBusByID ] ---

    /** {@code FMOD_RESULT FMOD_Studio_System_GetBusByID(FMOD_STUDIO_SYSTEM * system, FMOD_GUID const * id, FMOD_STUDIO_BUS ** bus)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Studio_System_GetBusByID(@NativeType("FMOD_STUDIO_SYSTEM *") long system, @NativeType("FMOD_GUID const *") FMOD_GUID id, @NativeType("FMOD_STUDIO_BUS **") PointerBuffer bus) {
        if (CHECKS) {
            check(bus, 1);
        }
        return $.System_GetBusByID(system, id.address(), memAddress(bus));
    }

    // --- [ FMOD_Studio_System_GetVCAByID ] ---

    /** {@code FMOD_RESULT FMOD_Studio_System_GetVCAByID(FMOD_STUDIO_SYSTEM * system, FMOD_GUID const * id, FMOD_STUDIO_VCA ** vca)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Studio_System_GetVCAByID(@NativeType("FMOD_STUDIO_SYSTEM *") long system, @NativeType("FMOD_GUID const *") FMOD_GUID id, @NativeType("FMOD_STUDIO_VCA **") PointerBuffer vca) {
        if (CHECKS) {
            check(vca, 1);
        }
        return $.System_GetVCAByID(system, id.address(), memAddress(vca));
    }

    // --- [ FMOD_Studio_System_GetBankByID ] ---

    /** {@code FMOD_RESULT FMOD_Studio_System_GetBankByID(FMOD_STUDIO_SYSTEM * system, FMOD_GUID const * id, FMOD_STUDIO_BANK ** bank)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Studio_System_GetBankByID(@NativeType("FMOD_STUDIO_SYSTEM *") long system, @NativeType("FMOD_GUID const *") FMOD_GUID id, @NativeType("FMOD_STUDIO_BANK **") PointerBuffer bank) {
        if (CHECKS) {
            check(bank, 1);
        }
        return $.System_GetBankByID(system, id.address(), memAddress(bank));
    }

    // --- [ FMOD_Studio_System_GetSoundInfo ] ---

    /** {@code FMOD_RESULT FMOD_Studio_System_GetSoundInfo(FMOD_STUDIO_SYSTEM * system, char const * key, FMOD_STUDIO_SOUND_INFO * info)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Studio_System_GetSoundInfo(@NativeType("FMOD_STUDIO_SYSTEM *") long system, @NativeType("char const *") ByteBuffer key, @NativeType("FMOD_STUDIO_SOUND_INFO *") FMOD_STUDIO_SOUND_INFO info) {
        if (CHECKS) {
            checkNT1(key);
        }
        return $.System_GetSoundInfo(system, memAddress(key), info.address());
    }

    /** {@code FMOD_RESULT FMOD_Studio_System_GetSoundInfo(FMOD_STUDIO_SYSTEM * system, char const * key, FMOD_STUDIO_SOUND_INFO * info)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Studio_System_GetSoundInfo(@NativeType("FMOD_STUDIO_SYSTEM *") long system, @NativeType("char const *") CharSequence key, @NativeType("FMOD_STUDIO_SOUND_INFO *") FMOD_STUDIO_SOUND_INFO info) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(key, true);
            var keyEncoded = stack.getPointerAddress();
            return $.System_GetSoundInfo(system, keyEncoded, info.address());
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ FMOD_Studio_System_GetParameterDescriptionByName ] ---

    /** {@code FMOD_RESULT FMOD_Studio_System_GetParameterDescriptionByName(FMOD_STUDIO_SYSTEM * system, char const * name, FMOD_STUDIO_PARAMETER_DESCRIPTION * parameter)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Studio_System_GetParameterDescriptionByName(@NativeType("FMOD_STUDIO_SYSTEM *") long system, @NativeType("char const *") ByteBuffer name, @NativeType("FMOD_STUDIO_PARAMETER_DESCRIPTION *") FMOD_STUDIO_PARAMETER_DESCRIPTION parameter) {
        if (CHECKS) {
            checkNT1(name);
        }
        return $.System_GetParameterDescriptionByName(system, memAddress(name), parameter.address());
    }

    /** {@code FMOD_RESULT FMOD_Studio_System_GetParameterDescriptionByName(FMOD_STUDIO_SYSTEM * system, char const * name, FMOD_STUDIO_PARAMETER_DESCRIPTION * parameter)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Studio_System_GetParameterDescriptionByName(@NativeType("FMOD_STUDIO_SYSTEM *") long system, @NativeType("char const *") CharSequence name, @NativeType("FMOD_STUDIO_PARAMETER_DESCRIPTION *") FMOD_STUDIO_PARAMETER_DESCRIPTION parameter) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(name, true);
            var nameEncoded = stack.getPointerAddress();
            return $.System_GetParameterDescriptionByName(system, nameEncoded, parameter.address());
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ FMOD_Studio_System_GetParameterDescriptionByID ] ---

    /** {@code FMOD_RESULT FMOD_Studio_System_GetParameterDescriptionByID(FMOD_STUDIO_SYSTEM * system, FMOD_STUDIO_PARAMETER_ID id, FMOD_STUDIO_PARAMETER_DESCRIPTION * parameter)} */
    public static int nFMOD_Studio_System_GetParameterDescriptionByID(long system, long id, long parameter) {
        return $.System_GetParameterDescriptionByID(system, FMOD_STUDIO_PARAMETER_ID.$.ofAddress(id), parameter);
    }

    /** {@code FMOD_RESULT FMOD_Studio_System_GetParameterDescriptionByID(FMOD_STUDIO_SYSTEM * system, FMOD_STUDIO_PARAMETER_ID id, FMOD_STUDIO_PARAMETER_DESCRIPTION * parameter)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Studio_System_GetParameterDescriptionByID(@NativeType("FMOD_STUDIO_SYSTEM *") long system, FMOD_STUDIO_PARAMETER_ID id, @NativeType("FMOD_STUDIO_PARAMETER_DESCRIPTION *") FMOD_STUDIO_PARAMETER_DESCRIPTION parameter) {
        return nFMOD_Studio_System_GetParameterDescriptionByID(system, id.address(), parameter.address());
    }

    // --- [ FMOD_Studio_System_GetParameterLabelByName ] ---

    /** {@code FMOD_RESULT FMOD_Studio_System_GetParameterLabelByName(FMOD_STUDIO_SYSTEM * system, char const * name, int labelindex, char * label, int size, int * retrieved)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Studio_System_GetParameterLabelByName(@NativeType("FMOD_STUDIO_SYSTEM *") long system, @NativeType("char const *") ByteBuffer name, int labelindex, @Nullable @NativeType("char *") ByteBuffer label, @Nullable @NativeType("int *") IntBuffer retrieved) {
        if (CHECKS) {
            checkNT1(name);
            checkSafe(retrieved, 1);
        }
        return $.System_GetParameterLabelByName(system, memAddress(name), labelindex, memAddressSafe(label), remainingSafe(label), memAddressSafe(retrieved));
    }

    /** {@code FMOD_RESULT FMOD_Studio_System_GetParameterLabelByName(FMOD_STUDIO_SYSTEM * system, char const * name, int labelindex, char * label, int size, int * retrieved)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Studio_System_GetParameterLabelByName(@NativeType("FMOD_STUDIO_SYSTEM *") long system, @NativeType("char const *") CharSequence name, int labelindex, @Nullable @NativeType("char *") ByteBuffer label, @Nullable @NativeType("int *") IntBuffer retrieved) {
        if (CHECKS) {
            checkSafe(retrieved, 1);
        }
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(name, true);
            var nameEncoded = stack.getPointerAddress();
            return $.System_GetParameterLabelByName(system, nameEncoded, labelindex, memAddressSafe(label), remainingSafe(label), memAddressSafe(retrieved));
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ FMOD_Studio_System_GetParameterLabelByID ] ---

    /** {@code FMOD_RESULT FMOD_Studio_System_GetParameterLabelByID(FMOD_STUDIO_SYSTEM * system, FMOD_STUDIO_PARAMETER_ID id, int labelindex, char * label, int size, int * retrieved)} */
    public static int nFMOD_Studio_System_GetParameterLabelByID(long system, long id, int labelindex, long label, int size, long retrieved) {
        return $.System_GetParameterLabelByID(system, FMOD_STUDIO_PARAMETER_ID.$.ofAddress(id), labelindex, label, size, retrieved);
    }

    /** {@code FMOD_RESULT FMOD_Studio_System_GetParameterLabelByID(FMOD_STUDIO_SYSTEM * system, FMOD_STUDIO_PARAMETER_ID id, int labelindex, char * label, int size, int * retrieved)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Studio_System_GetParameterLabelByID(@NativeType("FMOD_STUDIO_SYSTEM *") long system, FMOD_STUDIO_PARAMETER_ID id, int labelindex, @Nullable @NativeType("char *") ByteBuffer label, @Nullable @NativeType("int *") IntBuffer retrieved) {
        if (CHECKS) {
            checkSafe(retrieved, 1);
        }
        return nFMOD_Studio_System_GetParameterLabelByID(system, id.address(), labelindex, memAddressSafe(label), remainingSafe(label), memAddressSafe(retrieved));
    }

    // --- [ FMOD_Studio_System_GetParameterByID ] ---

    /** {@code FMOD_RESULT FMOD_Studio_System_GetParameterByID(FMOD_STUDIO_SYSTEM * system, FMOD_STUDIO_PARAMETER_ID id, float * value, float * finalvalue)} */
    public static int nFMOD_Studio_System_GetParameterByID(long system, long id, long value, long finalvalue) {
        return $.System_GetParameterByID(system, FMOD_STUDIO_PARAMETER_ID.$.ofAddress(id), value, finalvalue);
    }

    /** {@code FMOD_RESULT FMOD_Studio_System_GetParameterByID(FMOD_STUDIO_SYSTEM * system, FMOD_STUDIO_PARAMETER_ID id, float * value, float * finalvalue)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Studio_System_GetParameterByID(@NativeType("FMOD_STUDIO_SYSTEM *") long system, FMOD_STUDIO_PARAMETER_ID id, @Nullable @NativeType("float *") FloatBuffer value, @Nullable @NativeType("float *") FloatBuffer finalvalue) {
        if (CHECKS) {
            checkSafe(value, 1);
            checkSafe(finalvalue, 1);
        }
        return nFMOD_Studio_System_GetParameterByID(system, id.address(), memAddressSafe(value), memAddressSafe(finalvalue));
    }

    // --- [ FMOD_Studio_System_SetParameterByID ] ---

    /** {@code FMOD_RESULT FMOD_Studio_System_SetParameterByID(FMOD_STUDIO_SYSTEM * system, FMOD_STUDIO_PARAMETER_ID id, float value, FMOD_BOOL ignoreseekspeed)} */
    public static int nFMOD_Studio_System_SetParameterByID(long system, long id, float value, int ignoreseekspeed) {
        return $.System_SetParameterByID(system, FMOD_STUDIO_PARAMETER_ID.$.ofAddress(id), value, ignoreseekspeed);
    }

    /** {@code FMOD_RESULT FMOD_Studio_System_SetParameterByID(FMOD_STUDIO_SYSTEM * system, FMOD_STUDIO_PARAMETER_ID id, float value, FMOD_BOOL ignoreseekspeed)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Studio_System_SetParameterByID(@NativeType("FMOD_STUDIO_SYSTEM *") long system, FMOD_STUDIO_PARAMETER_ID id, float value, @NativeType("FMOD_BOOL") int ignoreseekspeed) {
        return nFMOD_Studio_System_SetParameterByID(system, id.address(), value, ignoreseekspeed);
    }

    // --- [ FMOD_Studio_System_SetParameterByIDWithLabel ] ---

    /** {@code FMOD_RESULT FMOD_Studio_System_SetParameterByIDWithLabel(FMOD_STUDIO_SYSTEM * system, FMOD_STUDIO_PARAMETER_ID id, char const * label, FMOD_BOOL ignoreseekspeed)} */
    public static int nFMOD_Studio_System_SetParameterByIDWithLabel(long system, long id, long label, int ignoreseekspeed) {
        return $.System_SetParameterByIDWithLabel(system, FMOD_STUDIO_PARAMETER_ID.$.ofAddress(id), label, ignoreseekspeed);
    }

    /** {@code FMOD_RESULT FMOD_Studio_System_SetParameterByIDWithLabel(FMOD_STUDIO_SYSTEM * system, FMOD_STUDIO_PARAMETER_ID id, char const * label, FMOD_BOOL ignoreseekspeed)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Studio_System_SetParameterByIDWithLabel(@NativeType("FMOD_STUDIO_SYSTEM *") long system, FMOD_STUDIO_PARAMETER_ID id, @NativeType("char const *") ByteBuffer label, @NativeType("FMOD_BOOL") int ignoreseekspeed) {
        if (CHECKS) {
            checkNT1(label);
        }
        return nFMOD_Studio_System_SetParameterByIDWithLabel(system, id.address(), memAddress(label), ignoreseekspeed);
    }

    /** {@code FMOD_RESULT FMOD_Studio_System_SetParameterByIDWithLabel(FMOD_STUDIO_SYSTEM * system, FMOD_STUDIO_PARAMETER_ID id, char const * label, FMOD_BOOL ignoreseekspeed)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Studio_System_SetParameterByIDWithLabel(@NativeType("FMOD_STUDIO_SYSTEM *") long system, FMOD_STUDIO_PARAMETER_ID id, @NativeType("char const *") CharSequence label, @NativeType("FMOD_BOOL") int ignoreseekspeed) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(label, true);
            var labelEncoded = stack.getPointerAddress();
            return nFMOD_Studio_System_SetParameterByIDWithLabel(system, id.address(), labelEncoded, ignoreseekspeed);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ FMOD_Studio_System_SetParametersByIDs ] ---

    /** {@code FMOD_RESULT FMOD_Studio_System_SetParametersByIDs(FMOD_STUDIO_SYSTEM * system, FMOD_STUDIO_PARAMETER_ID const * ids, float * values, int count, FMOD_BOOL ignoreseekspeed)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Studio_System_SetParametersByIDs(@NativeType("FMOD_STUDIO_SYSTEM *") long system, @NativeType("FMOD_STUDIO_PARAMETER_ID const *") FMOD_STUDIO_PARAMETER_ID ids, @NativeType("float *") FloatBuffer values, @NativeType("FMOD_BOOL") int ignoreseekspeed) {
        return $.System_SetParametersByIDs(system, ids.address(), memAddress(values), values.remaining(), ignoreseekspeed);
    }

    // --- [ FMOD_Studio_System_GetParameterByName ] ---

    /** {@code FMOD_RESULT FMOD_Studio_System_GetParameterByName(FMOD_STUDIO_SYSTEM * system, char const * name, float * value, float * finalvalue)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Studio_System_GetParameterByName(@NativeType("FMOD_STUDIO_SYSTEM *") long system, @NativeType("char const *") ByteBuffer name, @Nullable @NativeType("float *") FloatBuffer value, @Nullable @NativeType("float *") FloatBuffer finalvalue) {
        if (CHECKS) {
            checkNT1(name);
            checkSafe(value, 1);
            checkSafe(finalvalue, 1);
        }
        return $.System_GetParameterByName(system, memAddress(name), memAddressSafe(value), memAddressSafe(finalvalue));
    }

    /** {@code FMOD_RESULT FMOD_Studio_System_GetParameterByName(FMOD_STUDIO_SYSTEM * system, char const * name, float * value, float * finalvalue)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Studio_System_GetParameterByName(@NativeType("FMOD_STUDIO_SYSTEM *") long system, @NativeType("char const *") CharSequence name, @Nullable @NativeType("float *") FloatBuffer value, @Nullable @NativeType("float *") FloatBuffer finalvalue) {
        if (CHECKS) {
            checkSafe(value, 1);
            checkSafe(finalvalue, 1);
        }
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(name, true);
            var nameEncoded = stack.getPointerAddress();
            return $.System_GetParameterByName(system, nameEncoded, memAddressSafe(value), memAddressSafe(finalvalue));
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ FMOD_Studio_System_SetParameterByName ] ---

    /** {@code FMOD_RESULT FMOD_Studio_System_SetParameterByName(FMOD_STUDIO_SYSTEM * system, char const * name, float value, FMOD_BOOL ignoreseekspeed)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Studio_System_SetParameterByName(@NativeType("FMOD_STUDIO_SYSTEM *") long system, @NativeType("char const *") ByteBuffer name, float value, @NativeType("FMOD_BOOL") int ignoreseekspeed) {
        if (CHECKS) {
            checkNT1(name);
        }
        return $.System_SetParameterByName(system, memAddress(name), value, ignoreseekspeed);
    }

    /** {@code FMOD_RESULT FMOD_Studio_System_SetParameterByName(FMOD_STUDIO_SYSTEM * system, char const * name, float value, FMOD_BOOL ignoreseekspeed)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Studio_System_SetParameterByName(@NativeType("FMOD_STUDIO_SYSTEM *") long system, @NativeType("char const *") CharSequence name, float value, @NativeType("FMOD_BOOL") int ignoreseekspeed) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(name, true);
            var nameEncoded = stack.getPointerAddress();
            return $.System_SetParameterByName(system, nameEncoded, value, ignoreseekspeed);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ FMOD_Studio_System_SetParameterByNameWithLabel ] ---

    /** {@code FMOD_RESULT FMOD_Studio_System_SetParameterByNameWithLabel(FMOD_STUDIO_SYSTEM * system, char const * name, char const * label, FMOD_BOOL ignoreseekspeed)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Studio_System_SetParameterByNameWithLabel(@NativeType("FMOD_STUDIO_SYSTEM *") long system, @NativeType("char const *") ByteBuffer name, @NativeType("char const *") ByteBuffer label, @NativeType("FMOD_BOOL") int ignoreseekspeed) {
        if (CHECKS) {
            checkNT1(name);
            checkNT1(label);
        }
        return $.System_SetParameterByNameWithLabel(system, memAddress(name), memAddress(label), ignoreseekspeed);
    }

    /** {@code FMOD_RESULT FMOD_Studio_System_SetParameterByNameWithLabel(FMOD_STUDIO_SYSTEM * system, char const * name, char const * label, FMOD_BOOL ignoreseekspeed)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Studio_System_SetParameterByNameWithLabel(@NativeType("FMOD_STUDIO_SYSTEM *") long system, @NativeType("char const *") CharSequence name, @NativeType("char const *") CharSequence label, @NativeType("FMOD_BOOL") int ignoreseekspeed) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(name, true);
            var nameEncoded = stack.getPointerAddress();
            stack.nUTF8(label, true);
            var labelEncoded = stack.getPointerAddress();
            return $.System_SetParameterByNameWithLabel(system, nameEncoded, labelEncoded, ignoreseekspeed);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ FMOD_Studio_System_LookupID ] ---

    /** {@code FMOD_RESULT FMOD_Studio_System_LookupID(FMOD_STUDIO_SYSTEM * system, char const * path, FMOD_GUID * id)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Studio_System_LookupID(@NativeType("FMOD_STUDIO_SYSTEM *") long system, @NativeType("char const *") ByteBuffer path, @NativeType("FMOD_GUID *") FMOD_GUID id) {
        if (CHECKS) {
            checkNT1(path);
        }
        return $.System_LookupID(system, memAddress(path), id.address());
    }

    /** {@code FMOD_RESULT FMOD_Studio_System_LookupID(FMOD_STUDIO_SYSTEM * system, char const * path, FMOD_GUID * id)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Studio_System_LookupID(@NativeType("FMOD_STUDIO_SYSTEM *") long system, @NativeType("char const *") CharSequence path, @NativeType("FMOD_GUID *") FMOD_GUID id) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(path, true);
            var pathEncoded = stack.getPointerAddress();
            return $.System_LookupID(system, pathEncoded, id.address());
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ FMOD_Studio_System_LookupPath ] ---

    /** {@code FMOD_RESULT FMOD_Studio_System_LookupPath(FMOD_STUDIO_SYSTEM * system, FMOD_GUID const * id, char * path, int size, int * retrieved)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Studio_System_LookupPath(@NativeType("FMOD_STUDIO_SYSTEM *") long system, @NativeType("FMOD_GUID const *") FMOD_GUID id, @Nullable @NativeType("char *") ByteBuffer path, @Nullable @NativeType("int *") IntBuffer retrieved) {
        if (CHECKS) {
            checkSafe(retrieved, 1);
        }
        return $.System_LookupPath(system, id.address(), memAddressSafe(path), remainingSafe(path), memAddressSafe(retrieved));
    }

    // --- [ FMOD_Studio_System_GetNumListeners ] ---

    /** {@code FMOD_RESULT FMOD_Studio_System_GetNumListeners(FMOD_STUDIO_SYSTEM * system, int * numlisteners)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Studio_System_GetNumListeners(@NativeType("FMOD_STUDIO_SYSTEM *") long system, @NativeType("int *") IntBuffer numlisteners) {
        if (CHECKS) {
            check(numlisteners, 1);
        }
        return $.System_GetNumListeners(system, memAddress(numlisteners));
    }

    // --- [ FMOD_Studio_System_SetNumListeners ] ---

    /** {@code FMOD_RESULT FMOD_Studio_System_SetNumListeners(FMOD_STUDIO_SYSTEM * system, int numlisteners)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Studio_System_SetNumListeners(@NativeType("FMOD_STUDIO_SYSTEM *") long system, int numlisteners) {
        return $.System_SetNumListeners(system, numlisteners);
    }

    // --- [ FMOD_Studio_System_GetListenerAttributes ] ---

    /** {@code FMOD_RESULT FMOD_Studio_System_GetListenerAttributes(FMOD_STUDIO_SYSTEM * system, int index, FMOD_3D_ATTRIBUTES * attributes, FMOD_VECTOR * attenuationposition)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Studio_System_GetListenerAttributes(@NativeType("FMOD_STUDIO_SYSTEM *") long system, int index, @NativeType("FMOD_3D_ATTRIBUTES *") FMOD_3D_ATTRIBUTES attributes, @Nullable @NativeType("FMOD_VECTOR *") FMOD_VECTOR attenuationposition) {
        return $.System_GetListenerAttributes(system, index, attributes.address(), memAddressSafe(attenuationposition));
    }

    // --- [ FMOD_Studio_System_SetListenerAttributes ] ---

    /** {@code FMOD_RESULT FMOD_Studio_System_SetListenerAttributes(FMOD_STUDIO_SYSTEM * system, int index, FMOD_3D_ATTRIBUTES const * attributes, FMOD_VECTOR const * attenuationposition)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Studio_System_SetListenerAttributes(@NativeType("FMOD_STUDIO_SYSTEM *") long system, int index, @NativeType("FMOD_3D_ATTRIBUTES const *") FMOD_3D_ATTRIBUTES attributes, @Nullable @NativeType("FMOD_VECTOR const *") FMOD_VECTOR attenuationposition) {
        return $.System_SetListenerAttributes(system, index, attributes.address(), memAddressSafe(attenuationposition));
    }

    // --- [ FMOD_Studio_System_GetListenerWeight ] ---

    /** {@code FMOD_RESULT FMOD_Studio_System_GetListenerWeight(FMOD_STUDIO_SYSTEM * system, int index, float * weight)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Studio_System_GetListenerWeight(@NativeType("FMOD_STUDIO_SYSTEM *") long system, int index, @NativeType("float *") FloatBuffer weight) {
        if (CHECKS) {
            check(weight, 1);
        }
        return $.System_GetListenerWeight(system, index, memAddress(weight));
    }

    // --- [ FMOD_Studio_System_SetListenerWeight ] ---

    /** {@code FMOD_RESULT FMOD_Studio_System_SetListenerWeight(FMOD_STUDIO_SYSTEM * system, int index, float weight)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Studio_System_SetListenerWeight(@NativeType("FMOD_STUDIO_SYSTEM *") long system, int index, float weight) {
        return $.System_SetListenerWeight(system, index, weight);
    }

    // --- [ FMOD_Studio_System_LoadBankFile ] ---

    /** {@code FMOD_RESULT FMOD_Studio_System_LoadBankFile(FMOD_STUDIO_SYSTEM * system, char const * filename, FMOD_STUDIO_LOAD_BANK_FLAGS flags, FMOD_STUDIO_BANK ** bank)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Studio_System_LoadBankFile(@NativeType("FMOD_STUDIO_SYSTEM *") long system, @NativeType("char const *") ByteBuffer filename, @NativeType("FMOD_STUDIO_LOAD_BANK_FLAGS") int flags, @NativeType("FMOD_STUDIO_BANK **") PointerBuffer bank) {
        if (CHECKS) {
            checkNT1(filename);
            check(bank, 1);
        }
        return $.System_LoadBankFile(system, memAddress(filename), flags, memAddress(bank));
    }

    /** {@code FMOD_RESULT FMOD_Studio_System_LoadBankFile(FMOD_STUDIO_SYSTEM * system, char const * filename, FMOD_STUDIO_LOAD_BANK_FLAGS flags, FMOD_STUDIO_BANK ** bank)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Studio_System_LoadBankFile(@NativeType("FMOD_STUDIO_SYSTEM *") long system, @NativeType("char const *") CharSequence filename, @NativeType("FMOD_STUDIO_LOAD_BANK_FLAGS") int flags, @NativeType("FMOD_STUDIO_BANK **") PointerBuffer bank) {
        if (CHECKS) {
            check(bank, 1);
        }
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(filename, true);
            var filenameEncoded = stack.getPointerAddress();
            return $.System_LoadBankFile(system, filenameEncoded, flags, memAddress(bank));
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ FMOD_Studio_System_LoadBankMemory ] ---

    /** {@code FMOD_RESULT FMOD_Studio_System_LoadBankMemory(FMOD_STUDIO_SYSTEM * system, char const * buffer, int length, FMOD_STUDIO_LOAD_MEMORY_MODE mode, FMOD_STUDIO_LOAD_BANK_FLAGS flags, FMOD_STUDIO_BANK ** bank)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Studio_System_LoadBankMemory(@NativeType("FMOD_STUDIO_SYSTEM *") long system, @NativeType("char const *") ByteBuffer buffer, @NativeType("FMOD_STUDIO_LOAD_MEMORY_MODE") int mode, @NativeType("FMOD_STUDIO_LOAD_BANK_FLAGS") int flags, @NativeType("FMOD_STUDIO_BANK **") PointerBuffer bank) {
        if (CHECKS) {
            check(bank, 1);
        }
        return $.System_LoadBankMemory(system, memAddress(buffer), buffer.remaining(), mode, flags, memAddress(bank));
    }

    // --- [ FMOD_Studio_System_LoadBankCustom ] ---

    /** {@code FMOD_RESULT FMOD_Studio_System_LoadBankCustom(FMOD_STUDIO_SYSTEM * system, FMOD_STUDIO_BANK_INFO const * info, FMOD_STUDIO_LOAD_BANK_FLAGS flags, FMOD_STUDIO_BANK ** bank)} */
    public static int nFMOD_Studio_System_LoadBankCustom(long system, long info, int flags, long bank) {
        if (CHECKS) {
            FMOD_STUDIO_BANK_INFO.validate(info);
        }
        return $.System_LoadBankCustom(system, info, flags, bank);
    }

    /** {@code FMOD_RESULT FMOD_Studio_System_LoadBankCustom(FMOD_STUDIO_SYSTEM * system, FMOD_STUDIO_BANK_INFO const * info, FMOD_STUDIO_LOAD_BANK_FLAGS flags, FMOD_STUDIO_BANK ** bank)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Studio_System_LoadBankCustom(@NativeType("FMOD_STUDIO_SYSTEM *") long system, @NativeType("FMOD_STUDIO_BANK_INFO const *") FMOD_STUDIO_BANK_INFO info, @NativeType("FMOD_STUDIO_LOAD_BANK_FLAGS") int flags, @NativeType("FMOD_STUDIO_BANK **") PointerBuffer bank) {
        if (CHECKS) {
            check(bank, 1);
        }
        return nFMOD_Studio_System_LoadBankCustom(system, info.address(), flags, memAddress(bank));
    }

    // --- [ FMOD_Studio_System_RegisterPlugin ] ---

    /** {@code FMOD_RESULT FMOD_Studio_System_RegisterPlugin(FMOD_STUDIO_SYSTEM * system, FMOD_DSP_DESCRIPTION const * description)} */
    public static int nFMOD_Studio_System_RegisterPlugin(long system, long description) {
        if (CHECKS) {
            FMOD_DSP_DESCRIPTION.validate(description);
        }
        return $.System_RegisterPlugin(system, description);
    }

    /** {@code FMOD_RESULT FMOD_Studio_System_RegisterPlugin(FMOD_STUDIO_SYSTEM * system, FMOD_DSP_DESCRIPTION const * description)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Studio_System_RegisterPlugin(@NativeType("FMOD_STUDIO_SYSTEM *") long system, @NativeType("FMOD_DSP_DESCRIPTION const *") FMOD_DSP_DESCRIPTION description) {
        return nFMOD_Studio_System_RegisterPlugin(system, description.address());
    }

    // --- [ FMOD_Studio_System_UnregisterPlugin ] ---

    /** {@code FMOD_RESULT FMOD_Studio_System_UnregisterPlugin(FMOD_STUDIO_SYSTEM * system, char const * name)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Studio_System_UnregisterPlugin(@NativeType("FMOD_STUDIO_SYSTEM *") long system, @NativeType("char const *") ByteBuffer name) {
        if (CHECKS) {
            checkNT1(name);
        }
        return $.System_UnregisterPlugin(system, memAddress(name));
    }

    /** {@code FMOD_RESULT FMOD_Studio_System_UnregisterPlugin(FMOD_STUDIO_SYSTEM * system, char const * name)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Studio_System_UnregisterPlugin(@NativeType("FMOD_STUDIO_SYSTEM *") long system, @NativeType("char const *") CharSequence name) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(name, true);
            var nameEncoded = stack.getPointerAddress();
            return $.System_UnregisterPlugin(system, nameEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ FMOD_Studio_System_UnloadAll ] ---

    /** {@code FMOD_RESULT FMOD_Studio_System_UnloadAll(FMOD_STUDIO_SYSTEM * system)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Studio_System_UnloadAll(@NativeType("FMOD_STUDIO_SYSTEM *") long system) {
        return $.System_UnloadAll(system);
    }

    // --- [ FMOD_Studio_System_FlushCommands ] ---

    /** {@code FMOD_RESULT FMOD_Studio_System_FlushCommands(FMOD_STUDIO_SYSTEM * system)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Studio_System_FlushCommands(@NativeType("FMOD_STUDIO_SYSTEM *") long system) {
        return $.System_FlushCommands(system);
    }

    // --- [ FMOD_Studio_System_FlushSampleLoading ] ---

    /** {@code FMOD_RESULT FMOD_Studio_System_FlushSampleLoading(FMOD_STUDIO_SYSTEM * system)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Studio_System_FlushSampleLoading(@NativeType("FMOD_STUDIO_SYSTEM *") long system) {
        return $.System_FlushSampleLoading(system);
    }

    // --- [ FMOD_Studio_System_StartCommandCapture ] ---

    /** {@code FMOD_RESULT FMOD_Studio_System_StartCommandCapture(FMOD_STUDIO_SYSTEM * system, char const * filename, FMOD_STUDIO_COMMANDCAPTURE_FLAGS flags)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Studio_System_StartCommandCapture(@NativeType("FMOD_STUDIO_SYSTEM *") long system, @NativeType("char const *") ByteBuffer filename, @NativeType("FMOD_STUDIO_COMMANDCAPTURE_FLAGS") int flags) {
        if (CHECKS) {
            checkNT1(filename);
        }
        return $.System_StartCommandCapture(system, memAddress(filename), flags);
    }

    /** {@code FMOD_RESULT FMOD_Studio_System_StartCommandCapture(FMOD_STUDIO_SYSTEM * system, char const * filename, FMOD_STUDIO_COMMANDCAPTURE_FLAGS flags)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Studio_System_StartCommandCapture(@NativeType("FMOD_STUDIO_SYSTEM *") long system, @NativeType("char const *") CharSequence filename, @NativeType("FMOD_STUDIO_COMMANDCAPTURE_FLAGS") int flags) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(filename, true);
            var filenameEncoded = stack.getPointerAddress();
            return $.System_StartCommandCapture(system, filenameEncoded, flags);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ FMOD_Studio_System_StopCommandCapture ] ---

    /** {@code FMOD_RESULT FMOD_Studio_System_StopCommandCapture(FMOD_STUDIO_SYSTEM * system)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Studio_System_StopCommandCapture(@NativeType("FMOD_STUDIO_SYSTEM *") long system) {
        return $.System_StopCommandCapture(system);
    }

    // --- [ FMOD_Studio_System_LoadCommandReplay ] ---

    /** {@code FMOD_RESULT FMOD_Studio_System_LoadCommandReplay(FMOD_STUDIO_SYSTEM * system, char const * filename, FMOD_STUDIO_COMMANDREPLAY_FLAGS flags, FMOD_STUDIO_COMMANDREPLAY ** replay)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Studio_System_LoadCommandReplay(@NativeType("FMOD_STUDIO_SYSTEM *") long system, @NativeType("char const *") ByteBuffer filename, @NativeType("FMOD_STUDIO_COMMANDREPLAY_FLAGS") int flags, @NativeType("FMOD_STUDIO_COMMANDREPLAY **") PointerBuffer replay) {
        if (CHECKS) {
            checkNT1(filename);
            check(replay, 1);
        }
        return $.System_LoadCommandReplay(system, memAddress(filename), flags, memAddress(replay));
    }

    /** {@code FMOD_RESULT FMOD_Studio_System_LoadCommandReplay(FMOD_STUDIO_SYSTEM * system, char const * filename, FMOD_STUDIO_COMMANDREPLAY_FLAGS flags, FMOD_STUDIO_COMMANDREPLAY ** replay)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Studio_System_LoadCommandReplay(@NativeType("FMOD_STUDIO_SYSTEM *") long system, @NativeType("char const *") CharSequence filename, @NativeType("FMOD_STUDIO_COMMANDREPLAY_FLAGS") int flags, @NativeType("FMOD_STUDIO_COMMANDREPLAY **") PointerBuffer replay) {
        if (CHECKS) {
            check(replay, 1);
        }
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(filename, true);
            var filenameEncoded = stack.getPointerAddress();
            return $.System_LoadCommandReplay(system, filenameEncoded, flags, memAddress(replay));
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ FMOD_Studio_System_GetBankCount ] ---

    /** {@code FMOD_RESULT FMOD_Studio_System_GetBankCount(FMOD_STUDIO_SYSTEM * system, int * count)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Studio_System_GetBankCount(@NativeType("FMOD_STUDIO_SYSTEM *") long system, @NativeType("int *") IntBuffer count) {
        if (CHECKS) {
            check(count, 1);
        }
        return $.System_GetBankCount(system, memAddress(count));
    }

    // --- [ FMOD_Studio_System_GetBankList ] ---

    /** {@code FMOD_RESULT FMOD_Studio_System_GetBankList(FMOD_STUDIO_SYSTEM * system, FMOD_STUDIO_BANK ** array, int capacity, int * count)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Studio_System_GetBankList(@NativeType("FMOD_STUDIO_SYSTEM *") long system, @NativeType("FMOD_STUDIO_BANK **") PointerBuffer array, @Nullable @NativeType("int *") IntBuffer count) {
        if (CHECKS) {
            checkSafe(count, 1);
        }
        return $.System_GetBankList(system, memAddress(array), array.remaining(), memAddressSafe(count));
    }

    // --- [ FMOD_Studio_System_GetParameterDescriptionCount ] ---

    /** {@code FMOD_RESULT FMOD_Studio_System_GetParameterDescriptionCount(FMOD_STUDIO_SYSTEM * system, int * count)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Studio_System_GetParameterDescriptionCount(@NativeType("FMOD_STUDIO_SYSTEM *") long system, @NativeType("int *") IntBuffer count) {
        if (CHECKS) {
            check(count, 1);
        }
        return $.System_GetParameterDescriptionCount(system, memAddress(count));
    }

    // --- [ FMOD_Studio_System_GetParameterDescriptionList ] ---

    /** {@code FMOD_RESULT FMOD_Studio_System_GetParameterDescriptionList(FMOD_STUDIO_SYSTEM * system, FMOD_STUDIO_PARAMETER_DESCRIPTION * array, int capacity, int * count)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Studio_System_GetParameterDescriptionList(@NativeType("FMOD_STUDIO_SYSTEM *") long system, @NativeType("FMOD_STUDIO_PARAMETER_DESCRIPTION *") FMOD_STUDIO_PARAMETER_DESCRIPTION.Buffer array, @Nullable @NativeType("int *") IntBuffer count) {
        if (CHECKS) {
            checkSafe(count, 1);
        }
        return $.System_GetParameterDescriptionList(system, array.address(), array.remaining(), memAddressSafe(count));
    }

    // --- [ FMOD_Studio_System_GetCPUUsage ] ---

    /** {@code FMOD_RESULT FMOD_Studio_System_GetCPUUsage(FMOD_STUDIO_SYSTEM * system, FMOD_STUDIO_CPU_USAGE * usage, FMOD_CPU_USAGE * usage_core)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Studio_System_GetCPUUsage(@NativeType("FMOD_STUDIO_SYSTEM *") long system, @Nullable @NativeType("FMOD_STUDIO_CPU_USAGE *") FMOD_STUDIO_CPU_USAGE usage, @Nullable @NativeType("FMOD_CPU_USAGE *") FMOD_CPU_USAGE usage_core) {
        return $.System_GetCPUUsage(system, memAddressSafe(usage), memAddressSafe(usage_core));
    }

    // --- [ FMOD_Studio_System_GetBufferUsage ] ---

    /** {@code FMOD_RESULT FMOD_Studio_System_GetBufferUsage(FMOD_STUDIO_SYSTEM * system, FMOD_STUDIO_BUFFER_USAGE * usage)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Studio_System_GetBufferUsage(@NativeType("FMOD_STUDIO_SYSTEM *") long system, @NativeType("FMOD_STUDIO_BUFFER_USAGE *") FMOD_STUDIO_BUFFER_USAGE usage) {
        return $.System_GetBufferUsage(system, usage.address());
    }

    // --- [ FMOD_Studio_System_ResetBufferUsage ] ---

    /** {@code FMOD_RESULT FMOD_Studio_System_ResetBufferUsage(FMOD_STUDIO_SYSTEM * system)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Studio_System_ResetBufferUsage(@NativeType("FMOD_STUDIO_SYSTEM *") long system) {
        return $.System_ResetBufferUsage(system);
    }

    // --- [ FMOD_Studio_System_SetCallback ] ---

    /** {@code FMOD_RESULT FMOD_Studio_System_SetCallback(FMOD_STUDIO_SYSTEM * system, FMOD_STUDIO_SYSTEM_CALLBACK callback, FMOD_STUDIO_SYSTEM_CALLBACK_TYPE callbackmask)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Studio_System_SetCallback(@NativeType("FMOD_STUDIO_SYSTEM *") long system, @Nullable FMOD_STUDIO_SYSTEM_CALLBACK callback, @NativeType("FMOD_STUDIO_SYSTEM_CALLBACK_TYPE") int callbackmask) {
        return $.System_SetCallback(system, memAddressSafe(callback), callbackmask);
    }

    // --- [ FMOD_Studio_System_SetUserData ] ---

    /** {@code FMOD_RESULT FMOD_Studio_System_SetUserData(FMOD_STUDIO_SYSTEM * system, void * userdata)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Studio_System_SetUserData(@NativeType("FMOD_STUDIO_SYSTEM *") long system, @NativeType("void *") long userdata) {
        return $.System_SetUserData(system, userdata);
    }

    // --- [ FMOD_Studio_System_GetUserData ] ---

    /** {@code FMOD_RESULT FMOD_Studio_System_GetUserData(FMOD_STUDIO_SYSTEM * system, void ** userdata)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Studio_System_GetUserData(@NativeType("FMOD_STUDIO_SYSTEM *") long system, @NativeType("void **") PointerBuffer userdata) {
        if (CHECKS) {
            check(userdata, 1);
        }
        return $.System_GetUserData(system, memAddress(userdata));
    }

    // --- [ FMOD_Studio_System_GetMemoryUsage ] ---

    /** {@code FMOD_RESULT FMOD_Studio_System_GetMemoryUsage(FMOD_STUDIO_SYSTEM * system, FMOD_STUDIO_MEMORY_USAGE * memoryusage)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Studio_System_GetMemoryUsage(@NativeType("FMOD_STUDIO_SYSTEM *") long system, @NativeType("FMOD_STUDIO_MEMORY_USAGE *") FMOD_STUDIO_MEMORY_USAGE memoryusage) {
        return $.System_GetMemoryUsage(system, memoryusage.address());
    }

    // --- [ FMOD_Studio_EventDescription_IsValid ] ---

    /** {@code FMOD_BOOL FMOD_Studio_EventDescription_IsValid(FMOD_STUDIO_EVENTDESCRIPTION * eventdescription)} */
    public static @NativeType("FMOD_BOOL") int FMOD_Studio_EventDescription_IsValid(@NativeType("FMOD_STUDIO_EVENTDESCRIPTION *") long eventdescription) {
        return $.EventDescription_IsValid(eventdescription);
    }

    // --- [ FMOD_Studio_EventDescription_GetID ] ---

    /** {@code FMOD_RESULT FMOD_Studio_EventDescription_GetID(FMOD_STUDIO_EVENTDESCRIPTION * eventdescription, FMOD_GUID * id)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Studio_EventDescription_GetID(@NativeType("FMOD_STUDIO_EVENTDESCRIPTION *") long eventdescription, @NativeType("FMOD_GUID *") FMOD_GUID id) {
        return $.EventDescription_GetID(eventdescription, id.address());
    }

    // --- [ FMOD_Studio_EventDescription_GetPath ] ---

    /** {@code FMOD_RESULT FMOD_Studio_EventDescription_GetPath(FMOD_STUDIO_EVENTDESCRIPTION * eventdescription, char * path, int size, int * retrieved)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Studio_EventDescription_GetPath(@NativeType("FMOD_STUDIO_EVENTDESCRIPTION *") long eventdescription, @Nullable @NativeType("char *") ByteBuffer path, @Nullable @NativeType("int *") IntBuffer retrieved) {
        if (CHECKS) {
            checkSafe(retrieved, 1);
        }
        return $.EventDescription_GetPath(eventdescription, memAddressSafe(path), remainingSafe(path), memAddressSafe(retrieved));
    }

    // --- [ FMOD_Studio_EventDescription_GetParameterDescriptionCount ] ---

    /** {@code FMOD_RESULT FMOD_Studio_EventDescription_GetParameterDescriptionCount(FMOD_STUDIO_EVENTDESCRIPTION * eventdescription, int * count)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Studio_EventDescription_GetParameterDescriptionCount(@NativeType("FMOD_STUDIO_EVENTDESCRIPTION *") long eventdescription, @NativeType("int *") IntBuffer count) {
        if (CHECKS) {
            check(count, 1);
        }
        return $.EventDescription_GetParameterDescriptionCount(eventdescription, memAddress(count));
    }

    // --- [ FMOD_Studio_EventDescription_GetParameterDescriptionByIndex ] ---

    /** {@code FMOD_RESULT FMOD_Studio_EventDescription_GetParameterDescriptionByIndex(FMOD_STUDIO_EVENTDESCRIPTION * eventdescription, int index, FMOD_STUDIO_PARAMETER_DESCRIPTION * parameter)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Studio_EventDescription_GetParameterDescriptionByIndex(@NativeType("FMOD_STUDIO_EVENTDESCRIPTION *") long eventdescription, int index, @NativeType("FMOD_STUDIO_PARAMETER_DESCRIPTION *") FMOD_STUDIO_PARAMETER_DESCRIPTION parameter) {
        return $.EventDescription_GetParameterDescriptionByIndex(eventdescription, index, parameter.address());
    }

    // --- [ FMOD_Studio_EventDescription_GetParameterDescriptionByName ] ---

    /** {@code FMOD_RESULT FMOD_Studio_EventDescription_GetParameterDescriptionByName(FMOD_STUDIO_EVENTDESCRIPTION * eventdescription, char const * name, FMOD_STUDIO_PARAMETER_DESCRIPTION * parameter)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Studio_EventDescription_GetParameterDescriptionByName(@NativeType("FMOD_STUDIO_EVENTDESCRIPTION *") long eventdescription, @NativeType("char const *") ByteBuffer name, @NativeType("FMOD_STUDIO_PARAMETER_DESCRIPTION *") FMOD_STUDIO_PARAMETER_DESCRIPTION parameter) {
        if (CHECKS) {
            checkNT1(name);
        }
        return $.EventDescription_GetParameterDescriptionByName(eventdescription, memAddress(name), parameter.address());
    }

    /** {@code FMOD_RESULT FMOD_Studio_EventDescription_GetParameterDescriptionByName(FMOD_STUDIO_EVENTDESCRIPTION * eventdescription, char const * name, FMOD_STUDIO_PARAMETER_DESCRIPTION * parameter)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Studio_EventDescription_GetParameterDescriptionByName(@NativeType("FMOD_STUDIO_EVENTDESCRIPTION *") long eventdescription, @NativeType("char const *") CharSequence name, @NativeType("FMOD_STUDIO_PARAMETER_DESCRIPTION *") FMOD_STUDIO_PARAMETER_DESCRIPTION parameter) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(name, true);
            var nameEncoded = stack.getPointerAddress();
            return $.EventDescription_GetParameterDescriptionByName(eventdescription, nameEncoded, parameter.address());
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ FMOD_Studio_EventDescription_GetParameterDescriptionByID ] ---

    /** {@code FMOD_RESULT FMOD_Studio_EventDescription_GetParameterDescriptionByID(FMOD_STUDIO_EVENTDESCRIPTION * eventdescription, FMOD_STUDIO_PARAMETER_ID id, FMOD_STUDIO_PARAMETER_DESCRIPTION * parameter)} */
    public static int nFMOD_Studio_EventDescription_GetParameterDescriptionByID(long eventdescription, long id, long parameter) {
        return $.EventDescription_GetParameterDescriptionByID(eventdescription, FMOD_STUDIO_PARAMETER_ID.$.ofAddress(id), parameter);
    }

    /** {@code FMOD_RESULT FMOD_Studio_EventDescription_GetParameterDescriptionByID(FMOD_STUDIO_EVENTDESCRIPTION * eventdescription, FMOD_STUDIO_PARAMETER_ID id, FMOD_STUDIO_PARAMETER_DESCRIPTION * parameter)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Studio_EventDescription_GetParameterDescriptionByID(@NativeType("FMOD_STUDIO_EVENTDESCRIPTION *") long eventdescription, FMOD_STUDIO_PARAMETER_ID id, @NativeType("FMOD_STUDIO_PARAMETER_DESCRIPTION *") FMOD_STUDIO_PARAMETER_DESCRIPTION parameter) {
        return nFMOD_Studio_EventDescription_GetParameterDescriptionByID(eventdescription, id.address(), parameter.address());
    }

    // --- [ FMOD_Studio_EventDescription_GetParameterLabelByIndex ] ---

    /** {@code FMOD_RESULT FMOD_Studio_EventDescription_GetParameterLabelByIndex(FMOD_STUDIO_EVENTDESCRIPTION * eventdescription, int index, int labelindex, char * label, int size, int * retrieved)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Studio_EventDescription_GetParameterLabelByIndex(@NativeType("FMOD_STUDIO_EVENTDESCRIPTION *") long eventdescription, int index, int labelindex, @Nullable @NativeType("char *") ByteBuffer label, @Nullable @NativeType("int *") IntBuffer retrieved) {
        if (CHECKS) {
            checkSafe(retrieved, 1);
        }
        return $.EventDescription_GetParameterLabelByIndex(eventdescription, index, labelindex, memAddressSafe(label), remainingSafe(label), memAddressSafe(retrieved));
    }

    // --- [ FMOD_Studio_EventDescription_GetParameterLabelByName ] ---

    /** {@code FMOD_RESULT FMOD_Studio_EventDescription_GetParameterLabelByName(FMOD_STUDIO_EVENTDESCRIPTION * eventdescription, char const * name, int labelindex, char * label, int size, int * retrieved)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Studio_EventDescription_GetParameterLabelByName(@NativeType("FMOD_STUDIO_EVENTDESCRIPTION *") long eventdescription, @NativeType("char const *") ByteBuffer name, int labelindex, @Nullable @NativeType("char *") ByteBuffer label, @Nullable @NativeType("int *") IntBuffer retrieved) {
        if (CHECKS) {
            checkNT1(name);
            checkSafe(retrieved, 1);
        }
        return $.EventDescription_GetParameterLabelByName(eventdescription, memAddress(name), labelindex, memAddressSafe(label), remainingSafe(label), memAddressSafe(retrieved));
    }

    /** {@code FMOD_RESULT FMOD_Studio_EventDescription_GetParameterLabelByName(FMOD_STUDIO_EVENTDESCRIPTION * eventdescription, char const * name, int labelindex, char * label, int size, int * retrieved)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Studio_EventDescription_GetParameterLabelByName(@NativeType("FMOD_STUDIO_EVENTDESCRIPTION *") long eventdescription, @NativeType("char const *") CharSequence name, int labelindex, @Nullable @NativeType("char *") ByteBuffer label, @Nullable @NativeType("int *") IntBuffer retrieved) {
        if (CHECKS) {
            checkSafe(retrieved, 1);
        }
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(name, true);
            var nameEncoded = stack.getPointerAddress();
            return $.EventDescription_GetParameterLabelByName(eventdescription, nameEncoded, labelindex, memAddressSafe(label), remainingSafe(label), memAddressSafe(retrieved));
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ FMOD_Studio_EventDescription_GetParameterLabelByID ] ---

    /** {@code FMOD_RESULT FMOD_Studio_EventDescription_GetParameterLabelByID(FMOD_STUDIO_EVENTDESCRIPTION * eventdescription, FMOD_STUDIO_PARAMETER_ID id, int labelindex, char * label, int size, int * retrieved)} */
    public static int nFMOD_Studio_EventDescription_GetParameterLabelByID(long eventdescription, long id, int labelindex, long label, int size, long retrieved) {
        return $.EventDescription_GetParameterLabelByID(eventdescription, FMOD_STUDIO_PARAMETER_ID.$.ofAddress(id), labelindex, label, size, retrieved);
    }

    /** {@code FMOD_RESULT FMOD_Studio_EventDescription_GetParameterLabelByID(FMOD_STUDIO_EVENTDESCRIPTION * eventdescription, FMOD_STUDIO_PARAMETER_ID id, int labelindex, char * label, int size, int * retrieved)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Studio_EventDescription_GetParameterLabelByID(@NativeType("FMOD_STUDIO_EVENTDESCRIPTION *") long eventdescription, FMOD_STUDIO_PARAMETER_ID id, int labelindex, @Nullable @NativeType("char *") ByteBuffer label, @Nullable @NativeType("int *") IntBuffer retrieved) {
        if (CHECKS) {
            checkSafe(retrieved, 1);
        }
        return nFMOD_Studio_EventDescription_GetParameterLabelByID(eventdescription, id.address(), labelindex, memAddressSafe(label), remainingSafe(label), memAddressSafe(retrieved));
    }

    // --- [ FMOD_Studio_EventDescription_GetUserPropertyCount ] ---

    /** {@code FMOD_RESULT FMOD_Studio_EventDescription_GetUserPropertyCount(FMOD_STUDIO_EVENTDESCRIPTION * eventdescription, int * count)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Studio_EventDescription_GetUserPropertyCount(@NativeType("FMOD_STUDIO_EVENTDESCRIPTION *") long eventdescription, @NativeType("int *") IntBuffer count) {
        if (CHECKS) {
            check(count, 1);
        }
        return $.EventDescription_GetUserPropertyCount(eventdescription, memAddress(count));
    }

    // --- [ FMOD_Studio_EventDescription_GetUserPropertyByIndex ] ---

    /** {@code FMOD_RESULT FMOD_Studio_EventDescription_GetUserPropertyByIndex(FMOD_STUDIO_EVENTDESCRIPTION * eventdescription, int index, FMOD_STUDIO_USER_PROPERTY * property)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Studio_EventDescription_GetUserPropertyByIndex(@NativeType("FMOD_STUDIO_EVENTDESCRIPTION *") long eventdescription, int index, @NativeType("FMOD_STUDIO_USER_PROPERTY *") FMOD_STUDIO_USER_PROPERTY property) {
        return $.EventDescription_GetUserPropertyByIndex(eventdescription, index, property.address());
    }

    // --- [ FMOD_Studio_EventDescription_GetUserProperty ] ---

    /** {@code FMOD_RESULT FMOD_Studio_EventDescription_GetUserProperty(FMOD_STUDIO_EVENTDESCRIPTION * eventdescription, char const * name, FMOD_STUDIO_USER_PROPERTY * property)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Studio_EventDescription_GetUserProperty(@NativeType("FMOD_STUDIO_EVENTDESCRIPTION *") long eventdescription, @NativeType("char const *") ByteBuffer name, @NativeType("FMOD_STUDIO_USER_PROPERTY *") FMOD_STUDIO_USER_PROPERTY property) {
        if (CHECKS) {
            checkNT1(name);
        }
        return $.EventDescription_GetUserProperty(eventdescription, memAddress(name), property.address());
    }

    /** {@code FMOD_RESULT FMOD_Studio_EventDescription_GetUserProperty(FMOD_STUDIO_EVENTDESCRIPTION * eventdescription, char const * name, FMOD_STUDIO_USER_PROPERTY * property)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Studio_EventDescription_GetUserProperty(@NativeType("FMOD_STUDIO_EVENTDESCRIPTION *") long eventdescription, @NativeType("char const *") CharSequence name, @NativeType("FMOD_STUDIO_USER_PROPERTY *") FMOD_STUDIO_USER_PROPERTY property) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(name, true);
            var nameEncoded = stack.getPointerAddress();
            return $.EventDescription_GetUserProperty(eventdescription, nameEncoded, property.address());
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ FMOD_Studio_EventDescription_GetLength ] ---

    /** {@code FMOD_RESULT FMOD_Studio_EventDescription_GetLength(FMOD_STUDIO_EVENTDESCRIPTION * eventdescription, int * length)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Studio_EventDescription_GetLength(@NativeType("FMOD_STUDIO_EVENTDESCRIPTION *") long eventdescription, @NativeType("int *") IntBuffer length) {
        if (CHECKS) {
            check(length, 1);
        }
        return $.EventDescription_GetLength(eventdescription, memAddress(length));
    }

    // --- [ FMOD_Studio_EventDescription_GetMinMaxDistance ] ---

    /** {@code FMOD_RESULT FMOD_Studio_EventDescription_GetMinMaxDistance(FMOD_STUDIO_EVENTDESCRIPTION * eventdescription, float * min, float * max)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Studio_EventDescription_GetMinMaxDistance(@NativeType("FMOD_STUDIO_EVENTDESCRIPTION *") long eventdescription, @Nullable @NativeType("float *") FloatBuffer min, @Nullable @NativeType("float *") FloatBuffer max) {
        if (CHECKS) {
            checkSafe(min, 1);
            checkSafe(max, 1);
        }
        return $.EventDescription_GetMinMaxDistance(eventdescription, memAddressSafe(min), memAddressSafe(max));
    }

    // --- [ FMOD_Studio_EventDescription_GetSoundSize ] ---

    /** {@code FMOD_RESULT FMOD_Studio_EventDescription_GetSoundSize(FMOD_STUDIO_EVENTDESCRIPTION * eventdescription, float * size)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Studio_EventDescription_GetSoundSize(@NativeType("FMOD_STUDIO_EVENTDESCRIPTION *") long eventdescription, @NativeType("float *") FloatBuffer size) {
        if (CHECKS) {
            check(size, 1);
        }
        return $.EventDescription_GetSoundSize(eventdescription, memAddress(size));
    }

    // --- [ FMOD_Studio_EventDescription_IsSnapshot ] ---

    /** {@code FMOD_RESULT FMOD_Studio_EventDescription_IsSnapshot(FMOD_STUDIO_EVENTDESCRIPTION * eventdescription, FMOD_BOOL * snapshot)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Studio_EventDescription_IsSnapshot(@NativeType("FMOD_STUDIO_EVENTDESCRIPTION *") long eventdescription, @NativeType("FMOD_BOOL *") IntBuffer snapshot) {
        if (CHECKS) {
            check(snapshot, 1);
        }
        return $.EventDescription_IsSnapshot(eventdescription, memAddress(snapshot));
    }

    // --- [ FMOD_Studio_EventDescription_IsOneshot ] ---

    /** {@code FMOD_RESULT FMOD_Studio_EventDescription_IsOneshot(FMOD_STUDIO_EVENTDESCRIPTION * eventdescription, FMOD_BOOL * oneshot)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Studio_EventDescription_IsOneshot(@NativeType("FMOD_STUDIO_EVENTDESCRIPTION *") long eventdescription, @NativeType("FMOD_BOOL *") IntBuffer oneshot) {
        if (CHECKS) {
            check(oneshot, 1);
        }
        return $.EventDescription_IsOneshot(eventdescription, memAddress(oneshot));
    }

    // --- [ FMOD_Studio_EventDescription_IsStream ] ---

    /** {@code FMOD_RESULT FMOD_Studio_EventDescription_IsStream(FMOD_STUDIO_EVENTDESCRIPTION * eventdescription, FMOD_BOOL * isStream)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Studio_EventDescription_IsStream(@NativeType("FMOD_STUDIO_EVENTDESCRIPTION *") long eventdescription, @NativeType("FMOD_BOOL *") IntBuffer isStream) {
        if (CHECKS) {
            check(isStream, 1);
        }
        return $.EventDescription_IsStream(eventdescription, memAddress(isStream));
    }

    // --- [ FMOD_Studio_EventDescription_Is3D ] ---

    /** {@code FMOD_RESULT FMOD_Studio_EventDescription_Is3D(FMOD_STUDIO_EVENTDESCRIPTION * eventdescription, FMOD_BOOL * is3D)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Studio_EventDescription_Is3D(@NativeType("FMOD_STUDIO_EVENTDESCRIPTION *") long eventdescription, @NativeType("FMOD_BOOL *") IntBuffer is3D) {
        if (CHECKS) {
            check(is3D, 1);
        }
        return $.EventDescription_Is3D(eventdescription, memAddress(is3D));
    }

    // --- [ FMOD_Studio_EventDescription_IsDopplerEnabled ] ---

    /** {@code FMOD_RESULT FMOD_Studio_EventDescription_IsDopplerEnabled(FMOD_STUDIO_EVENTDESCRIPTION * eventdescription, FMOD_BOOL * doppler)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Studio_EventDescription_IsDopplerEnabled(@NativeType("FMOD_STUDIO_EVENTDESCRIPTION *") long eventdescription, @NativeType("FMOD_BOOL *") IntBuffer doppler) {
        if (CHECKS) {
            check(doppler, 1);
        }
        return $.EventDescription_IsDopplerEnabled(eventdescription, memAddress(doppler));
    }

    // --- [ FMOD_Studio_EventDescription_HasSustainPoint ] ---

    /** {@code FMOD_RESULT FMOD_Studio_EventDescription_HasSustainPoint(FMOD_STUDIO_EVENTDESCRIPTION * eventdescription, FMOD_BOOL * sustainPoint)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Studio_EventDescription_HasSustainPoint(@NativeType("FMOD_STUDIO_EVENTDESCRIPTION *") long eventdescription, @NativeType("FMOD_BOOL *") IntBuffer sustainPoint) {
        if (CHECKS) {
            check(sustainPoint, 1);
        }
        return $.EventDescription_HasSustainPoint(eventdescription, memAddress(sustainPoint));
    }

    // --- [ FMOD_Studio_EventDescription_CreateInstance ] ---

    /** {@code FMOD_RESULT FMOD_Studio_EventDescription_CreateInstance(FMOD_STUDIO_EVENTDESCRIPTION * eventdescription, FMOD_STUDIO_EVENTINSTANCE ** instance)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Studio_EventDescription_CreateInstance(@NativeType("FMOD_STUDIO_EVENTDESCRIPTION *") long eventdescription, @NativeType("FMOD_STUDIO_EVENTINSTANCE **") PointerBuffer instance) {
        if (CHECKS) {
            check(instance, 1);
        }
        return $.EventDescription_CreateInstance(eventdescription, memAddress(instance));
    }

    // --- [ FMOD_Studio_EventDescription_GetInstanceCount ] ---

    /** {@code FMOD_RESULT FMOD_Studio_EventDescription_GetInstanceCount(FMOD_STUDIO_EVENTDESCRIPTION * eventdescription, int * count)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Studio_EventDescription_GetInstanceCount(@NativeType("FMOD_STUDIO_EVENTDESCRIPTION *") long eventdescription, @NativeType("int *") IntBuffer count) {
        if (CHECKS) {
            check(count, 1);
        }
        return $.EventDescription_GetInstanceCount(eventdescription, memAddress(count));
    }

    // --- [ FMOD_Studio_EventDescription_GetInstanceList ] ---

    /** {@code FMOD_RESULT FMOD_Studio_EventDescription_GetInstanceList(FMOD_STUDIO_EVENTDESCRIPTION * eventdescription, FMOD_STUDIO_EVENTINSTANCE ** array, int capacity, int * count)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Studio_EventDescription_GetInstanceList(@NativeType("FMOD_STUDIO_EVENTDESCRIPTION *") long eventdescription, @NativeType("FMOD_STUDIO_EVENTINSTANCE **") PointerBuffer array, @Nullable @NativeType("int *") IntBuffer count) {
        if (CHECKS) {
            checkSafe(count, 1);
        }
        return $.EventDescription_GetInstanceList(eventdescription, memAddress(array), array.remaining(), memAddressSafe(count));
    }

    // --- [ FMOD_Studio_EventDescription_LoadSampleData ] ---

    /** {@code FMOD_RESULT FMOD_Studio_EventDescription_LoadSampleData(FMOD_STUDIO_EVENTDESCRIPTION * eventdescription)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Studio_EventDescription_LoadSampleData(@NativeType("FMOD_STUDIO_EVENTDESCRIPTION *") long eventdescription) {
        return $.EventDescription_LoadSampleData(eventdescription);
    }

    // --- [ FMOD_Studio_EventDescription_UnloadSampleData ] ---

    /** {@code FMOD_RESULT FMOD_Studio_EventDescription_UnloadSampleData(FMOD_STUDIO_EVENTDESCRIPTION * eventdescription)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Studio_EventDescription_UnloadSampleData(@NativeType("FMOD_STUDIO_EVENTDESCRIPTION *") long eventdescription) {
        return $.EventDescription_UnloadSampleData(eventdescription);
    }

    // --- [ FMOD_Studio_EventDescription_GetSampleLoadingState ] ---

    /** {@code FMOD_RESULT FMOD_Studio_EventDescription_GetSampleLoadingState(FMOD_STUDIO_EVENTDESCRIPTION * eventdescription, FMOD_STUDIO_LOADING_STATE * state)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Studio_EventDescription_GetSampleLoadingState(@NativeType("FMOD_STUDIO_EVENTDESCRIPTION *") long eventdescription, @NativeType("FMOD_STUDIO_LOADING_STATE *") IntBuffer state) {
        if (CHECKS) {
            check(state, 1);
        }
        return $.EventDescription_GetSampleLoadingState(eventdescription, memAddress(state));
    }

    // --- [ FMOD_Studio_EventDescription_ReleaseAllInstances ] ---

    /** {@code FMOD_RESULT FMOD_Studio_EventDescription_ReleaseAllInstances(FMOD_STUDIO_EVENTDESCRIPTION * eventdescription)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Studio_EventDescription_ReleaseAllInstances(@NativeType("FMOD_STUDIO_EVENTDESCRIPTION *") long eventdescription) {
        return $.EventDescription_ReleaseAllInstances(eventdescription);
    }

    // --- [ FMOD_Studio_EventDescription_SetCallback ] ---

    /** {@code FMOD_RESULT FMOD_Studio_EventDescription_SetCallback(FMOD_STUDIO_EVENTDESCRIPTION * eventdescription, FMOD_STUDIO_EVENT_CALLBACK callback, FMOD_STUDIO_EVENT_CALLBACK_TYPE callbackmask)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Studio_EventDescription_SetCallback(@NativeType("FMOD_STUDIO_EVENTDESCRIPTION *") long eventdescription, @Nullable FMOD_STUDIO_EVENT_CALLBACK callback, @NativeType("FMOD_STUDIO_EVENT_CALLBACK_TYPE") int callbackmask) {
        return $.EventDescription_SetCallback(eventdescription, memAddressSafe(callback), callbackmask);
    }

    // --- [ FMOD_Studio_EventDescription_GetUserData ] ---

    /** {@code FMOD_RESULT FMOD_Studio_EventDescription_GetUserData(FMOD_STUDIO_EVENTDESCRIPTION * eventdescription, void ** userdata)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Studio_EventDescription_GetUserData(@NativeType("FMOD_STUDIO_EVENTDESCRIPTION *") long eventdescription, @NativeType("void **") PointerBuffer userdata) {
        if (CHECKS) {
            check(userdata, 1);
        }
        return $.EventDescription_GetUserData(eventdescription, memAddress(userdata));
    }

    // --- [ FMOD_Studio_EventDescription_SetUserData ] ---

    /** {@code FMOD_RESULT FMOD_Studio_EventDescription_SetUserData(FMOD_STUDIO_EVENTDESCRIPTION * eventdescription, void * userdata)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Studio_EventDescription_SetUserData(@NativeType("FMOD_STUDIO_EVENTDESCRIPTION *") long eventdescription, @NativeType("void *") long userdata) {
        return $.EventDescription_SetUserData(eventdescription, userdata);
    }

    // --- [ FMOD_Studio_EventInstance_IsValid ] ---

    /** {@code FMOD_BOOL FMOD_Studio_EventInstance_IsValid(FMOD_STUDIO_EVENTINSTANCE * eventinstance)} */
    public static @NativeType("FMOD_BOOL") int FMOD_Studio_EventInstance_IsValid(@NativeType("FMOD_STUDIO_EVENTINSTANCE *") long eventinstance) {
        return $.EventInstance_IsValid(eventinstance);
    }

    // --- [ FMOD_Studio_EventInstance_GetDescription ] ---

    /** {@code FMOD_RESULT FMOD_Studio_EventInstance_GetDescription(FMOD_STUDIO_EVENTINSTANCE * eventinstance, FMOD_STUDIO_EVENTDESCRIPTION ** description)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Studio_EventInstance_GetDescription(@NativeType("FMOD_STUDIO_EVENTINSTANCE *") long eventinstance, @NativeType("FMOD_STUDIO_EVENTDESCRIPTION **") PointerBuffer description) {
        if (CHECKS) {
            check(description, 1);
        }
        return $.EventInstance_GetDescription(eventinstance, memAddress(description));
    }

    // --- [ FMOD_Studio_EventInstance_GetSystem ] ---

    /** {@code FMOD_RESULT FMOD_Studio_EventInstance_GetSystem(FMOD_STUDIO_EVENTINSTANCE * eventinstance, FMOD_STUDIO_SYSTEM ** system)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Studio_EventInstance_GetSystem(@NativeType("FMOD_STUDIO_EVENTINSTANCE *") long eventinstance, @NativeType("FMOD_STUDIO_SYSTEM **") PointerBuffer system) {
        if (CHECKS) {
            check(system, 1);
        }
        return $.EventInstance_GetSystem(eventinstance, memAddress(system));
    }

    // --- [ FMOD_Studio_EventInstance_GetVolume ] ---

    /** {@code FMOD_RESULT FMOD_Studio_EventInstance_GetVolume(FMOD_STUDIO_EVENTINSTANCE * eventinstance, float * volume, float * finalvolume)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Studio_EventInstance_GetVolume(@NativeType("FMOD_STUDIO_EVENTINSTANCE *") long eventinstance, @Nullable @NativeType("float *") FloatBuffer volume, @Nullable @NativeType("float *") FloatBuffer finalvolume) {
        if (CHECKS) {
            checkSafe(volume, 1);
            checkSafe(finalvolume, 1);
        }
        return $.EventInstance_GetVolume(eventinstance, memAddressSafe(volume), memAddressSafe(finalvolume));
    }

    // --- [ FMOD_Studio_EventInstance_SetVolume ] ---

    /** {@code FMOD_RESULT FMOD_Studio_EventInstance_SetVolume(FMOD_STUDIO_EVENTINSTANCE * eventinstance, float volume)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Studio_EventInstance_SetVolume(@NativeType("FMOD_STUDIO_EVENTINSTANCE *") long eventinstance, float volume) {
        return $.EventInstance_SetVolume(eventinstance, volume);
    }

    // --- [ FMOD_Studio_EventInstance_GetPitch ] ---

    /** {@code FMOD_RESULT FMOD_Studio_EventInstance_GetPitch(FMOD_STUDIO_EVENTINSTANCE * eventinstance, float * pitch, float * finalpitch)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Studio_EventInstance_GetPitch(@NativeType("FMOD_STUDIO_EVENTINSTANCE *") long eventinstance, @Nullable @NativeType("float *") FloatBuffer pitch, @Nullable @NativeType("float *") FloatBuffer finalpitch) {
        if (CHECKS) {
            checkSafe(pitch, 1);
            checkSafe(finalpitch, 1);
        }
        return $.EventInstance_GetPitch(eventinstance, memAddressSafe(pitch), memAddressSafe(finalpitch));
    }

    // --- [ FMOD_Studio_EventInstance_SetPitch ] ---

    /** {@code FMOD_RESULT FMOD_Studio_EventInstance_SetPitch(FMOD_STUDIO_EVENTINSTANCE * eventinstance, float pitch)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Studio_EventInstance_SetPitch(@NativeType("FMOD_STUDIO_EVENTINSTANCE *") long eventinstance, float pitch) {
        return $.EventInstance_SetPitch(eventinstance, pitch);
    }

    // --- [ FMOD_Studio_EventInstance_Get3DAttributes ] ---

    /** {@code FMOD_RESULT FMOD_Studio_EventInstance_Get3DAttributes(FMOD_STUDIO_EVENTINSTANCE * eventinstance, FMOD_3D_ATTRIBUTES * attributes)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Studio_EventInstance_Get3DAttributes(@NativeType("FMOD_STUDIO_EVENTINSTANCE *") long eventinstance, @NativeType("FMOD_3D_ATTRIBUTES *") FMOD_3D_ATTRIBUTES attributes) {
        return $.EventInstance_Get3DAttributes(eventinstance, attributes.address());
    }

    // --- [ FMOD_Studio_EventInstance_Set3DAttributes ] ---

    /** {@code FMOD_RESULT FMOD_Studio_EventInstance_Set3DAttributes(FMOD_STUDIO_EVENTINSTANCE * eventinstance, FMOD_3D_ATTRIBUTES * attributes)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Studio_EventInstance_Set3DAttributes(@NativeType("FMOD_STUDIO_EVENTINSTANCE *") long eventinstance, @NativeType("FMOD_3D_ATTRIBUTES *") FMOD_3D_ATTRIBUTES attributes) {
        return $.EventInstance_Set3DAttributes(eventinstance, attributes.address());
    }

    // --- [ FMOD_Studio_EventInstance_GetListenerMask ] ---

    /** {@code FMOD_RESULT FMOD_Studio_EventInstance_GetListenerMask(FMOD_STUDIO_EVENTINSTANCE * eventinstance, unsigned int * mask)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Studio_EventInstance_GetListenerMask(@NativeType("FMOD_STUDIO_EVENTINSTANCE *") long eventinstance, @NativeType("unsigned int *") IntBuffer mask) {
        if (CHECKS) {
            check(mask, 1);
        }
        return $.EventInstance_GetListenerMask(eventinstance, memAddress(mask));
    }

    // --- [ FMOD_Studio_EventInstance_SetListenerMask ] ---

    /** {@code FMOD_RESULT FMOD_Studio_EventInstance_SetListenerMask(FMOD_STUDIO_EVENTINSTANCE * eventinstance, unsigned int mask)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Studio_EventInstance_SetListenerMask(@NativeType("FMOD_STUDIO_EVENTINSTANCE *") long eventinstance, @NativeType("unsigned int") int mask) {
        return $.EventInstance_SetListenerMask(eventinstance, mask);
    }

    // --- [ FMOD_Studio_EventInstance_GetProperty ] ---

    /** {@code FMOD_RESULT FMOD_Studio_EventInstance_GetProperty(FMOD_STUDIO_EVENTINSTANCE * eventinstance, FMOD_STUDIO_EVENT_PROPERTY index, float * value)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Studio_EventInstance_GetProperty(@NativeType("FMOD_STUDIO_EVENTINSTANCE *") long eventinstance, @NativeType("FMOD_STUDIO_EVENT_PROPERTY") int index, @NativeType("float *") FloatBuffer value) {
        if (CHECKS) {
            check(value, 1);
        }
        return $.EventInstance_GetProperty(eventinstance, index, memAddress(value));
    }

    // --- [ FMOD_Studio_EventInstance_SetProperty ] ---

    /** {@code FMOD_RESULT FMOD_Studio_EventInstance_SetProperty(FMOD_STUDIO_EVENTINSTANCE * eventinstance, FMOD_STUDIO_EVENT_PROPERTY index, float value)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Studio_EventInstance_SetProperty(@NativeType("FMOD_STUDIO_EVENTINSTANCE *") long eventinstance, @NativeType("FMOD_STUDIO_EVENT_PROPERTY") int index, float value) {
        return $.EventInstance_SetProperty(eventinstance, index, value);
    }

    // --- [ FMOD_Studio_EventInstance_GetReverbLevel ] ---

    /** {@code FMOD_RESULT FMOD_Studio_EventInstance_GetReverbLevel(FMOD_STUDIO_EVENTINSTANCE * eventinstance, int index, float * level)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Studio_EventInstance_GetReverbLevel(@NativeType("FMOD_STUDIO_EVENTINSTANCE *") long eventinstance, int index, @NativeType("float *") FloatBuffer level) {
        if (CHECKS) {
            check(level, 1);
        }
        return $.EventInstance_GetReverbLevel(eventinstance, index, memAddress(level));
    }

    // --- [ FMOD_Studio_EventInstance_SetReverbLevel ] ---

    /** {@code FMOD_RESULT FMOD_Studio_EventInstance_SetReverbLevel(FMOD_STUDIO_EVENTINSTANCE * eventinstance, int index, float level)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Studio_EventInstance_SetReverbLevel(@NativeType("FMOD_STUDIO_EVENTINSTANCE *") long eventinstance, int index, float level) {
        return $.EventInstance_SetReverbLevel(eventinstance, index, level);
    }

    // --- [ FMOD_Studio_EventInstance_GetPaused ] ---

    /** {@code FMOD_RESULT FMOD_Studio_EventInstance_GetPaused(FMOD_STUDIO_EVENTINSTANCE * eventinstance, FMOD_BOOL * paused)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Studio_EventInstance_GetPaused(@NativeType("FMOD_STUDIO_EVENTINSTANCE *") long eventinstance, @NativeType("FMOD_BOOL *") IntBuffer paused) {
        if (CHECKS) {
            check(paused, 1);
        }
        return $.EventInstance_GetPaused(eventinstance, memAddress(paused));
    }

    // --- [ FMOD_Studio_EventInstance_SetPaused ] ---

    /** {@code FMOD_RESULT FMOD_Studio_EventInstance_SetPaused(FMOD_STUDIO_EVENTINSTANCE * eventinstance, FMOD_BOOL paused)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Studio_EventInstance_SetPaused(@NativeType("FMOD_STUDIO_EVENTINSTANCE *") long eventinstance, @NativeType("FMOD_BOOL") int paused) {
        return $.EventInstance_SetPaused(eventinstance, paused);
    }

    // --- [ FMOD_Studio_EventInstance_Start ] ---

    /** {@code FMOD_RESULT FMOD_Studio_EventInstance_Start(FMOD_STUDIO_EVENTINSTANCE * eventinstance)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Studio_EventInstance_Start(@NativeType("FMOD_STUDIO_EVENTINSTANCE *") long eventinstance) {
        return $.EventInstance_Start(eventinstance);
    }

    // --- [ FMOD_Studio_EventInstance_Stop ] ---

    /** {@code FMOD_RESULT FMOD_Studio_EventInstance_Stop(FMOD_STUDIO_EVENTINSTANCE * eventinstance, FMOD_STUDIO_STOP_MODE mode)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Studio_EventInstance_Stop(@NativeType("FMOD_STUDIO_EVENTINSTANCE *") long eventinstance, @NativeType("FMOD_STUDIO_STOP_MODE") int mode) {
        return $.EventInstance_Stop(eventinstance, mode);
    }

    // --- [ FMOD_Studio_EventInstance_GetTimelinePosition ] ---

    /** {@code FMOD_RESULT FMOD_Studio_EventInstance_GetTimelinePosition(FMOD_STUDIO_EVENTINSTANCE * eventinstance, int * position)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Studio_EventInstance_GetTimelinePosition(@NativeType("FMOD_STUDIO_EVENTINSTANCE *") long eventinstance, @NativeType("int *") IntBuffer position) {
        if (CHECKS) {
            check(position, 1);
        }
        return $.EventInstance_GetTimelinePosition(eventinstance, memAddress(position));
    }

    // --- [ FMOD_Studio_EventInstance_SetTimelinePosition ] ---

    /** {@code FMOD_RESULT FMOD_Studio_EventInstance_SetTimelinePosition(FMOD_STUDIO_EVENTINSTANCE * eventinstance, int position)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Studio_EventInstance_SetTimelinePosition(@NativeType("FMOD_STUDIO_EVENTINSTANCE *") long eventinstance, int position) {
        return $.EventInstance_SetTimelinePosition(eventinstance, position);
    }

    // --- [ FMOD_Studio_EventInstance_GetPlaybackState ] ---

    /** {@code FMOD_RESULT FMOD_Studio_EventInstance_GetPlaybackState(FMOD_STUDIO_EVENTINSTANCE * eventinstance, FMOD_STUDIO_PLAYBACK_STATE * state)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Studio_EventInstance_GetPlaybackState(@NativeType("FMOD_STUDIO_EVENTINSTANCE *") long eventinstance, @NativeType("FMOD_STUDIO_PLAYBACK_STATE *") IntBuffer state) {
        if (CHECKS) {
            check(state, 1);
        }
        return $.EventInstance_GetPlaybackState(eventinstance, memAddress(state));
    }

    // --- [ FMOD_Studio_EventInstance_GetChannelGroup ] ---

    /** {@code FMOD_RESULT FMOD_Studio_EventInstance_GetChannelGroup(FMOD_STUDIO_EVENTINSTANCE * eventinstance, FMOD_CHANNELGROUP ** group)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Studio_EventInstance_GetChannelGroup(@NativeType("FMOD_STUDIO_EVENTINSTANCE *") long eventinstance, @NativeType("FMOD_CHANNELGROUP **") PointerBuffer group) {
        if (CHECKS) {
            check(group, 1);
        }
        return $.EventInstance_GetChannelGroup(eventinstance, memAddress(group));
    }

    // --- [ FMOD_Studio_EventInstance_GetMinMaxDistance ] ---

    /** {@code FMOD_RESULT FMOD_Studio_EventInstance_GetMinMaxDistance(FMOD_STUDIO_EVENTINSTANCE * eventinstance, float * min, float * max)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Studio_EventInstance_GetMinMaxDistance(@NativeType("FMOD_STUDIO_EVENTINSTANCE *") long eventinstance, @Nullable @NativeType("float *") FloatBuffer min, @Nullable @NativeType("float *") FloatBuffer max) {
        if (CHECKS) {
            checkSafe(min, 1);
            checkSafe(max, 1);
        }
        return $.EventInstance_GetMinMaxDistance(eventinstance, memAddressSafe(min), memAddressSafe(max));
    }

    // --- [ FMOD_Studio_EventInstance_Release ] ---

    /** {@code FMOD_RESULT FMOD_Studio_EventInstance_Release(FMOD_STUDIO_EVENTINSTANCE * eventinstance)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Studio_EventInstance_Release(@NativeType("FMOD_STUDIO_EVENTINSTANCE *") long eventinstance) {
        return $.EventInstance_Release(eventinstance);
    }

    // --- [ FMOD_Studio_EventInstance_IsVirtual ] ---

    /** {@code FMOD_RESULT FMOD_Studio_EventInstance_IsVirtual(FMOD_STUDIO_EVENTINSTANCE * eventinstance, FMOD_BOOL * virtualstate)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Studio_EventInstance_IsVirtual(@NativeType("FMOD_STUDIO_EVENTINSTANCE *") long eventinstance, @NativeType("FMOD_BOOL *") IntBuffer virtualstate) {
        if (CHECKS) {
            check(virtualstate, 1);
        }
        return $.EventInstance_IsVirtual(eventinstance, memAddress(virtualstate));
    }

    // --- [ FMOD_Studio_EventInstance_GetParameterByName ] ---

    /** {@code FMOD_RESULT FMOD_Studio_EventInstance_GetParameterByName(FMOD_STUDIO_EVENTINSTANCE * eventinstance, char const * name, float * value, float * finalvalue)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Studio_EventInstance_GetParameterByName(@NativeType("FMOD_STUDIO_EVENTINSTANCE *") long eventinstance, @NativeType("char const *") ByteBuffer name, @Nullable @NativeType("float *") FloatBuffer value, @Nullable @NativeType("float *") FloatBuffer finalvalue) {
        if (CHECKS) {
            checkNT1(name);
            checkSafe(value, 1);
            checkSafe(finalvalue, 1);
        }
        return $.EventInstance_GetParameterByName(eventinstance, memAddress(name), memAddressSafe(value), memAddressSafe(finalvalue));
    }

    /** {@code FMOD_RESULT FMOD_Studio_EventInstance_GetParameterByName(FMOD_STUDIO_EVENTINSTANCE * eventinstance, char const * name, float * value, float * finalvalue)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Studio_EventInstance_GetParameterByName(@NativeType("FMOD_STUDIO_EVENTINSTANCE *") long eventinstance, @NativeType("char const *") CharSequence name, @Nullable @NativeType("float *") FloatBuffer value, @Nullable @NativeType("float *") FloatBuffer finalvalue) {
        if (CHECKS) {
            checkSafe(value, 1);
            checkSafe(finalvalue, 1);
        }
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(name, true);
            var nameEncoded = stack.getPointerAddress();
            return $.EventInstance_GetParameterByName(eventinstance, nameEncoded, memAddressSafe(value), memAddressSafe(finalvalue));
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ FMOD_Studio_EventInstance_SetParameterByName ] ---

    /** {@code FMOD_RESULT FMOD_Studio_EventInstance_SetParameterByName(FMOD_STUDIO_EVENTINSTANCE * eventinstance, char const * name, float value, FMOD_BOOL ignoreseekspeed)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Studio_EventInstance_SetParameterByName(@NativeType("FMOD_STUDIO_EVENTINSTANCE *") long eventinstance, @NativeType("char const *") ByteBuffer name, float value, @NativeType("FMOD_BOOL") int ignoreseekspeed) {
        if (CHECKS) {
            checkNT1(name);
        }
        return $.EventInstance_SetParameterByName(eventinstance, memAddress(name), value, ignoreseekspeed);
    }

    /** {@code FMOD_RESULT FMOD_Studio_EventInstance_SetParameterByName(FMOD_STUDIO_EVENTINSTANCE * eventinstance, char const * name, float value, FMOD_BOOL ignoreseekspeed)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Studio_EventInstance_SetParameterByName(@NativeType("FMOD_STUDIO_EVENTINSTANCE *") long eventinstance, @NativeType("char const *") CharSequence name, float value, @NativeType("FMOD_BOOL") int ignoreseekspeed) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(name, true);
            var nameEncoded = stack.getPointerAddress();
            return $.EventInstance_SetParameterByName(eventinstance, nameEncoded, value, ignoreseekspeed);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ FMOD_Studio_EventInstance_SetParameterByNameWithLabel ] ---

    /** {@code FMOD_RESULT FMOD_Studio_EventInstance_SetParameterByNameWithLabel(FMOD_STUDIO_EVENTINSTANCE * eventinstance, char const * name, char const * label, FMOD_BOOL ignoreseekspeed)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Studio_EventInstance_SetParameterByNameWithLabel(@NativeType("FMOD_STUDIO_EVENTINSTANCE *") long eventinstance, @NativeType("char const *") ByteBuffer name, @NativeType("char const *") ByteBuffer label, @NativeType("FMOD_BOOL") int ignoreseekspeed) {
        if (CHECKS) {
            checkNT1(name);
            checkNT1(label);
        }
        return $.EventInstance_SetParameterByNameWithLabel(eventinstance, memAddress(name), memAddress(label), ignoreseekspeed);
    }

    /** {@code FMOD_RESULT FMOD_Studio_EventInstance_SetParameterByNameWithLabel(FMOD_STUDIO_EVENTINSTANCE * eventinstance, char const * name, char const * label, FMOD_BOOL ignoreseekspeed)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Studio_EventInstance_SetParameterByNameWithLabel(@NativeType("FMOD_STUDIO_EVENTINSTANCE *") long eventinstance, @NativeType("char const *") CharSequence name, @NativeType("char const *") CharSequence label, @NativeType("FMOD_BOOL") int ignoreseekspeed) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(name, true);
            var nameEncoded = stack.getPointerAddress();
            stack.nUTF8(label, true);
            var labelEncoded = stack.getPointerAddress();
            return $.EventInstance_SetParameterByNameWithLabel(eventinstance, nameEncoded, labelEncoded, ignoreseekspeed);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ FMOD_Studio_EventInstance_GetParameterByID ] ---

    /** {@code FMOD_RESULT FMOD_Studio_EventInstance_GetParameterByID(FMOD_STUDIO_EVENTINSTANCE * eventinstance, FMOD_STUDIO_PARAMETER_ID id, float * value, float * finalvalue)} */
    public static int nFMOD_Studio_EventInstance_GetParameterByID(long eventinstance, long id, long value, long finalvalue) {
        return $.EventInstance_GetParameterByID(eventinstance, FMOD_STUDIO_PARAMETER_ID.$.ofAddress(id), value, finalvalue);
    }

    /** {@code FMOD_RESULT FMOD_Studio_EventInstance_GetParameterByID(FMOD_STUDIO_EVENTINSTANCE * eventinstance, FMOD_STUDIO_PARAMETER_ID id, float * value, float * finalvalue)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Studio_EventInstance_GetParameterByID(@NativeType("FMOD_STUDIO_EVENTINSTANCE *") long eventinstance, FMOD_STUDIO_PARAMETER_ID id, @Nullable @NativeType("float *") FloatBuffer value, @Nullable @NativeType("float *") FloatBuffer finalvalue) {
        if (CHECKS) {
            checkSafe(value, 1);
            checkSafe(finalvalue, 1);
        }
        return nFMOD_Studio_EventInstance_GetParameterByID(eventinstance, id.address(), memAddressSafe(value), memAddressSafe(finalvalue));
    }

    // --- [ FMOD_Studio_EventInstance_SetParameterByID ] ---

    /** {@code FMOD_RESULT FMOD_Studio_EventInstance_SetParameterByID(FMOD_STUDIO_EVENTINSTANCE * eventinstance, FMOD_STUDIO_PARAMETER_ID id, float value, FMOD_BOOL ignoreseekspeed)} */
    public static int nFMOD_Studio_EventInstance_SetParameterByID(long eventinstance, long id, float value, int ignoreseekspeed) {
        return $.EventInstance_SetParameterByID(eventinstance, FMOD_STUDIO_PARAMETER_ID.$.ofAddress(id), value, ignoreseekspeed);
    }

    /** {@code FMOD_RESULT FMOD_Studio_EventInstance_SetParameterByID(FMOD_STUDIO_EVENTINSTANCE * eventinstance, FMOD_STUDIO_PARAMETER_ID id, float value, FMOD_BOOL ignoreseekspeed)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Studio_EventInstance_SetParameterByID(@NativeType("FMOD_STUDIO_EVENTINSTANCE *") long eventinstance, FMOD_STUDIO_PARAMETER_ID id, float value, @NativeType("FMOD_BOOL") int ignoreseekspeed) {
        return nFMOD_Studio_EventInstance_SetParameterByID(eventinstance, id.address(), value, ignoreseekspeed);
    }

    // --- [ FMOD_Studio_EventInstance_SetParameterByIDWithLabel ] ---

    /** {@code FMOD_RESULT FMOD_Studio_EventInstance_SetParameterByIDWithLabel(FMOD_STUDIO_EVENTINSTANCE * eventinstance, FMOD_STUDIO_PARAMETER_ID id, char const * label, FMOD_BOOL ignoreseekspeed)} */
    public static int nFMOD_Studio_EventInstance_SetParameterByIDWithLabel(long eventinstance, long id, long label, int ignoreseekspeed) {
        return $.EventInstance_SetParameterByIDWithLabel(eventinstance, FMOD_STUDIO_PARAMETER_ID.$.ofAddress(id), label, ignoreseekspeed);
    }

    /** {@code FMOD_RESULT FMOD_Studio_EventInstance_SetParameterByIDWithLabel(FMOD_STUDIO_EVENTINSTANCE * eventinstance, FMOD_STUDIO_PARAMETER_ID id, char const * label, FMOD_BOOL ignoreseekspeed)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Studio_EventInstance_SetParameterByIDWithLabel(@NativeType("FMOD_STUDIO_EVENTINSTANCE *") long eventinstance, FMOD_STUDIO_PARAMETER_ID id, @NativeType("char const *") ByteBuffer label, @NativeType("FMOD_BOOL") int ignoreseekspeed) {
        if (CHECKS) {
            checkNT1(label);
        }
        return nFMOD_Studio_EventInstance_SetParameterByIDWithLabel(eventinstance, id.address(), memAddress(label), ignoreseekspeed);
    }

    /** {@code FMOD_RESULT FMOD_Studio_EventInstance_SetParameterByIDWithLabel(FMOD_STUDIO_EVENTINSTANCE * eventinstance, FMOD_STUDIO_PARAMETER_ID id, char const * label, FMOD_BOOL ignoreseekspeed)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Studio_EventInstance_SetParameterByIDWithLabel(@NativeType("FMOD_STUDIO_EVENTINSTANCE *") long eventinstance, FMOD_STUDIO_PARAMETER_ID id, @NativeType("char const *") CharSequence label, @NativeType("FMOD_BOOL") int ignoreseekspeed) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(label, true);
            var labelEncoded = stack.getPointerAddress();
            return nFMOD_Studio_EventInstance_SetParameterByIDWithLabel(eventinstance, id.address(), labelEncoded, ignoreseekspeed);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ FMOD_Studio_EventInstance_SetParametersByIDs ] ---

    /** {@code FMOD_RESULT FMOD_Studio_EventInstance_SetParametersByIDs(FMOD_STUDIO_EVENTINSTANCE * eventinstance, FMOD_STUDIO_PARAMETER_ID const * ids, float * values, int count, FMOD_BOOL ignoreseekspeed)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Studio_EventInstance_SetParametersByIDs(@NativeType("FMOD_STUDIO_EVENTINSTANCE *") long eventinstance, @NativeType("FMOD_STUDIO_PARAMETER_ID const *") FMOD_STUDIO_PARAMETER_ID ids, @NativeType("float *") FloatBuffer values, @NativeType("FMOD_BOOL") int ignoreseekspeed) {
        return $.EventInstance_SetParametersByIDs(eventinstance, ids.address(), memAddress(values), values.remaining(), ignoreseekspeed);
    }

    // --- [ FMOD_Studio_EventInstance_KeyOff ] ---

    /** {@code FMOD_RESULT FMOD_Studio_EventInstance_KeyOff(FMOD_STUDIO_EVENTINSTANCE * eventinstance)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Studio_EventInstance_KeyOff(@NativeType("FMOD_STUDIO_EVENTINSTANCE *") long eventinstance) {
        return $.EventInstance_KeyOff(eventinstance);
    }

    // --- [ FMOD_Studio_EventInstance_SetCallback ] ---

    /** {@code FMOD_RESULT FMOD_Studio_EventInstance_SetCallback(FMOD_STUDIO_EVENTINSTANCE * eventinstance, FMOD_STUDIO_EVENT_CALLBACK callback, FMOD_STUDIO_EVENT_CALLBACK_TYPE callbackmask)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Studio_EventInstance_SetCallback(@NativeType("FMOD_STUDIO_EVENTINSTANCE *") long eventinstance, @Nullable FMOD_STUDIO_EVENT_CALLBACK callback, @NativeType("FMOD_STUDIO_EVENT_CALLBACK_TYPE") int callbackmask) {
        return $.EventInstance_SetCallback(eventinstance, memAddressSafe(callback), callbackmask);
    }

    // --- [ FMOD_Studio_EventInstance_GetUserData ] ---

    /** {@code FMOD_RESULT FMOD_Studio_EventInstance_GetUserData(FMOD_STUDIO_EVENTINSTANCE * eventinstance, void ** userdata)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Studio_EventInstance_GetUserData(@NativeType("FMOD_STUDIO_EVENTINSTANCE *") long eventinstance, @NativeType("void **") PointerBuffer userdata) {
        if (CHECKS) {
            check(userdata, 1);
        }
        return $.EventInstance_GetUserData(eventinstance, memAddress(userdata));
    }

    // --- [ FMOD_Studio_EventInstance_SetUserData ] ---

    /** {@code FMOD_RESULT FMOD_Studio_EventInstance_SetUserData(FMOD_STUDIO_EVENTINSTANCE * eventinstance, void * userdata)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Studio_EventInstance_SetUserData(@NativeType("FMOD_STUDIO_EVENTINSTANCE *") long eventinstance, @NativeType("void *") long userdata) {
        return $.EventInstance_SetUserData(eventinstance, userdata);
    }

    // --- [ FMOD_Studio_EventInstance_GetCPUUsage ] ---

    /** {@code FMOD_RESULT FMOD_Studio_EventInstance_GetCPUUsage(FMOD_STUDIO_EVENTINSTANCE * eventinstance, unsigned int * exclusive, unsigned int * inclusive)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Studio_EventInstance_GetCPUUsage(@NativeType("FMOD_STUDIO_EVENTINSTANCE *") long eventinstance, @Nullable @NativeType("unsigned int *") IntBuffer exclusive, @Nullable @NativeType("unsigned int *") IntBuffer inclusive) {
        if (CHECKS) {
            checkSafe(exclusive, 1);
            checkSafe(inclusive, 1);
        }
        return $.EventInstance_GetCPUUsage(eventinstance, memAddressSafe(exclusive), memAddressSafe(inclusive));
    }

    // --- [ FMOD_Studio_EventInstance_GetMemoryUsage ] ---

    /** {@code FMOD_RESULT FMOD_Studio_EventInstance_GetMemoryUsage(FMOD_STUDIO_EVENTINSTANCE * eventinstance, FMOD_STUDIO_MEMORY_USAGE * memoryusage)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Studio_EventInstance_GetMemoryUsage(@NativeType("FMOD_STUDIO_EVENTINSTANCE *") long eventinstance, @NativeType("FMOD_STUDIO_MEMORY_USAGE *") FMOD_STUDIO_MEMORY_USAGE memoryusage) {
        return $.EventInstance_GetMemoryUsage(eventinstance, memoryusage.address());
    }

    // --- [ FMOD_Studio_Bus_IsValid ] ---

    /** {@code FMOD_BOOL FMOD_Studio_Bus_IsValid(FMOD_STUDIO_BUS * bus)} */
    public static @NativeType("FMOD_BOOL") int FMOD_Studio_Bus_IsValid(@NativeType("FMOD_STUDIO_BUS *") long bus) {
        return $.Bus_IsValid(bus);
    }

    // --- [ FMOD_Studio_Bus_GetID ] ---

    /** {@code FMOD_RESULT FMOD_Studio_Bus_GetID(FMOD_STUDIO_BUS * bus, FMOD_GUID * id)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Studio_Bus_GetID(@NativeType("FMOD_STUDIO_BUS *") long bus, @NativeType("FMOD_GUID *") FMOD_GUID id) {
        return $.Bus_GetID(bus, id.address());
    }

    // --- [ FMOD_Studio_Bus_GetPath ] ---

    /** {@code FMOD_RESULT FMOD_Studio_Bus_GetPath(FMOD_STUDIO_BUS * bus, char * path, int size, int * retrieved)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Studio_Bus_GetPath(@NativeType("FMOD_STUDIO_BUS *") long bus, @Nullable @NativeType("char *") ByteBuffer path, @Nullable @NativeType("int *") IntBuffer retrieved) {
        if (CHECKS) {
            checkSafe(retrieved, 1);
        }
        return $.Bus_GetPath(bus, memAddressSafe(path), remainingSafe(path), memAddressSafe(retrieved));
    }

    // --- [ FMOD_Studio_Bus_GetVolume ] ---

    /** {@code FMOD_RESULT FMOD_Studio_Bus_GetVolume(FMOD_STUDIO_BUS * bus, float * volume, float * finalvolume)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Studio_Bus_GetVolume(@NativeType("FMOD_STUDIO_BUS *") long bus, @Nullable @NativeType("float *") FloatBuffer volume, @Nullable @NativeType("float *") FloatBuffer finalvolume) {
        if (CHECKS) {
            checkSafe(volume, 1);
            checkSafe(finalvolume, 1);
        }
        return $.Bus_GetVolume(bus, memAddressSafe(volume), memAddressSafe(finalvolume));
    }

    // --- [ FMOD_Studio_Bus_SetVolume ] ---

    /** {@code FMOD_RESULT FMOD_Studio_Bus_SetVolume(FMOD_STUDIO_BUS * bus, float volume)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Studio_Bus_SetVolume(@NativeType("FMOD_STUDIO_BUS *") long bus, float volume) {
        return $.Bus_SetVolume(bus, volume);
    }

    // --- [ FMOD_Studio_Bus_GetPaused ] ---

    /** {@code FMOD_RESULT FMOD_Studio_Bus_GetPaused(FMOD_STUDIO_BUS * bus, FMOD_BOOL * paused)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Studio_Bus_GetPaused(@NativeType("FMOD_STUDIO_BUS *") long bus, @NativeType("FMOD_BOOL *") IntBuffer paused) {
        if (CHECKS) {
            check(paused, 1);
        }
        return $.Bus_GetPaused(bus, memAddress(paused));
    }

    // --- [ FMOD_Studio_Bus_SetPaused ] ---

    /** {@code FMOD_RESULT FMOD_Studio_Bus_SetPaused(FMOD_STUDIO_BUS * bus, FMOD_BOOL paused)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Studio_Bus_SetPaused(@NativeType("FMOD_STUDIO_BUS *") long bus, @NativeType("FMOD_BOOL") int paused) {
        return $.Bus_SetPaused(bus, paused);
    }

    // --- [ FMOD_Studio_Bus_GetMute ] ---

    /** {@code FMOD_RESULT FMOD_Studio_Bus_GetMute(FMOD_STUDIO_BUS * bus, FMOD_BOOL * mute)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Studio_Bus_GetMute(@NativeType("FMOD_STUDIO_BUS *") long bus, @NativeType("FMOD_BOOL *") IntBuffer mute) {
        if (CHECKS) {
            check(mute, 1);
        }
        return $.Bus_GetMute(bus, memAddress(mute));
    }

    // --- [ FMOD_Studio_Bus_SetMute ] ---

    /** {@code FMOD_RESULT FMOD_Studio_Bus_SetMute(FMOD_STUDIO_BUS * bus, FMOD_BOOL mute)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Studio_Bus_SetMute(@NativeType("FMOD_STUDIO_BUS *") long bus, @NativeType("FMOD_BOOL") int mute) {
        return $.Bus_SetMute(bus, mute);
    }

    // --- [ FMOD_Studio_Bus_StopAllEvents ] ---

    /** {@code FMOD_RESULT FMOD_Studio_Bus_StopAllEvents(FMOD_STUDIO_BUS * bus, FMOD_STUDIO_STOP_MODE mode)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Studio_Bus_StopAllEvents(@NativeType("FMOD_STUDIO_BUS *") long bus, @NativeType("FMOD_STUDIO_STOP_MODE") int mode) {
        return $.Bus_StopAllEvents(bus, mode);
    }

    // --- [ FMOD_Studio_Bus_GetPortIndex ] ---

    /** {@code FMOD_RESULT FMOD_Studio_Bus_GetPortIndex(FMOD_STUDIO_BUS * bus, FMOD_PORT_INDEX * index)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Studio_Bus_GetPortIndex(@NativeType("FMOD_STUDIO_BUS *") long bus, @NativeType("FMOD_PORT_INDEX *") LongBuffer index) {
        if (CHECKS) {
            check(index, 1);
        }
        return $.Bus_GetPortIndex(bus, memAddress(index));
    }

    // --- [ FMOD_Studio_Bus_SetPortIndex ] ---

    /** {@code FMOD_RESULT FMOD_Studio_Bus_SetPortIndex(FMOD_STUDIO_BUS * bus, FMOD_PORT_INDEX index)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Studio_Bus_SetPortIndex(@NativeType("FMOD_STUDIO_BUS *") long bus, @NativeType("FMOD_PORT_INDEX") long index) {
        return $.Bus_SetPortIndex(bus, index);
    }

    // --- [ FMOD_Studio_Bus_LockChannelGroup ] ---

    /** {@code FMOD_RESULT FMOD_Studio_Bus_LockChannelGroup(FMOD_STUDIO_BUS * bus)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Studio_Bus_LockChannelGroup(@NativeType("FMOD_STUDIO_BUS *") long bus) {
        return $.Bus_LockChannelGroup(bus);
    }

    // --- [ FMOD_Studio_Bus_UnlockChannelGroup ] ---

    /** {@code FMOD_RESULT FMOD_Studio_Bus_UnlockChannelGroup(FMOD_STUDIO_BUS * bus)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Studio_Bus_UnlockChannelGroup(@NativeType("FMOD_STUDIO_BUS *") long bus) {
        return $.Bus_UnlockChannelGroup(bus);
    }

    // --- [ FMOD_Studio_Bus_GetChannelGroup ] ---

    /** {@code FMOD_RESULT FMOD_Studio_Bus_GetChannelGroup(FMOD_STUDIO_BUS * bus, FMOD_CHANNELGROUP ** group)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Studio_Bus_GetChannelGroup(@NativeType("FMOD_STUDIO_BUS *") long bus, @NativeType("FMOD_CHANNELGROUP **") PointerBuffer group) {
        if (CHECKS) {
            check(group, 1);
        }
        return $.Bus_GetChannelGroup(bus, memAddress(group));
    }

    // --- [ FMOD_Studio_Bus_GetCPUUsage ] ---

    /** {@code FMOD_RESULT FMOD_Studio_Bus_GetCPUUsage(FMOD_STUDIO_BUS * bus, unsigned int * exclusive, unsigned int * inclusive)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Studio_Bus_GetCPUUsage(@NativeType("FMOD_STUDIO_BUS *") long bus, @Nullable @NativeType("unsigned int *") IntBuffer exclusive, @Nullable @NativeType("unsigned int *") IntBuffer inclusive) {
        if (CHECKS) {
            checkSafe(exclusive, 1);
            checkSafe(inclusive, 1);
        }
        return $.Bus_GetCPUUsage(bus, memAddressSafe(exclusive), memAddressSafe(inclusive));
    }

    // --- [ FMOD_Studio_Bus_GetMemoryUsage ] ---

    /** {@code FMOD_RESULT FMOD_Studio_Bus_GetMemoryUsage(FMOD_STUDIO_BUS * bus, FMOD_STUDIO_MEMORY_USAGE * memoryusage)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Studio_Bus_GetMemoryUsage(@NativeType("FMOD_STUDIO_BUS *") long bus, @NativeType("FMOD_STUDIO_MEMORY_USAGE *") FMOD_STUDIO_MEMORY_USAGE memoryusage) {
        return $.Bus_GetMemoryUsage(bus, memoryusage.address());
    }

    // --- [ FMOD_Studio_VCA_IsValid ] ---

    /** {@code FMOD_BOOL FMOD_Studio_VCA_IsValid(FMOD_STUDIO_VCA * vca)} */
    public static @NativeType("FMOD_BOOL") int FMOD_Studio_VCA_IsValid(@NativeType("FMOD_STUDIO_VCA *") long vca) {
        return $.VCA_IsValid(vca);
    }

    // --- [ FMOD_Studio_VCA_GetID ] ---

    /** {@code FMOD_RESULT FMOD_Studio_VCA_GetID(FMOD_STUDIO_VCA * vca, FMOD_GUID * id)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Studio_VCA_GetID(@NativeType("FMOD_STUDIO_VCA *") long vca, @NativeType("FMOD_GUID *") FMOD_GUID id) {
        return $.VCA_GetID(vca, id.address());
    }

    // --- [ FMOD_Studio_VCA_GetPath ] ---

    /** {@code FMOD_RESULT FMOD_Studio_VCA_GetPath(FMOD_STUDIO_VCA * vca, char * path, int size, int * retrieved)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Studio_VCA_GetPath(@NativeType("FMOD_STUDIO_VCA *") long vca, @Nullable @NativeType("char *") ByteBuffer path, @Nullable @NativeType("int *") IntBuffer retrieved) {
        if (CHECKS) {
            checkSafe(retrieved, 1);
        }
        return $.VCA_GetPath(vca, memAddressSafe(path), remainingSafe(path), memAddressSafe(retrieved));
    }

    // --- [ FMOD_Studio_VCA_GetVolume ] ---

    /** {@code FMOD_RESULT FMOD_Studio_VCA_GetVolume(FMOD_STUDIO_VCA * vca, float * volume, float * finalvolume)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Studio_VCA_GetVolume(@NativeType("FMOD_STUDIO_VCA *") long vca, @Nullable @NativeType("float *") FloatBuffer volume, @Nullable @NativeType("float *") FloatBuffer finalvolume) {
        if (CHECKS) {
            checkSafe(volume, 1);
            checkSafe(finalvolume, 1);
        }
        return $.VCA_GetVolume(vca, memAddressSafe(volume), memAddressSafe(finalvolume));
    }

    // --- [ FMOD_Studio_VCA_SetVolume ] ---

    /** {@code FMOD_RESULT FMOD_Studio_VCA_SetVolume(FMOD_STUDIO_VCA * vca, float volume)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Studio_VCA_SetVolume(@NativeType("FMOD_STUDIO_VCA *") long vca, float volume) {
        return $.VCA_SetVolume(vca, volume);
    }

    // --- [ FMOD_Studio_Bank_IsValid ] ---

    /** {@code FMOD_BOOL FMOD_Studio_Bank_IsValid(FMOD_STUDIO_BANK * bank)} */
    public static @NativeType("FMOD_BOOL") int FMOD_Studio_Bank_IsValid(@NativeType("FMOD_STUDIO_BANK *") long bank) {
        return $.Bank_IsValid(bank);
    }

    // --- [ FMOD_Studio_Bank_GetID ] ---

    /** {@code FMOD_RESULT FMOD_Studio_Bank_GetID(FMOD_STUDIO_BANK * bank, FMOD_GUID * id)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Studio_Bank_GetID(@NativeType("FMOD_STUDIO_BANK *") long bank, @NativeType("FMOD_GUID *") FMOD_GUID id) {
        return $.Bank_GetID(bank, id.address());
    }

    // --- [ FMOD_Studio_Bank_GetPath ] ---

    /** {@code FMOD_RESULT FMOD_Studio_Bank_GetPath(FMOD_STUDIO_BANK * bank, char * path, int size, int * retrieved)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Studio_Bank_GetPath(@NativeType("FMOD_STUDIO_BANK *") long bank, @Nullable @NativeType("char *") ByteBuffer path, @Nullable @NativeType("int *") IntBuffer retrieved) {
        if (CHECKS) {
            checkSafe(retrieved, 1);
        }
        return $.Bank_GetPath(bank, memAddressSafe(path), remainingSafe(path), memAddressSafe(retrieved));
    }

    // --- [ FMOD_Studio_Bank_Unload ] ---

    /** {@code FMOD_RESULT FMOD_Studio_Bank_Unload(FMOD_STUDIO_BANK * bank)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Studio_Bank_Unload(@NativeType("FMOD_STUDIO_BANK *") long bank) {
        return $.Bank_Unload(bank);
    }

    // --- [ FMOD_Studio_Bank_LoadSampleData ] ---

    /** {@code FMOD_RESULT FMOD_Studio_Bank_LoadSampleData(FMOD_STUDIO_BANK * bank)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Studio_Bank_LoadSampleData(@NativeType("FMOD_STUDIO_BANK *") long bank) {
        return $.Bank_LoadSampleData(bank);
    }

    // --- [ FMOD_Studio_Bank_UnloadSampleData ] ---

    /** {@code FMOD_RESULT FMOD_Studio_Bank_UnloadSampleData(FMOD_STUDIO_BANK * bank)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Studio_Bank_UnloadSampleData(@NativeType("FMOD_STUDIO_BANK *") long bank) {
        return $.Bank_UnloadSampleData(bank);
    }

    // --- [ FMOD_Studio_Bank_GetLoadingState ] ---

    /** {@code FMOD_RESULT FMOD_Studio_Bank_GetLoadingState(FMOD_STUDIO_BANK * bank, FMOD_STUDIO_LOADING_STATE * state)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Studio_Bank_GetLoadingState(@NativeType("FMOD_STUDIO_BANK *") long bank, @NativeType("FMOD_STUDIO_LOADING_STATE *") IntBuffer state) {
        if (CHECKS) {
            check(state, 1);
        }
        return $.Bank_GetLoadingState(bank, memAddress(state));
    }

    // --- [ FMOD_Studio_Bank_GetSampleLoadingState ] ---

    /** {@code FMOD_RESULT FMOD_Studio_Bank_GetSampleLoadingState(FMOD_STUDIO_BANK * bank, FMOD_STUDIO_LOADING_STATE * state)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Studio_Bank_GetSampleLoadingState(@NativeType("FMOD_STUDIO_BANK *") long bank, @NativeType("FMOD_STUDIO_LOADING_STATE *") IntBuffer state) {
        if (CHECKS) {
            check(state, 1);
        }
        return $.Bank_GetSampleLoadingState(bank, memAddress(state));
    }

    // --- [ FMOD_Studio_Bank_GetStringCount ] ---

    /** {@code FMOD_RESULT FMOD_Studio_Bank_GetStringCount(FMOD_STUDIO_BANK * bank, int * count)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Studio_Bank_GetStringCount(@NativeType("FMOD_STUDIO_BANK *") long bank, @NativeType("int *") IntBuffer count) {
        if (CHECKS) {
            check(count, 1);
        }
        return $.Bank_GetStringCount(bank, memAddress(count));
    }

    // --- [ FMOD_Studio_Bank_GetStringInfo ] ---

    /** {@code FMOD_RESULT FMOD_Studio_Bank_GetStringInfo(FMOD_STUDIO_BANK * bank, int index, FMOD_GUID * id, char * path, int size, int * retrieved)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Studio_Bank_GetStringInfo(@NativeType("FMOD_STUDIO_BANK *") long bank, int index, @Nullable @NativeType("FMOD_GUID *") FMOD_GUID id, @Nullable @NativeType("char *") ByteBuffer path, @Nullable @NativeType("int *") IntBuffer retrieved) {
        if (CHECKS) {
            checkSafe(retrieved, 1);
        }
        return $.Bank_GetStringInfo(bank, index, memAddressSafe(id), memAddressSafe(path), remainingSafe(path), memAddressSafe(retrieved));
    }

    // --- [ FMOD_Studio_Bank_GetEventCount ] ---

    /** {@code FMOD_RESULT FMOD_Studio_Bank_GetEventCount(FMOD_STUDIO_BANK * bank, int * count)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Studio_Bank_GetEventCount(@NativeType("FMOD_STUDIO_BANK *") long bank, @NativeType("int *") IntBuffer count) {
        if (CHECKS) {
            check(count, 1);
        }
        return $.Bank_GetEventCount(bank, memAddress(count));
    }

    // --- [ FMOD_Studio_Bank_GetEventList ] ---

    /** {@code FMOD_RESULT FMOD_Studio_Bank_GetEventList(FMOD_STUDIO_BANK * bank, FMOD_STUDIO_EVENTDESCRIPTION ** array, int capacity, int * count)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Studio_Bank_GetEventList(@NativeType("FMOD_STUDIO_BANK *") long bank, @NativeType("FMOD_STUDIO_EVENTDESCRIPTION **") PointerBuffer array, @Nullable @NativeType("int *") IntBuffer count) {
        if (CHECKS) {
            checkSafe(count, 1);
        }
        return $.Bank_GetEventList(bank, memAddress(array), array.remaining(), memAddressSafe(count));
    }

    // --- [ FMOD_Studio_Bank_GetBusCount ] ---

    /** {@code FMOD_RESULT FMOD_Studio_Bank_GetBusCount(FMOD_STUDIO_BANK * bank, int * count)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Studio_Bank_GetBusCount(@NativeType("FMOD_STUDIO_BANK *") long bank, @NativeType("int *") IntBuffer count) {
        if (CHECKS) {
            check(count, 1);
        }
        return $.Bank_GetBusCount(bank, memAddress(count));
    }

    // --- [ FMOD_Studio_Bank_GetBusList ] ---

    /** {@code FMOD_RESULT FMOD_Studio_Bank_GetBusList(FMOD_STUDIO_BANK * bank, FMOD_STUDIO_BUS ** array, int capacity, int * count)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Studio_Bank_GetBusList(@NativeType("FMOD_STUDIO_BANK *") long bank, @NativeType("FMOD_STUDIO_BUS **") PointerBuffer array, @Nullable @NativeType("int *") IntBuffer count) {
        if (CHECKS) {
            checkSafe(count, 1);
        }
        return $.Bank_GetBusList(bank, memAddress(array), array.remaining(), memAddressSafe(count));
    }

    // --- [ FMOD_Studio_Bank_GetVCACount ] ---

    /** {@code FMOD_RESULT FMOD_Studio_Bank_GetVCACount(FMOD_STUDIO_BANK * bank, int * count)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Studio_Bank_GetVCACount(@NativeType("FMOD_STUDIO_BANK *") long bank, @NativeType("int *") IntBuffer count) {
        if (CHECKS) {
            check(count, 1);
        }
        return $.Bank_GetVCACount(bank, memAddress(count));
    }

    // --- [ FMOD_Studio_Bank_GetVCAList ] ---

    /** {@code FMOD_RESULT FMOD_Studio_Bank_GetVCAList(FMOD_STUDIO_BANK * bank, FMOD_STUDIO_VCA ** array, int capacity, int * count)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Studio_Bank_GetVCAList(@NativeType("FMOD_STUDIO_BANK *") long bank, @NativeType("FMOD_STUDIO_VCA **") PointerBuffer array, @NativeType("int *") IntBuffer count) {
        if (CHECKS) {
            check(count, 1);
        }
        return $.Bank_GetVCAList(bank, memAddress(array), array.remaining(), memAddress(count));
    }

    // --- [ FMOD_Studio_Bank_GetUserData ] ---

    /** {@code FMOD_RESULT FMOD_Studio_Bank_GetUserData(FMOD_STUDIO_BANK * bank, void ** userdata)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Studio_Bank_GetUserData(@NativeType("FMOD_STUDIO_BANK *") long bank, @NativeType("void **") PointerBuffer userdata) {
        if (CHECKS) {
            check(userdata, 1);
        }
        return $.Bank_GetUserData(bank, memAddress(userdata));
    }

    // --- [ FMOD_Studio_Bank_SetUserData ] ---

    /** {@code FMOD_RESULT FMOD_Studio_Bank_SetUserData(FMOD_STUDIO_BANK * bank, void * userdata)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Studio_Bank_SetUserData(@NativeType("FMOD_STUDIO_BANK *") long bank, @NativeType("void *") long userdata) {
        return $.Bank_SetUserData(bank, userdata);
    }

    // --- [ FMOD_Studio_CommandReplay_IsValid ] ---

    /** {@code FMOD_BOOL FMOD_Studio_CommandReplay_IsValid(FMOD_STUDIO_COMMANDREPLAY * replay)} */
    public static @NativeType("FMOD_BOOL") int FMOD_Studio_CommandReplay_IsValid(@NativeType("FMOD_STUDIO_COMMANDREPLAY *") long replay) {
        return $.CommandReplay_IsValid(replay);
    }

    // --- [ FMOD_Studio_CommandReplay_GetSystem ] ---

    /** {@code FMOD_RESULT FMOD_Studio_CommandReplay_GetSystem(FMOD_STUDIO_COMMANDREPLAY * replay, FMOD_STUDIO_SYSTEM ** system)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Studio_CommandReplay_GetSystem(@NativeType("FMOD_STUDIO_COMMANDREPLAY *") long replay, @NativeType("FMOD_STUDIO_SYSTEM **") PointerBuffer system) {
        if (CHECKS) {
            check(system, 1);
        }
        return $.CommandReplay_GetSystem(replay, memAddress(system));
    }

    // --- [ FMOD_Studio_CommandReplay_GetLength ] ---

    /** {@code FMOD_RESULT FMOD_Studio_CommandReplay_GetLength(FMOD_STUDIO_COMMANDREPLAY * replay, float * length)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Studio_CommandReplay_GetLength(@NativeType("FMOD_STUDIO_COMMANDREPLAY *") long replay, @NativeType("float *") FloatBuffer length) {
        if (CHECKS) {
            check(length, 1);
        }
        return $.CommandReplay_GetLength(replay, memAddress(length));
    }

    // --- [ FMOD_Studio_CommandReplay_GetCommandCount ] ---

    /** {@code FMOD_RESULT FMOD_Studio_CommandReplay_GetCommandCount(FMOD_STUDIO_COMMANDREPLAY * replay, int * count)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Studio_CommandReplay_GetCommandCount(@NativeType("FMOD_STUDIO_COMMANDREPLAY *") long replay, @NativeType("int *") IntBuffer count) {
        if (CHECKS) {
            check(count, 1);
        }
        return $.CommandReplay_GetCommandCount(replay, memAddress(count));
    }

    // --- [ FMOD_Studio_CommandReplay_GetCommandInfo ] ---

    /** {@code FMOD_RESULT FMOD_Studio_CommandReplay_GetCommandInfo(FMOD_STUDIO_COMMANDREPLAY * replay, int commandindex, FMOD_STUDIO_COMMAND_INFO * info)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Studio_CommandReplay_GetCommandInfo(@NativeType("FMOD_STUDIO_COMMANDREPLAY *") long replay, int commandindex, @NativeType("FMOD_STUDIO_COMMAND_INFO *") FMOD_STUDIO_COMMAND_INFO info) {
        return $.CommandReplay_GetCommandInfo(replay, commandindex, info.address());
    }

    // --- [ FMOD_Studio_CommandReplay_GetCommandString ] ---

    /** {@code FMOD_RESULT FMOD_Studio_CommandReplay_GetCommandString(FMOD_STUDIO_COMMANDREPLAY * replay, int commandindex, char * buffer, int length)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Studio_CommandReplay_GetCommandString(@NativeType("FMOD_STUDIO_COMMANDREPLAY *") long replay, int commandindex, @NativeType("char *") ByteBuffer buffer) {
        return $.CommandReplay_GetCommandString(replay, commandindex, memAddress(buffer), buffer.remaining());
    }

    // --- [ FMOD_Studio_CommandReplay_GetCommandAtTime ] ---

    /** {@code FMOD_RESULT FMOD_Studio_CommandReplay_GetCommandAtTime(FMOD_STUDIO_COMMANDREPLAY * replay, float time, int * commandindex)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Studio_CommandReplay_GetCommandAtTime(@NativeType("FMOD_STUDIO_COMMANDREPLAY *") long replay, float time, @NativeType("int *") IntBuffer commandindex) {
        if (CHECKS) {
            check(commandindex, 1);
        }
        return $.CommandReplay_GetCommandAtTime(replay, time, memAddress(commandindex));
    }

    // --- [ FMOD_Studio_CommandReplay_SetBankPath ] ---

    /** {@code FMOD_RESULT FMOD_Studio_CommandReplay_SetBankPath(FMOD_STUDIO_COMMANDREPLAY * replay, char const * bankPath)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Studio_CommandReplay_SetBankPath(@NativeType("FMOD_STUDIO_COMMANDREPLAY *") long replay, @NativeType("char const *") ByteBuffer bankPath) {
        if (CHECKS) {
            checkNT1(bankPath);
        }
        return $.CommandReplay_SetBankPath(replay, memAddress(bankPath));
    }

    /** {@code FMOD_RESULT FMOD_Studio_CommandReplay_SetBankPath(FMOD_STUDIO_COMMANDREPLAY * replay, char const * bankPath)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Studio_CommandReplay_SetBankPath(@NativeType("FMOD_STUDIO_COMMANDREPLAY *") long replay, @NativeType("char const *") CharSequence bankPath) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(bankPath, true);
            var bankPathEncoded = stack.getPointerAddress();
            return $.CommandReplay_SetBankPath(replay, bankPathEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ FMOD_Studio_CommandReplay_Start ] ---

    /** {@code FMOD_RESULT FMOD_Studio_CommandReplay_Start(FMOD_STUDIO_COMMANDREPLAY * replay)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Studio_CommandReplay_Start(@NativeType("FMOD_STUDIO_COMMANDREPLAY *") long replay) {
        return $.CommandReplay_Start(replay);
    }

    // --- [ FMOD_Studio_CommandReplay_Stop ] ---

    /** {@code FMOD_RESULT FMOD_Studio_CommandReplay_Stop(FMOD_STUDIO_COMMANDREPLAY * replay)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Studio_CommandReplay_Stop(@NativeType("FMOD_STUDIO_COMMANDREPLAY *") long replay) {
        return $.CommandReplay_Stop(replay);
    }

    // --- [ FMOD_Studio_CommandReplay_SeekToTime ] ---

    /** {@code FMOD_RESULT FMOD_Studio_CommandReplay_SeekToTime(FMOD_STUDIO_COMMANDREPLAY * replay, float time)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Studio_CommandReplay_SeekToTime(@NativeType("FMOD_STUDIO_COMMANDREPLAY *") long replay, float time) {
        return $.CommandReplay_SeekToTime(replay, time);
    }

    // --- [ FMOD_Studio_CommandReplay_SeekToCommand ] ---

    /** {@code FMOD_RESULT FMOD_Studio_CommandReplay_SeekToCommand(FMOD_STUDIO_COMMANDREPLAY * replay, int commandindex)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Studio_CommandReplay_SeekToCommand(@NativeType("FMOD_STUDIO_COMMANDREPLAY *") long replay, int commandindex) {
        return $.CommandReplay_SeekToCommand(replay, commandindex);
    }

    // --- [ FMOD_Studio_CommandReplay_GetPaused ] ---

    /** {@code FMOD_RESULT FMOD_Studio_CommandReplay_GetPaused(FMOD_STUDIO_COMMANDREPLAY * replay, FMOD_BOOL * paused)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Studio_CommandReplay_GetPaused(@NativeType("FMOD_STUDIO_COMMANDREPLAY *") long replay, @NativeType("FMOD_BOOL *") IntBuffer paused) {
        if (CHECKS) {
            check(paused, 1);
        }
        return $.CommandReplay_GetPaused(replay, memAddress(paused));
    }

    // --- [ FMOD_Studio_CommandReplay_SetPaused ] ---

    /** {@code FMOD_RESULT FMOD_Studio_CommandReplay_SetPaused(FMOD_STUDIO_COMMANDREPLAY * replay, FMOD_BOOL paused)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Studio_CommandReplay_SetPaused(@NativeType("FMOD_STUDIO_COMMANDREPLAY *") long replay, @NativeType("FMOD_BOOL") int paused) {
        return $.CommandReplay_SetPaused(replay, paused);
    }

    // --- [ FMOD_Studio_CommandReplay_GetPlaybackState ] ---

    /** {@code FMOD_RESULT FMOD_Studio_CommandReplay_GetPlaybackState(FMOD_STUDIO_COMMANDREPLAY * replay, FMOD_STUDIO_PLAYBACK_STATE * state)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Studio_CommandReplay_GetPlaybackState(@NativeType("FMOD_STUDIO_COMMANDREPLAY *") long replay, @NativeType("FMOD_STUDIO_PLAYBACK_STATE *") IntBuffer state) {
        if (CHECKS) {
            check(state, 1);
        }
        return $.CommandReplay_GetPlaybackState(replay, memAddress(state));
    }

    // --- [ FMOD_Studio_CommandReplay_GetCurrentCommand ] ---

    /** {@code FMOD_RESULT FMOD_Studio_CommandReplay_GetCurrentCommand(FMOD_STUDIO_COMMANDREPLAY * replay, int * commandindex, float * currenttime)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Studio_CommandReplay_GetCurrentCommand(@NativeType("FMOD_STUDIO_COMMANDREPLAY *") long replay, @Nullable @NativeType("int *") IntBuffer commandindex, @Nullable @NativeType("float *") FloatBuffer currenttime) {
        if (CHECKS) {
            checkSafe(commandindex, 1);
            checkSafe(currenttime, 1);
        }
        return $.CommandReplay_GetCurrentCommand(replay, memAddressSafe(commandindex), memAddressSafe(currenttime));
    }

    // --- [ FMOD_Studio_CommandReplay_Release ] ---

    /** {@code FMOD_RESULT FMOD_Studio_CommandReplay_Release(FMOD_STUDIO_COMMANDREPLAY * replay)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Studio_CommandReplay_Release(@NativeType("FMOD_STUDIO_COMMANDREPLAY *") long replay) {
        return $.CommandReplay_Release(replay);
    }

    // --- [ FMOD_Studio_CommandReplay_SetFrameCallback ] ---

    /** {@code FMOD_RESULT FMOD_Studio_CommandReplay_SetFrameCallback(FMOD_STUDIO_COMMANDREPLAY * replay, FMOD_STUDIO_COMMANDREPLAY_FRAME_CALLBACK callback)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Studio_CommandReplay_SetFrameCallback(@NativeType("FMOD_STUDIO_COMMANDREPLAY *") long replay, @Nullable FMOD_STUDIO_COMMANDREPLAY_FRAME_CALLBACK callback) {
        return $.CommandReplay_SetFrameCallback(replay, memAddressSafe(callback));
    }

    // --- [ FMOD_Studio_CommandReplay_SetLoadBankCallback ] ---

    /** {@code FMOD_RESULT FMOD_Studio_CommandReplay_SetLoadBankCallback(FMOD_STUDIO_COMMANDREPLAY * replay, FMOD_STUDIO_COMMANDREPLAY_LOAD_BANK_CALLBACK callback)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Studio_CommandReplay_SetLoadBankCallback(@NativeType("FMOD_STUDIO_COMMANDREPLAY *") long replay, @Nullable FMOD_STUDIO_COMMANDREPLAY_LOAD_BANK_CALLBACK callback) {
        return $.CommandReplay_SetLoadBankCallback(replay, memAddressSafe(callback));
    }

    // --- [ FMOD_Studio_CommandReplay_SetCreateInstanceCallback ] ---

    /** {@code FMOD_RESULT FMOD_Studio_CommandReplay_SetCreateInstanceCallback(FMOD_STUDIO_COMMANDREPLAY * replay, FMOD_STUDIO_COMMANDREPLAY_CREATE_INSTANCE_CALLBACK callback)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Studio_CommandReplay_SetCreateInstanceCallback(@NativeType("FMOD_STUDIO_COMMANDREPLAY *") long replay, @Nullable FMOD_STUDIO_COMMANDREPLAY_CREATE_INSTANCE_CALLBACK callback) {
        return $.CommandReplay_SetCreateInstanceCallback(replay, memAddressSafe(callback));
    }

    // --- [ FMOD_Studio_CommandReplay_GetUserData ] ---

    /** {@code FMOD_RESULT FMOD_Studio_CommandReplay_GetUserData(FMOD_STUDIO_COMMANDREPLAY * replay, void ** userdata)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Studio_CommandReplay_GetUserData(@NativeType("FMOD_STUDIO_COMMANDREPLAY *") long replay, @NativeType("void **") PointerBuffer userdata) {
        if (CHECKS) {
            check(userdata, 1);
        }
        return $.CommandReplay_GetUserData(replay, memAddress(userdata));
    }

    // --- [ FMOD_Studio_CommandReplay_SetUserData ] ---

    /** {@code FMOD_RESULT FMOD_Studio_CommandReplay_SetUserData(FMOD_STUDIO_COMMANDREPLAY * replay, void * userdata)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Studio_CommandReplay_SetUserData(@NativeType("FMOD_STUDIO_COMMANDREPLAY *") long replay, @NativeType("void *") long userdata) {
        return $.CommandReplay_SetUserData(replay, userdata);
    }

}