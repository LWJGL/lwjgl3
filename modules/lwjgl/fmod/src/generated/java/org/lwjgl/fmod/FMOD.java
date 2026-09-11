/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.fmod;

import org.jspecify.annotations.*;

import java.nio.*;

import org.lwjgl.*;
import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.APIUtil.*;
import static org.lwjgl.system.Checks.*;
import static org.lwjgl.system.MemoryStack.*;
import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

public class FMOD {

    private static final SharedLibrary FMOD = Library.loadNative(FMOD.class, "org.lwjgl.fmod", Configuration.FMOD_LIBRARY_NAME, "fmod");

    static final FFMConfig LIBRARY_CONFIG = apiGetFFMConfig(FMOD, FMODStudio.LazyInit.BINDER_CONFIG);

    public static final Binding $ = ffmGenerate(Binding.class, LIBRARY_CONFIG);

    @FFMPrefix("FMOD_")
    public interface Binding {
        int Memory_Initialize(@FFMNullable @FFMPointer long poolmem, int poollen, @FFMNullable @FFMPointer long useralloc, @FFMNullable @FFMPointer long userrealloc, @FFMNullable @FFMPointer long userfree, @FFMUnsigned int memtypeflags);
        int Memory_GetStats(@FFMNullable @FFMPointer long currentalloced, @FFMNullable @FFMPointer long maxalloced, int blocking);
        int Debug_Initialize(@FFMUnsigned int flags, @FFMUnsigned int mode, @FFMNullable @FFMPointer long callback, @FFMNullable @FFMPointer long filename);
        int File_SetDiskBusy(int busy);
        int File_GetDiskBusy(@FFMPointer long busy);
        int Thread_SetAttributes(@FFMUnsigned int type, long affinity, int priority, @FFMUnsigned int stacksize);
        int System_Create(@FFMPointer long system, @FFMUnsigned int headerversion);
        int System_Release(@FFMPointer long system);
        int System_SetOutput(@FFMPointer long system, @FFMUnsigned int output);
        int System_GetOutput(@FFMPointer long system, @FFMPointer long output);
        int System_GetNumDrivers(@FFMPointer long system, @FFMPointer long numdrivers);
        int System_GetDriverInfo(@FFMPointer long system, int id, @FFMNullable @FFMPointer long name, int namelen, @FFMNullable @FFMPointer long guid, @FFMNullable @FFMPointer long systemrate, @FFMNullable @FFMPointer long speakermode, @FFMNullable @FFMPointer long speakermodechannels);
        int System_SetDriver(@FFMPointer long system, int driver);
        int System_GetDriver(@FFMPointer long system, @FFMPointer long driver);
        int System_SetSoftwareChannels(@FFMPointer long system, int numsoftwarechannels);
        int System_GetSoftwareChannels(@FFMPointer long system, @FFMPointer long numsoftwarechannels);
        int System_SetSoftwareFormat(@FFMPointer long system, int samplerate, @FFMUnsigned int speakermode, int numrawspeakers);
        int System_GetSoftwareFormat(@FFMPointer long system, @FFMNullable @FFMPointer long samplerate, @FFMNullable @FFMPointer long speakermode, @FFMNullable @FFMPointer long numrawspeakers);
        int System_SetDSPBufferSize(@FFMPointer long system, @FFMUnsigned int bufferlength, int numbuffers);
        int System_GetDSPBufferSize(@FFMPointer long system, @FFMNullable @FFMPointer long bufferlength, @FFMNullable @FFMPointer long numbuffers);
        int System_SetFileSystem(@FFMPointer long system, @FFMNullable @FFMPointer long useropen, @FFMNullable @FFMPointer long userclose, @FFMNullable @FFMPointer long userread, @FFMNullable @FFMPointer long userseek, @FFMNullable @FFMPointer long userasyncread, @FFMNullable @FFMPointer long userasynccancel, int blockalign);
        int System_AttachFileSystem(@FFMPointer long system, @FFMNullable @FFMPointer long useropen, @FFMNullable @FFMPointer long userclose, @FFMNullable @FFMPointer long userread, @FFMNullable @FFMPointer long userseek);
        int System_SetAdvancedSettings(@FFMPointer long system, @FFMPointer long settings);
        int System_GetAdvancedSettings(@FFMPointer long system, @FFMPointer long settings);
        int System_SetCallback(@FFMPointer long system, @FFMPointer long callback, @FFMUnsigned int callbackmask);
        int System_SetPluginPath(@FFMPointer long system, @FFMPointer long path);
        int System_LoadPlugin(@FFMPointer long system, @FFMPointer long filename, @FFMPointer long handle, @FFMUnsigned int priority);
        int System_UnloadPlugin(@FFMPointer long system, @FFMUnsigned int handle);
        int System_GetNumNestedPlugins(@FFMPointer long system, @FFMUnsigned int handle, @FFMPointer long count);
        int System_GetNestedPlugin(@FFMPointer long system, @FFMUnsigned int handle, int index, @FFMPointer long nestedhandle);
        int System_GetNumPlugins(@FFMPointer long system, @FFMUnsigned int plugintype, @FFMPointer long numplugins);
        int System_GetPluginHandle(@FFMPointer long system, @FFMUnsigned int plugintype, int index, @FFMPointer long handle);
        int System_GetPluginInfo(@FFMPointer long system, @FFMUnsigned int handle, @FFMNullable @FFMPointer long plugintype, @FFMNullable @FFMPointer long name, int namelen, @FFMNullable @FFMPointer long version);
        int System_SetOutputByPlugin(@FFMPointer long system, @FFMUnsigned int handle);
        int System_GetOutputByPlugin(@FFMPointer long system, @FFMPointer long handle);
        int System_CreateDSPByPlugin(@FFMPointer long system, @FFMUnsigned int handle, @FFMPointer long dsp);
        int System_GetDSPInfoByPlugin(@FFMPointer long system, @FFMUnsigned int handle, @FFMPointer long description);
        int System_RegisterCodec(@FFMPointer long system, @FFMPointer long description, @FFMPointer long handle, @FFMUnsigned int priority);
        int System_RegisterDSP(@FFMPointer long system, @FFMPointer long description, @FFMPointer long handle);
        int System_RegisterOutput(@FFMPointer long system, @FFMPointer long description, @FFMPointer long handle);
        int System_Init(@FFMPointer long system, int maxchannels, @FFMUnsigned int flags, @FFMNullable @FFMPointer long extradriverdata);
        int System_Close(@FFMPointer long system);
        int System_Update(@FFMPointer long system);
        int System_SetSpeakerPosition(@FFMPointer long system, int speaker, float x, float y, int active);
        int System_GetSpeakerPosition(@FFMPointer long system, int speaker, @FFMNullable @FFMPointer long x, @FFMNullable @FFMPointer long y, @FFMNullable @FFMPointer long active);
        int System_SetStreamBufferSize(@FFMPointer long system, @FFMUnsigned int filebuffersize, @FFMUnsigned int filebuffersizetype);
        int System_GetStreamBufferSize(@FFMPointer long system, @FFMNullable @FFMPointer long filebuffersize, @FFMNullable @FFMPointer long filebuffersizetype);
        int System_Set3DSettings(@FFMPointer long system, float dopplerscale, float distancefactor, float rolloffscale);
        int System_Get3DSettings(@FFMPointer long system, @FFMNullable @FFMPointer long dopplerscale, @FFMNullable @FFMPointer long distancefactor, @FFMNullable @FFMPointer long rolloffscale);
        int System_Set3DNumListeners(@FFMPointer long system, int numlisteners);
        int System_Get3DNumListeners(@FFMPointer long system, @FFMPointer long numlisteners);
        int System_Set3DListenerAttributes(@FFMPointer long system, int listener, @FFMNullable @FFMPointer long pos, @FFMNullable @FFMPointer long vel, @FFMNullable @FFMPointer long forward, @FFMNullable @FFMPointer long up);
        int System_Get3DListenerAttributes(@FFMPointer long system, int listener, @FFMNullable @FFMPointer long pos, @FFMNullable @FFMPointer long vel, @FFMNullable @FFMPointer long forward, @FFMNullable @FFMPointer long up);
        int System_Set3DRolloffCallback(@FFMPointer long system, @FFMPointer long callback);
        int System_MixerSuspend(@FFMPointer long system);
        int System_MixerResume(@FFMPointer long system);
        int System_GetDefaultMixMatrix(@FFMPointer long system, @FFMUnsigned int sourcespeakermode, @FFMUnsigned int targetspeakermode, @FFMPointer long matrix, int matrixhop);
        int System_GetSpeakerModeChannels(@FFMPointer long system, @FFMUnsigned int mode, @FFMPointer long channels);
        int System_GetVersion(@FFMPointer long system, @FFMPointer long version, @FFMPointer long buildnumber);
        int System_GetOutputHandle(@FFMPointer long system, @FFMPointer long handle);
        int System_GetChannelsPlaying(@FFMPointer long system, @FFMNullable @FFMPointer long channels, @FFMNullable @FFMPointer long realchannels);
        int System_GetCPUUsage(@FFMPointer long system, @FFMPointer long usage);
        int System_GetFileUsage(@FFMPointer long system, @FFMNullable @FFMPointer long sampleBytesRead, @FFMNullable @FFMPointer long streamBytesRead, @FFMNullable @FFMPointer long otherBytesRead);
        int System_CreateSound(@FFMPointer long system, @FFMPointer long name_or_data, @FFMUnsigned int mode, @FFMNullable @FFMPointer long exinfo, @FFMPointer long sound);
        int System_CreateStream(@FFMPointer long system, @FFMPointer long name_or_data, @FFMUnsigned int mode, @FFMNullable @FFMPointer long exinfo, @FFMPointer long sound);
        int System_CreateDSP(@FFMPointer long system, @FFMPointer long description, @FFMPointer long dsp);
        int System_CreateDSPByType(@FFMPointer long system, @FFMUnsigned int type, @FFMPointer long dsp);
        int System_CreateDSPConnection(@FFMPointer long system, @FFMUnsigned int type, @FFMPointer long connection);
        int System_CreateChannelGroup(@FFMPointer long system, @FFMNullable @FFMPointer long name, @FFMPointer long channelgroup);
        int System_CreateSoundGroup(@FFMPointer long system, @FFMPointer long name, @FFMPointer long soundgroup);
        int System_CreateReverb3D(@FFMPointer long system, @FFMPointer long reverb);
        int System_PlaySound(@FFMPointer long system, @FFMPointer long sound, @FFMNullable @FFMPointer long channelgroup, int paused, @FFMNullable @FFMPointer long channel);
        int System_PlayDSP(@FFMPointer long system, @FFMPointer long dsp, @FFMNullable @FFMPointer long channelgroup, int paused, @FFMNullable @FFMPointer long channel);
        int System_GetChannel(@FFMPointer long system, int channelid, @FFMPointer long channel);
        int System_GetDSPInfoByType(@FFMPointer long system, @FFMUnsigned int type, @FFMPointer long description);
        int System_GetMasterChannelGroup(@FFMPointer long system, @FFMPointer long channelgroup);
        int System_GetMasterSoundGroup(@FFMPointer long system, @FFMPointer long soundgroup);
        int System_AttachChannelGroupToPort(@FFMPointer long system, @FFMUnsigned int portType, long portIndex, @FFMPointer long channelgroup, int passThru);
        int System_DetachChannelGroupFromPort(@FFMPointer long system, @FFMPointer long channelgroup);
        int System_SetReverbProperties(@FFMPointer long system, int instance, @FFMNullable @FFMPointer long prop);
        int System_GetReverbProperties(@FFMPointer long system, int instance, @FFMPointer long prop);
        int System_LockDSP(@FFMPointer long system);
        int System_UnlockDSP(@FFMPointer long system);
        int System_GetRecordNumDrivers(@FFMPointer long system, @FFMNullable @FFMPointer long numdrivers, @FFMNullable @FFMPointer long numconnected);
        int System_GetRecordDriverInfo(@FFMPointer long system, int id, @FFMNullable @FFMPointer long name, int namelen, @FFMNullable @FFMPointer long guid, @FFMNullable @FFMPointer long systemrate, @FFMNullable @FFMPointer long speakermode, @FFMNullable @FFMPointer long speakermodechannels, @FFMNullable @FFMPointer long state);
        int System_GetRecordPosition(@FFMPointer long system, int id, @FFMPointer long position);
        int System_RecordStart(@FFMPointer long system, int id, @FFMPointer long sound, int loop);
        int System_RecordStop(@FFMPointer long system, int id);
        int System_IsRecording(@FFMPointer long system, int id, @FFMNullable @FFMPointer long recording);
        int System_CreateGeometry(@FFMPointer long system, int maxpolygons, int maxvertices, @FFMPointer long geometry);
        int System_SetGeometrySettings(@FFMPointer long system, float maxworldsize);
        int System_GetGeometrySettings(@FFMPointer long system, @FFMPointer long maxworldsize);
        int System_LoadGeometry(@FFMPointer long system, @FFMPointer long data, int datasize, @FFMPointer long geometry);
        int System_GetGeometryOcclusion(@FFMPointer long system, @FFMPointer long listener, @FFMPointer long source, @FFMNullable @FFMPointer long direct, @FFMNullable @FFMPointer long reverb);
        int System_SetNetworkProxy(@FFMPointer long system, @FFMPointer long proxy);
        int System_GetNetworkProxy(@FFMPointer long system, @FFMPointer long proxy, int proxylen);
        int System_SetNetworkTimeout(@FFMPointer long system, int timeout);
        int System_GetNetworkTimeout(@FFMPointer long system, @FFMPointer long timeout);
        int System_SetUserData(@FFMPointer long system, @FFMPointer long userdata);
        int System_GetUserData(@FFMPointer long system, @FFMPointer long userdata);
        int Sound_Release(@FFMPointer long sound);
        int Sound_GetSystemObject(@FFMPointer long sound, @FFMPointer long system);
        int Sound_Lock(@FFMPointer long sound, @FFMUnsigned int offset, @FFMUnsigned int length, @FFMPointer long ptr1, @FFMPointer long ptr2, @FFMPointer long len1, @FFMPointer long len2);
        int Sound_Unlock(@FFMPointer long sound, @FFMPointer long ptr1, @FFMPointer long ptr2, @FFMUnsigned int len1, @FFMUnsigned int len2);
        int Sound_SetDefaults(@FFMPointer long sound, float frequency, int priority);
        int Sound_GetDefaults(@FFMPointer long sound, @FFMNullable @FFMPointer long frequency, @FFMNullable @FFMPointer long priority);
        int Sound_Set3DMinMaxDistance(@FFMPointer long sound, float min, float max);
        int Sound_Get3DMinMaxDistance(@FFMPointer long sound, @FFMNullable @FFMPointer long min, @FFMNullable @FFMPointer long max);
        int Sound_Set3DConeSettings(@FFMPointer long sound, float insideconeangle, float outsideconeangle, float outsidevolume);
        int Sound_Get3DConeSettings(@FFMPointer long sound, @FFMNullable @FFMPointer long insideconeangle, @FFMNullable @FFMPointer long outsideconeangle, @FFMNullable @FFMPointer long outsidevolume);
        int Sound_Set3DCustomRolloff(@FFMPointer long sound, @FFMPointer long points, int numpoints);
        int Sound_Get3DCustomRolloff(@FFMPointer long sound, @FFMNullable @FFMPointer long points, @FFMNullable @FFMPointer long numpoints);
        int Sound_GetSubSound(@FFMPointer long sound, int index, @FFMPointer long subsound);
        int Sound_GetSubSoundParent(@FFMPointer long sound, @FFMPointer long parentsound);
        int Sound_GetName(@FFMPointer long sound, @FFMPointer long name, int namelen);
        int Sound_GetLength(@FFMPointer long sound, @FFMPointer long length, @FFMUnsigned int lengthtype);
        int Sound_GetFormat(@FFMPointer long sound, @FFMNullable @FFMPointer long type, @FFMNullable @FFMPointer long format, @FFMNullable @FFMPointer long channels, @FFMNullable @FFMPointer long bits);
        int Sound_GetNumSubSounds(@FFMPointer long sound, @FFMPointer long numsubsounds);
        int Sound_GetNumTags(@FFMPointer long sound, @FFMNullable @FFMPointer long numtags, @FFMNullable @FFMPointer long numtagsupdated);
        int Sound_GetTag(@FFMPointer long sound, @FFMPointer long name, int index, @FFMPointer long tag);
        int Sound_GetOpenState(@FFMPointer long sound, @FFMNullable @FFMPointer long openstate, @FFMNullable @FFMPointer long percentbuffered, @FFMNullable @FFMPointer long starving, @FFMNullable @FFMPointer long diskbusy);
        int Sound_ReadData(@FFMPointer long sound, @FFMPointer long buffer, @FFMUnsigned int length, @FFMNullable @FFMPointer long read);
        int Sound_SeekData(@FFMPointer long sound, @FFMUnsigned int pcm);
        int Sound_SetSoundGroup(@FFMPointer long sound, @FFMPointer long soundgroup);
        int Sound_GetSoundGroup(@FFMPointer long sound, @FFMPointer long soundgroup);
        int Sound_GetNumSyncPoints(@FFMPointer long sound, @FFMPointer long numsyncpoints);
        int Sound_GetSyncPoint(@FFMPointer long sound, int index, @FFMPointer long point);
        int Sound_GetSyncPointInfo(@FFMPointer long sound, @FFMPointer long point, @FFMPointer long name, int namelen, @FFMNullable @FFMPointer long offset, @FFMUnsigned int offsettype);
        int Sound_AddSyncPoint(@FFMPointer long sound, @FFMUnsigned int offset, @FFMUnsigned int offsettype, @FFMPointer long name, @FFMNullable @FFMPointer long point);
        int Sound_DeleteSyncPoint(@FFMPointer long sound, @FFMPointer long point);
        int Sound_SetMode(@FFMPointer long sound, @FFMUnsigned int mode);
        int Sound_GetMode(@FFMPointer long sound, @FFMPointer long mode);
        int Sound_SetLoopCount(@FFMPointer long sound, int loopcount);
        int Sound_GetLoopCount(@FFMPointer long sound, @FFMPointer long loopcount);
        int Sound_SetLoopPoints(@FFMPointer long sound, @FFMUnsigned int loopstart, @FFMUnsigned int loopstarttype, @FFMUnsigned int loopend, @FFMUnsigned int loopendtype);
        int Sound_GetLoopPoints(@FFMPointer long sound, @FFMNullable @FFMPointer long loopstart, @FFMUnsigned int loopstarttype, @FFMNullable @FFMPointer long loopend, @FFMUnsigned int loopendtype);
        int Sound_GetMusicNumChannels(@FFMPointer long sound, @FFMPointer long numchannels);
        int Sound_SetMusicChannelVolume(@FFMPointer long sound, int channel, float volume);
        int Sound_GetMusicChannelVolume(@FFMPointer long sound, int channel, @FFMPointer long volume);
        int Sound_SetMusicSpeed(@FFMPointer long sound, float speed);
        int Sound_GetMusicSpeed(@FFMPointer long sound, @FFMPointer long speed);
        int Sound_SetUserData(@FFMPointer long sound, @FFMNullable @FFMPointer long userdata);
        int Sound_GetUserData(@FFMPointer long sound, @FFMPointer long userdata);
        int Channel_GetSystemObject(@FFMPointer long channel, @FFMPointer long system);
        int Channel_Stop(@FFMPointer long channel);
        int Channel_SetPaused(@FFMPointer long channel, int paused);
        int Channel_GetPaused(@FFMPointer long channel, @FFMPointer long paused);
        int Channel_SetVolume(@FFMPointer long channel, float volume);
        int Channel_GetVolume(@FFMPointer long channel, @FFMPointer long volume);
        int Channel_SetVolumeRamp(@FFMPointer long channel, int ramp);
        int Channel_GetVolumeRamp(@FFMPointer long channel, @FFMPointer long ramp);
        int Channel_GetAudibility(@FFMPointer long channel, @FFMPointer long audibility);
        int Channel_SetPitch(@FFMPointer long channel, float pitch);
        int Channel_GetPitch(@FFMPointer long channel, @FFMPointer long pitch);
        int Channel_SetMute(@FFMPointer long channel, int mute);
        int Channel_GetMute(@FFMPointer long channel, @FFMPointer long mute);
        int Channel_SetReverbProperties(@FFMPointer long channel, int instance, float wet);
        int Channel_GetReverbProperties(@FFMPointer long channel, int instance, @FFMPointer long wet);
        int Channel_SetLowPassGain(@FFMPointer long channel, float gain);
        int Channel_GetLowPassGain(@FFMPointer long channel, @FFMPointer long gain);
        int Channel_SetMode(@FFMPointer long channel, @FFMUnsigned int mode);
        int Channel_GetMode(@FFMPointer long channel, @FFMPointer long mode);
        int Channel_SetCallback(@FFMPointer long channel, @FFMNullable @FFMPointer long callback);
        int Channel_IsPlaying(@FFMPointer long channel, @FFMPointer long isplaying);
        int Channel_SetPan(@FFMPointer long channel, float pan);
        int Channel_SetMixLevelsOutput(@FFMPointer long channel, float frontleft, float frontright, float center, float lfe, float surroundleft, float surroundright, float backleft, float backright);
        int Channel_SetMixLevelsInput(@FFMPointer long channel, @FFMPointer long levels, int numlevels);
        int Channel_SetMixMatrix(@FFMPointer long channel, @FFMNullable @FFMPointer long matrix, int outchannels, int inchannels, int inchannel_hop);
        int Channel_GetMixMatrix(@FFMPointer long channel, @FFMNullable @FFMPointer long matrix, @FFMNullable @FFMPointer long outchannels, @FFMNullable @FFMPointer long inchannels, int inchannel_hop);
        int Channel_GetDSPClock(@FFMPointer long channel, @FFMNullable @FFMPointer long dspclock, @FFMNullable @FFMPointer long parentclock);
        int Channel_SetDelay(@FFMPointer long channel, long dspclock_start, long dspclock_end, int stopchannels);
        int Channel_GetDelay(@FFMPointer long channel, @FFMNullable @FFMPointer long dspclock_start, @FFMNullable @FFMPointer long dspclock_end, @FFMNullable @FFMPointer long stopchannels);
        int Channel_AddFadePoint(@FFMPointer long channel, long dspclock, float volume);
        int Channel_SetFadePointRamp(@FFMPointer long channel, long dspclock, float volume);
        int Channel_RemoveFadePoints(@FFMPointer long channel, long dspclock_start, long dspclock_end);
        int Channel_GetFadePoints(@FFMPointer long channel, @FFMPointer long numpoints, @FFMNullable @FFMPointer long point_dspclock, @FFMNullable @FFMPointer long point_volume);
        int Channel_GetDSP(@FFMPointer long channel, int index, @FFMPointer long dsp);
        int Channel_AddDSP(@FFMPointer long channel, int index, @FFMPointer long dsp);
        int Channel_RemoveDSP(@FFMPointer long channel, @FFMPointer long dsp);
        int Channel_GetNumDSPs(@FFMPointer long channel, @FFMPointer long numdsps);
        int Channel_SetDSPIndex(@FFMPointer long channel, @FFMPointer long dsp, int index);
        int Channel_GetDSPIndex(@FFMPointer long channel, @FFMPointer long dsp, @FFMPointer long index);
        int Channel_Set3DAttributes(@FFMPointer long channel, @FFMNullable @FFMPointer long pos, @FFMNullable @FFMPointer long vel);
        int Channel_Get3DAttributes(@FFMPointer long channel, @FFMNullable @FFMPointer long pos, @FFMNullable @FFMPointer long vel);
        int Channel_Set3DMinMaxDistance(@FFMPointer long channel, float mindistance, float maxdistance);
        int Channel_Get3DMinMaxDistance(@FFMPointer long channel, @FFMNullable @FFMPointer long mindistance, @FFMNullable @FFMPointer long maxdistance);
        int Channel_Set3DConeSettings(@FFMPointer long channel, float insideconeangle, float outsideconeangle, float outsidevolume);
        int Channel_Get3DConeSettings(@FFMPointer long channel, @FFMNullable @FFMPointer long insideconeangle, @FFMNullable @FFMPointer long outsideconeangle, @FFMNullable @FFMPointer long outsidevolume);
        int Channel_Set3DConeOrientation(@FFMPointer long channel, @FFMPointer long orientation);
        int Channel_Get3DConeOrientation(@FFMPointer long channel, @FFMPointer long orientation);
        int Channel_Set3DCustomRolloff(@FFMPointer long channel, @FFMPointer long points, int numpoints);
        int Channel_Get3DCustomRolloff(@FFMPointer long channel, @FFMNullable @FFMPointer long points, @FFMNullable @FFMPointer long numpoints);
        int Channel_Set3DOcclusion(@FFMPointer long channel, float directocclusion, float reverbocclusion);
        int Channel_Get3DOcclusion(@FFMPointer long channel, @FFMNullable @FFMPointer long directocclusion, @FFMNullable @FFMPointer long reverbocclusion);
        int Channel_Set3DSpread(@FFMPointer long channel, float angle);
        int Channel_Get3DSpread(@FFMPointer long channel, @FFMPointer long angle);
        int Channel_Set3DLevel(@FFMPointer long channel, float level);
        int Channel_Get3DLevel(@FFMPointer long channel, @FFMPointer long level);
        int Channel_Set3DDopplerLevel(@FFMPointer long channel, float level);
        int Channel_Get3DDopplerLevel(@FFMPointer long channel, @FFMPointer long level);
        int Channel_Set3DDistanceFilter(@FFMPointer long channel, int custom, float customLevel, float centerFreq);
        int Channel_Get3DDistanceFilter(@FFMPointer long channel, @FFMNullable @FFMPointer long custom, @FFMNullable @FFMPointer long customLevel, @FFMNullable @FFMPointer long centerFreq);
        int Channel_SetUserData(@FFMPointer long channel, @FFMNullable @FFMPointer long userdata);
        int Channel_GetUserData(@FFMPointer long channel, @FFMPointer long userdata);
        int Channel_SetFrequency(@FFMPointer long channel, float frequency);
        int Channel_GetFrequency(@FFMPointer long channel, @FFMPointer long frequency);
        int Channel_SetPriority(@FFMPointer long channel, int priority);
        int Channel_GetPriority(@FFMPointer long channel, @FFMPointer long priority);
        int Channel_SetPosition(@FFMPointer long channel, @FFMUnsigned int position, @FFMUnsigned int postype);
        int Channel_GetPosition(@FFMPointer long channel, @FFMPointer long position, @FFMUnsigned int postype);
        int Channel_SetChannelGroup(@FFMPointer long channel, @FFMPointer long channelgroup);
        int Channel_GetChannelGroup(@FFMPointer long channel, @FFMPointer long channelgroup);
        int Channel_SetLoopCount(@FFMPointer long channel, int loopcount);
        int Channel_GetLoopCount(@FFMPointer long channel, @FFMPointer long loopcount);
        int Channel_SetLoopPoints(@FFMPointer long channel, @FFMUnsigned int loopstart, @FFMUnsigned int loopstarttype, @FFMUnsigned int loopend, @FFMUnsigned int loopendtype);
        int Channel_GetLoopPoints(@FFMPointer long channel, @FFMNullable @FFMPointer long loopstart, @FFMUnsigned int loopstarttype, @FFMNullable @FFMPointer long loopend, @FFMUnsigned int loopendtype);
        int Channel_IsVirtual(@FFMPointer long channel, @FFMPointer long isvirtual);
        int Channel_GetCurrentSound(@FFMPointer long channel, @FFMPointer long sound);
        int Channel_GetIndex(@FFMPointer long channel, @FFMPointer long index);
        int ChannelGroup_GetSystemObject(@FFMPointer long channelgroup, @FFMPointer long system);
        int ChannelGroup_Stop(@FFMPointer long channelgroup);
        int ChannelGroup_SetPaused(@FFMPointer long channelgroup, int paused);
        int ChannelGroup_GetPaused(@FFMPointer long channelgroup, @FFMPointer long paused);
        int ChannelGroup_SetVolume(@FFMPointer long channelgroup, float volume);
        int ChannelGroup_GetVolume(@FFMPointer long channelgroup, @FFMPointer long volume);
        int ChannelGroup_SetVolumeRamp(@FFMPointer long channelgroup, int ramp);
        int ChannelGroup_GetVolumeRamp(@FFMPointer long channelgroup, @FFMPointer long ramp);
        int ChannelGroup_GetAudibility(@FFMPointer long channelgroup, @FFMPointer long audibility);
        int ChannelGroup_SetPitch(@FFMPointer long channelgroup, float pitch);
        int ChannelGroup_GetPitch(@FFMPointer long channelgroup, @FFMPointer long pitch);
        int ChannelGroup_SetMute(@FFMPointer long channelgroup, int mute);
        int ChannelGroup_GetMute(@FFMPointer long channelgroup, @FFMPointer long mute);
        int ChannelGroup_SetReverbProperties(@FFMPointer long channelgroup, int instance, float wet);
        int ChannelGroup_GetReverbProperties(@FFMPointer long channelgroup, int instance, @FFMPointer long wet);
        int ChannelGroup_SetLowPassGain(@FFMPointer long channelgroup, float gain);
        int ChannelGroup_GetLowPassGain(@FFMPointer long channelgroup, @FFMPointer long gain);
        int ChannelGroup_SetMode(@FFMPointer long channelgroup, @FFMUnsigned int mode);
        int ChannelGroup_GetMode(@FFMPointer long channelgroup, @FFMPointer long mode);
        int ChannelGroup_SetCallback(@FFMPointer long channelgroup, @FFMNullable @FFMPointer long callback);
        int ChannelGroup_IsPlaying(@FFMPointer long channelgroup, @FFMPointer long isplaying);
        int ChannelGroup_SetPan(@FFMPointer long channelgroup, float pan);
        int ChannelGroup_SetMixLevelsOutput(@FFMPointer long channelgroup, float frontleft, float frontright, float center, float lfe, float surroundleft, float surroundright, float backleft, float backright);
        int ChannelGroup_SetMixLevelsInput(@FFMPointer long channelgroup, @FFMPointer long levels, int numlevels);
        int ChannelGroup_SetMixMatrix(@FFMPointer long channelgroup, @FFMNullable @FFMPointer long matrix, int outchannels, int inchannels, int inchannel_hop);
        int ChannelGroup_GetMixMatrix(@FFMPointer long channelgroup, @FFMNullable @FFMPointer long matrix, @FFMNullable @FFMPointer long outchannels, @FFMNullable @FFMPointer long inchannels, int inchannel_hop);
        int ChannelGroup_GetDSPClock(@FFMPointer long channelgroup, @FFMNullable @FFMPointer long dspclock, @FFMNullable @FFMPointer long parentclock);
        int ChannelGroup_SetDelay(@FFMPointer long channelgroup, long dspclock_start, long dspclock_end, int stopchannels);
        int ChannelGroup_GetDelay(@FFMPointer long channelgroup, @FFMNullable @FFMPointer long dspclock_start, @FFMNullable @FFMPointer long dspclock_end, @FFMNullable @FFMPointer long stopchannels);
        int ChannelGroup_AddFadePoint(@FFMPointer long channelgroup, long dspclock, float volume);
        int ChannelGroup_SetFadePointRamp(@FFMPointer long channelgroup, long dspclock, float volume);
        int ChannelGroup_RemoveFadePoints(@FFMPointer long channelgroup, long dspclock_start, long dspclock_end);
        int ChannelGroup_GetFadePoints(@FFMPointer long channelgroup, @FFMPointer long numpoints, @FFMNullable @FFMPointer long point_dspclock, @FFMNullable @FFMPointer long point_volume);
        int ChannelGroup_GetDSP(@FFMPointer long channelgroup, int index, @FFMPointer long dsp);
        int ChannelGroup_AddDSP(@FFMPointer long channelgroup, int index, @FFMPointer long dsp);
        int ChannelGroup_RemoveDSP(@FFMPointer long channelgroup, @FFMPointer long dsp);
        int ChannelGroup_GetNumDSPs(@FFMPointer long channelgroup, @FFMPointer long numdsps);
        int ChannelGroup_SetDSPIndex(@FFMPointer long channelgroup, @FFMPointer long dsp, int index);
        int ChannelGroup_GetDSPIndex(@FFMPointer long channelgroup, @FFMPointer long dsp, @FFMPointer long index);
        int ChannelGroup_Set3DAttributes(@FFMPointer long channelgroup, @FFMNullable @FFMPointer long pos, @FFMNullable @FFMPointer long vel);
        int ChannelGroup_Get3DAttributes(@FFMPointer long channelgroup, @FFMNullable @FFMPointer long pos, @FFMNullable @FFMPointer long vel);
        int ChannelGroup_Set3DMinMaxDistance(@FFMPointer long channelgroup, float mindistance, float maxdistance);
        int ChannelGroup_Get3DMinMaxDistance(@FFMPointer long channelgroup, @FFMNullable @FFMPointer long mindistance, @FFMNullable @FFMPointer long maxdistance);
        int ChannelGroup_Set3DConeSettings(@FFMPointer long channelgroup, float insideconeangle, float outsideconeangle, float outsidevolume);
        int ChannelGroup_Get3DConeSettings(@FFMPointer long channelgroup, @FFMNullable @FFMPointer long insideconeangle, @FFMNullable @FFMPointer long outsideconeangle, @FFMNullable @FFMPointer long outsidevolume);
        int ChannelGroup_Set3DConeOrientation(@FFMPointer long channelgroup, @FFMPointer long orientation);
        int ChannelGroup_Get3DConeOrientation(@FFMPointer long channelgroup, @FFMPointer long orientation);
        int ChannelGroup_Set3DCustomRolloff(@FFMPointer long channelgroup, @FFMPointer long points, int numpoints);
        int ChannelGroup_Get3DCustomRolloff(@FFMPointer long channelgroup, @FFMNullable @FFMPointer long points, @FFMNullable @FFMPointer long numpoints);
        int ChannelGroup_Set3DOcclusion(@FFMPointer long channelgroup, float directocclusion, float reverbocclusion);
        int ChannelGroup_Get3DOcclusion(@FFMPointer long channelgroup, @FFMNullable @FFMPointer long directocclusion, @FFMNullable @FFMPointer long reverbocclusion);
        int ChannelGroup_Set3DSpread(@FFMPointer long channelgroup, float angle);
        int ChannelGroup_Get3DSpread(@FFMPointer long channelgroup, @FFMPointer long angle);
        int ChannelGroup_Set3DLevel(@FFMPointer long channelgroup, float level);
        int ChannelGroup_Get3DLevel(@FFMPointer long channelgroup, @FFMPointer long level);
        int ChannelGroup_Set3DDopplerLevel(@FFMPointer long channelgroup, float level);
        int ChannelGroup_Get3DDopplerLevel(@FFMPointer long channelgroup, @FFMPointer long level);
        int ChannelGroup_Set3DDistanceFilter(@FFMPointer long channelgroup, int custom, float customLevel, float centerFreq);
        int ChannelGroup_Get3DDistanceFilter(@FFMPointer long channelgroup, @FFMNullable @FFMPointer long custom, @FFMNullable @FFMPointer long customLevel, @FFMNullable @FFMPointer long centerFreq);
        int ChannelGroup_SetUserData(@FFMPointer long channelgroup, @FFMNullable @FFMPointer long userdata);
        int ChannelGroup_GetUserData(@FFMPointer long channelgroup, @FFMPointer long userdata);
        int ChannelGroup_Release(@FFMPointer long channelgroup);
        int ChannelGroup_AddGroup(@FFMPointer long channelgroup, @FFMPointer long group, int propagatedspclock, @FFMNullable @FFMPointer long connection);
        int ChannelGroup_GetNumGroups(@FFMPointer long channelgroup, @FFMPointer long numgroups);
        int ChannelGroup_GetGroup(@FFMPointer long channelgroup, int index, @FFMPointer long group);
        int ChannelGroup_GetParentGroup(@FFMPointer long channelgroup, @FFMPointer long group);
        int ChannelGroup_GetName(@FFMPointer long channelgroup, @FFMPointer long name, int namelen);
        int ChannelGroup_GetNumChannels(@FFMPointer long channelgroup, @FFMPointer long numchannels);
        int ChannelGroup_GetChannel(@FFMPointer long channelgroup, int index, @FFMPointer long channel);
        int SoundGroup_Release(@FFMPointer long soundgroup);
        int SoundGroup_GetSystemObject(@FFMPointer long soundgroup, @FFMPointer long system);
        int SoundGroup_SetMaxAudible(@FFMPointer long soundgroup, int maxaudible);
        int SoundGroup_GetMaxAudible(@FFMPointer long soundgroup, @FFMPointer long maxaudible);
        int SoundGroup_SetMaxAudibleBehavior(@FFMPointer long soundgroup, @FFMUnsigned int behavior);
        int SoundGroup_GetMaxAudibleBehavior(@FFMPointer long soundgroup, @FFMPointer long behavior);
        int SoundGroup_SetMuteFadeSpeed(@FFMPointer long soundgroup, float speed);
        int SoundGroup_GetMuteFadeSpeed(@FFMPointer long soundgroup, @FFMPointer long speed);
        int SoundGroup_SetVolume(@FFMPointer long soundgroup, float volume);
        int SoundGroup_GetVolume(@FFMPointer long soundgroup, @FFMPointer long volume);
        int SoundGroup_Stop(@FFMPointer long soundgroup);
        int SoundGroup_GetName(@FFMPointer long soundgroup, @FFMPointer long name, int namelen);
        int SoundGroup_GetNumSounds(@FFMPointer long soundgroup, @FFMPointer long numsounds);
        int SoundGroup_GetSound(@FFMPointer long soundgroup, int index, @FFMPointer long sound);
        int SoundGroup_GetNumPlaying(@FFMPointer long soundgroup, @FFMPointer long numplaying);
        int SoundGroup_SetUserData(@FFMPointer long soundgroup, @FFMNullable @FFMPointer long userdata);
        int SoundGroup_GetUserData(@FFMPointer long soundgroup, @FFMPointer long userdata);
        int DSP_Release(@FFMPointer long dsp);
        int DSP_GetSystemObject(@FFMPointer long dsp, @FFMPointer long system);
        int DSP_AddInput(@FFMPointer long dsp, @FFMPointer long input, @FFMNullable @FFMPointer long connection, @FFMUnsigned int type);
        int DSP_AddInputPreallocated(@FFMPointer long dsp, @FFMPointer long input, @FFMNullable @FFMPointer long connection);
        int DSP_DisconnectFrom(@FFMPointer long dsp, @FFMNullable @FFMPointer long target, @FFMNullable @FFMPointer long connection);
        int DSP_DisconnectAll(@FFMPointer long dsp, int inputs, int outputs);
        int DSP_GetNumInputs(@FFMPointer long dsp, @FFMPointer long numinputs);
        int DSP_GetNumOutputs(@FFMPointer long dsp, @FFMPointer long numoutputs);
        int DSP_GetInput(@FFMPointer long dsp, int index, @FFMNullable @FFMPointer long input, @FFMNullable @FFMPointer long inputconnection);
        int DSP_GetOutput(@FFMPointer long dsp, int index, @FFMNullable @FFMPointer long output, @FFMNullable @FFMPointer long outputconnection);
        int DSP_SetActive(@FFMPointer long dsp, int active);
        int DSP_GetActive(@FFMPointer long dsp, @FFMPointer long active);
        int DSP_SetBypass(@FFMPointer long dsp, int bypass);
        int DSP_GetBypass(@FFMPointer long dsp, @FFMPointer long bypass);
        int DSP_SetWetDryMix(@FFMPointer long dsp, float prewet, float postwet, float dry);
        int DSP_GetWetDryMix(@FFMPointer long dsp, @FFMNullable @FFMPointer long prewet, @FFMNullable @FFMPointer long postwet, @FFMNullable @FFMPointer long dry);
        int DSP_SetChannelFormat(@FFMPointer long dsp, @FFMUnsigned int channelmask, int numchannels, @FFMUnsigned int source_speakermode);
        int DSP_GetChannelFormat(@FFMPointer long dsp, @FFMNullable @FFMPointer long channelmask, @FFMNullable @FFMPointer long numchannels, @FFMNullable @FFMPointer long source_speakermode);
        int DSP_GetOutputChannelFormat(@FFMPointer long dsp, @FFMUnsigned int inmask, int inchannels, @FFMUnsigned int inspeakermode, @FFMNullable @FFMPointer long outmask, @FFMNullable @FFMPointer long outchannels, @FFMNullable @FFMPointer long outspeakermode);
        int DSP_Reset(@FFMPointer long dsp);
        int DSP_SetCallback(@FFMPointer long dsp, @FFMPointer long callback);
        int DSP_SetParameterFloat(@FFMPointer long dsp, int index, float value);
        int DSP_SetParameterInt(@FFMPointer long dsp, int index, int value);
        int DSP_SetParameterBool(@FFMPointer long dsp, int index, int value);
        int DSP_SetParameterData(@FFMPointer long dsp, int index, @FFMPointer long data, @FFMUnsigned int length);
        int DSP_GetParameterFloat(@FFMPointer long dsp, int index, @FFMNullable @FFMPointer long value, @FFMNullable @FFMPointer long valuestr, int valuestrlen);
        int DSP_GetParameterInt(@FFMPointer long dsp, int index, @FFMNullable @FFMPointer long value, @FFMNullable @FFMPointer long valuestr, int valuestrlen);
        int DSP_GetParameterBool(@FFMPointer long dsp, int index, @FFMNullable @FFMPointer long value, @FFMNullable @FFMPointer long valuestr, int valuestrlen);
        int DSP_GetParameterData(@FFMPointer long dsp, int index, @FFMNullable @FFMPointer long data, @FFMNullable @FFMPointer long length, @FFMNullable @FFMPointer long valuestr, int valuestrlen);
        int DSP_GetNumParameters(@FFMPointer long dsp, @FFMPointer long numparams);
        int DSP_GetParameterInfo(@FFMPointer long dsp, int index, @FFMPointer long desc);
        int DSP_GetDataParameterIndex(@FFMPointer long dsp, int datatype, @FFMPointer long index);
        int DSP_ShowConfigDialog(@FFMPointer long dsp, @FFMPointer long hwnd, int show);
        int DSP_GetInfo(@FFMPointer long dsp, @FFMNullable @FFMPointer long name, @FFMNullable @FFMPointer long version, @FFMNullable @FFMPointer long channels, @FFMNullable @FFMPointer long configwidth, @FFMNullable @FFMPointer long configheight);
        int DSP_GetType(@FFMPointer long dsp, @FFMPointer long type);
        int DSP_GetIdle(@FFMPointer long dsp, @FFMPointer long idle);
        int DSP_SetUserData(@FFMPointer long dsp, @FFMNullable @FFMPointer long userdata);
        int DSP_GetUserData(@FFMPointer long dsp, @FFMPointer long userdata);
        int DSP_SetMeteringEnabled(@FFMPointer long dsp, int inputEnabled, int outputEnabled);
        int DSP_GetMeteringEnabled(@FFMPointer long dsp, @FFMNullable @FFMPointer long inputEnabled, @FFMNullable @FFMPointer long outputEnabled);
        int DSP_GetMeteringInfo(@FFMPointer long dsp, @FFMNullable @FFMPointer long inputInfo, @FFMNullable @FFMPointer long outputInfo);
        int DSP_GetCPUUsage(@FFMPointer long dsp, @FFMNullable @FFMPointer long exclusive, @FFMNullable @FFMPointer long inclusive);
        int DSPConnection_GetInput(@FFMPointer long dspconnection, @FFMPointer long input);
        int DSPConnection_GetOutput(@FFMPointer long dspconnection, @FFMPointer long output);
        int DSPConnection_SetMix(@FFMPointer long dspconnection, float volume);
        int DSPConnection_GetMix(@FFMPointer long dspconnection, @FFMPointer long volume);
        int DSPConnection_SetMixMatrix(@FFMPointer long dspconnection, @FFMNullable @FFMPointer long matrix, int outchannels, int inchannels, int inchannel_hop);
        int DSPConnection_GetMixMatrix(@FFMPointer long dspconnection, @FFMNullable @FFMPointer long matrix, @FFMNullable @FFMPointer long outchannels, @FFMNullable @FFMPointer long inchannels, int inchannel_hop);
        int DSPConnection_GetType(@FFMPointer long dspconnection, @FFMPointer long type);
        int DSPConnection_SetUserData(@FFMPointer long dspconnection, @FFMNullable @FFMPointer long userdata);
        int DSPConnection_GetUserData(@FFMPointer long dspconnection, @FFMPointer long userdata);
        int Geometry_Release(@FFMPointer long geometry);
        int Geometry_AddPolygon(@FFMPointer long geometry, float directocclusion, float reverbocclusion, int doublesided, int numvertices, @FFMPointer long vertices, @FFMNullable @FFMPointer long polygonindex);
        int Geometry_GetNumPolygons(@FFMPointer long geometry, @FFMPointer long numpolygons);
        int Geometry_GetMaxPolygons(@FFMPointer long geometry, @FFMNullable @FFMPointer long maxpolygons, @FFMNullable @FFMPointer long maxvertices);
        int Geometry_GetPolygonNumVertices(@FFMPointer long geometry, int index, @FFMPointer long numvertices);
        int Geometry_SetPolygonVertex(@FFMPointer long geometry, int index, int vertexindex, @FFMPointer long vertex);
        int Geometry_GetPolygonVertex(@FFMPointer long geometry, int index, int vertexindex, @FFMPointer long vertex);
        int Geometry_SetPolygonAttributes(@FFMPointer long geometry, int index, float directocclusion, float reverbocclusion, int doublesided);
        int Geometry_GetPolygonAttributes(@FFMPointer long geometry, int index, @FFMNullable @FFMPointer long directocclusion, @FFMNullable @FFMPointer long reverbocclusion, @FFMNullable @FFMPointer long doublesided);
        int Geometry_SetActive(@FFMPointer long geometry, int active);
        int Geometry_GetActive(@FFMPointer long geometry, @FFMPointer long active);
        int Geometry_SetRotation(@FFMPointer long geometry, @FFMNullable @FFMPointer long forward, @FFMNullable @FFMPointer long up);
        int Geometry_GetRotation(@FFMPointer long geometry, @FFMNullable @FFMPointer long forward, @FFMNullable @FFMPointer long up);
        int Geometry_SetPosition(@FFMPointer long geometry, @FFMPointer long position);
        int Geometry_GetPosition(@FFMPointer long geometry, @FFMPointer long position);
        int Geometry_SetScale(@FFMPointer long geometry, @FFMPointer long scale);
        int Geometry_GetScale(@FFMPointer long geometry, @FFMPointer long scale);
        int Geometry_Save(@FFMPointer long geometry, @FFMNullable @FFMPointer long data, @FFMPointer long datasize);
        int Geometry_SetUserData(@FFMPointer long geometry, @FFMNullable @FFMPointer long userdata);
        int Geometry_GetUserData(@FFMPointer long geometry, @FFMPointer long userdata);
        int Reverb3D_Release(@FFMPointer long reverb3d);
        int Reverb3D_Set3DAttributes(@FFMPointer long reverb3d, @FFMNullable @FFMPointer long position, float mindistance, float maxdistance);
        int Reverb3D_Get3DAttributes(@FFMPointer long reverb3d, @FFMNullable @FFMPointer long position, @FFMNullable @FFMPointer long mindistance, @FFMNullable @FFMPointer long maxdistance);
        int Reverb3D_SetProperties(@FFMPointer long reverb3d, @FFMPointer long properties);
        int Reverb3D_GetProperties(@FFMPointer long reverb3d, @FFMPointer long properties);
        int Reverb3D_SetActive(@FFMPointer long reverb3d, int active);
        int Reverb3D_GetActive(@FFMPointer long reverb3d, @FFMPointer long active);
        int Reverb3D_SetUserData(@FFMPointer long reverb3d, @FFMNullable @FFMPointer long userdata);
        int Reverb3D_GetUserData(@FFMPointer long reverb3d, @FFMPointer long userdata);
    }

    /** Returns the FMOD {@link SharedLibrary}. */
    public static SharedLibrary getLibrary() {
        return FMOD;
    }

    public static final int FMOD_VERSION = 0x20314;

    public static final int FMOD_BUILDNUMBER = 164239;

    public static final int
        FMOD_DEBUG_LEVEL_NONE          = 0x0,
        FMOD_DEBUG_LEVEL_ERROR         = 0x1,
        FMOD_DEBUG_LEVEL_WARNING       = 0x2,
        FMOD_DEBUG_LEVEL_LOG           = 0x4,
        FMOD_DEBUG_TYPE_MEMORY         = 0x100,
        FMOD_DEBUG_TYPE_FILE           = 0x200,
        FMOD_DEBUG_TYPE_CODEC          = 0x400,
        FMOD_DEBUG_TYPE_TRACE          = 0x800,
        FMOD_DEBUG_TYPE_VIRTUAL        = 0x1000,
        FMOD_DEBUG_DISPLAY_TIMESTAMPS  = 0x10000,
        FMOD_DEBUG_DISPLAY_LINENUMBERS = 0x20000,
        FMOD_DEBUG_DISPLAY_THREAD      = 0x40000;

    public static final int
        FMOD_MEMORY_NORMAL        = 0x0,
        FMOD_MEMORY_STREAM_FILE   = 0x1,
        FMOD_MEMORY_STREAM_DECODE = 0x2,
        FMOD_MEMORY_SAMPLEDATA    = 0x4,
        FMOD_MEMORY_DSP_BUFFER    = 0x8,
        FMOD_MEMORY_PLUGIN        = 0x10,
        FMOD_MEMORY_PERSISTENT    = 0x200000,
        FMOD_MEMORY_ALL           = 0xFFFFFFFF;

    public static final int
        FMOD_INIT_NORMAL                 = 0x0,
        FMOD_INIT_STREAM_FROM_UPDATE     = 0x1,
        FMOD_INIT_MIX_FROM_UPDATE        = 0x2,
        FMOD_INIT_3D_RIGHTHANDED         = 0x4,
        FMOD_INIT_CLIP_OUTPUT            = 0x8,
        FMOD_INIT_CHANNEL_LOWPASS        = 0x100,
        FMOD_INIT_CHANNEL_DISTANCEFILTER = 0x200,
        FMOD_INIT_PROFILE_ENABLE         = 0x10000,
        FMOD_INIT_VOL0_BECOMES_VIRTUAL   = 0x20000,
        FMOD_INIT_GEOMETRY_USECLOSEST    = 0x40000,
        FMOD_INIT_PREFER_DOLBY_DOWNMIX   = 0x80000,
        FMOD_INIT_THREAD_UNSAFE          = 0x100000,
        FMOD_INIT_PROFILE_METER_ALL      = 0x200000,
        FMOD_INIT_MEMORY_TRACKING        = 0x400000;

    public static final int
        FMOD_DRIVER_STATE_CONNECTED = 0x1,
        FMOD_DRIVER_STATE_DEFAULT   = 0x2;

    public static final int
        FMOD_TIMEUNIT_MS          = 0x1,
        FMOD_TIMEUNIT_PCM         = 0x2,
        FMOD_TIMEUNIT_PCMBYTES    = 0x4,
        FMOD_TIMEUNIT_RAWBYTES    = 0x8,
        FMOD_TIMEUNIT_PCMFRACTION = 0x10,
        FMOD_TIMEUNIT_MODORDER    = 0x100,
        FMOD_TIMEUNIT_MODROW      = 0x200,
        FMOD_TIMEUNIT_MODPATTERN  = 0x400;

    public static final int
        FMOD_SYSTEM_CALLBACK_DEVICELISTCHANGED      = 0x1,
        FMOD_SYSTEM_CALLBACK_DEVICELOST             = 0x2,
        FMOD_SYSTEM_CALLBACK_MEMORYALLOCATIONFAILED = 0x4,
        FMOD_SYSTEM_CALLBACK_THREADCREATED          = 0x8,
        FMOD_SYSTEM_CALLBACK_BADDSPCONNECTION       = 0x10,
        FMOD_SYSTEM_CALLBACK_PREMIX                 = 0x20,
        FMOD_SYSTEM_CALLBACK_POSTMIX                = 0x40,
        FMOD_SYSTEM_CALLBACK_ERROR                  = 0x80,
        FMOD_SYSTEM_CALLBACK_THREADDESTROYED        = 0x100,
        FMOD_SYSTEM_CALLBACK_PREUPDATE              = 0x200,
        FMOD_SYSTEM_CALLBACK_POSTUPDATE             = 0x400,
        FMOD_SYSTEM_CALLBACK_RECORDLISTCHANGED      = 0x800,
        FMOD_SYSTEM_CALLBACK_BUFFEREDNOMIX          = 0x1000,
        FMOD_SYSTEM_CALLBACK_DEVICEREINITIALIZE     = 0x2000,
        FMOD_SYSTEM_CALLBACK_OUTPUTUNDERRUN         = 0x4000,
        FMOD_SYSTEM_CALLBACK_RECORDPOSITIONCHANGED  = 0x8000,
        FMOD_SYSTEM_CALLBACK_ALL                    = 0xFFFFFFFF;

    public static final int FMOD_DEFAULT = 0x0;

    public static final int FMOD_LOOP_OFF = 0x1;

    public static final int FMOD_LOOP_NORMAL = 0x2;

    public static final int FMOD_LOOP_BIDI = 0x4;

    public static final int FMOD_2D = 0x8;

    public static final int FMOD_3D = 0x10;

    public static final int FMOD_CREATESTREAM = 0x80;

    public static final int FMOD_CREATESAMPLE = 0x100;

    public static final int FMOD_CREATECOMPRESSEDSAMPLE = 0x200;

    public static final int FMOD_OPENUSER = 0x400;

    public static final int FMOD_OPENMEMORY = 0x800;

    public static final int FMOD_OPENMEMORY_POINT = 0x10000000;

    public static final int FMOD_OPENRAW = 0x1000;

    public static final int FMOD_OPENONLY = 0x2000;

    public static final int FMOD_ACCURATETIME = 0x4000;

    public static final int FMOD_MPEGSEARCH = 0x8000;

    public static final int FMOD_NONBLOCKING = 0x10000;

    public static final int FMOD_UNIQUE = 0x20000;

    public static final int FMOD_3D_HEADRELATIVE = 0x40000;

    public static final int FMOD_3D_WORLDRELATIVE = 0x80000;

    public static final int FMOD_3D_INVERSEROLLOFF = 0x100000;

    public static final int FMOD_3D_LINEARROLLOFF = 0x200000;

    public static final int FMOD_3D_LINEARSQUAREROLLOFF = 0x400000;

    public static final int FMOD_3D_INVERSETAPEREDROLLOFF = 0x800000;

    public static final int FMOD_3D_CUSTOMROLLOFF = 0x4000000;

    public static final int FMOD_3D_IGNOREGEOMETRY = 0x40000000;

    public static final int FMOD_IGNORETAGS = 0x2000000;

    public static final int FMOD_LOWMEM = 0x8000000;

    public static final int FMOD_VIRTUAL_PLAYFROMSTART = 0x80000000;

    public static final int
        FMOD_CHANNELMASK_FRONT_LEFT     = 0x1,
        FMOD_CHANNELMASK_FRONT_RIGHT    = 0x2,
        FMOD_CHANNELMASK_FRONT_CENTER   = 0x4,
        FMOD_CHANNELMASK_LOW_FREQUENCY  = 0x8,
        FMOD_CHANNELMASK_SURROUND_LEFT  = 0x10,
        FMOD_CHANNELMASK_SURROUND_RIGHT = 0x20,
        FMOD_CHANNELMASK_BACK_LEFT      = 0x40,
        FMOD_CHANNELMASK_BACK_RIGHT     = 0x80,
        FMOD_CHANNELMASK_BACK_CENTER    = 0x100,
        FMOD_CHANNELMASK_MONO           = FMOD_CHANNELMASK_FRONT_LEFT,
        FMOD_CHANNELMASK_STEREO         = FMOD_CHANNELMASK_FRONT_LEFT | FMOD_CHANNELMASK_FRONT_RIGHT,
        FMOD_CHANNELMASK_LRC            = FMOD_CHANNELMASK_FRONT_LEFT | FMOD_CHANNELMASK_FRONT_RIGHT | FMOD_CHANNELMASK_FRONT_CENTER,
        FMOD_CHANNELMASK_QUAD           = FMOD_CHANNELMASK_FRONT_LEFT | FMOD_CHANNELMASK_FRONT_RIGHT | FMOD_CHANNELMASK_SURROUND_LEFT | FMOD_CHANNELMASK_SURROUND_RIGHT,
        FMOD_CHANNELMASK_SURROUND       = FMOD_CHANNELMASK_FRONT_LEFT | FMOD_CHANNELMASK_FRONT_RIGHT | FMOD_CHANNELMASK_FRONT_CENTER  | FMOD_CHANNELMASK_SURROUND_LEFT | FMOD_CHANNELMASK_SURROUND_RIGHT,
        FMOD_CHANNELMASK_5POINT1        = FMOD_CHANNELMASK_FRONT_LEFT | FMOD_CHANNELMASK_FRONT_RIGHT | FMOD_CHANNELMASK_FRONT_CENTER  | FMOD_CHANNELMASK_LOW_FREQUENCY | FMOD_CHANNELMASK_SURROUND_LEFT  | FMOD_CHANNELMASK_SURROUND_RIGHT,
        FMOD_CHANNELMASK_5POINT1_REARS  = FMOD_CHANNELMASK_FRONT_LEFT | FMOD_CHANNELMASK_FRONT_RIGHT | FMOD_CHANNELMASK_FRONT_CENTER  | FMOD_CHANNELMASK_LOW_FREQUENCY | FMOD_CHANNELMASK_BACK_LEFT      | FMOD_CHANNELMASK_BACK_RIGHT,
        FMOD_CHANNELMASK_7POINT0        = FMOD_CHANNELMASK_FRONT_LEFT | FMOD_CHANNELMASK_FRONT_RIGHT | FMOD_CHANNELMASK_FRONT_CENTER  | FMOD_CHANNELMASK_SURROUND_LEFT | FMOD_CHANNELMASK_SURROUND_RIGHT | FMOD_CHANNELMASK_BACK_LEFT      | FMOD_CHANNELMASK_BACK_RIGHT,
        FMOD_CHANNELMASK_7POINT1        = FMOD_CHANNELMASK_FRONT_LEFT | FMOD_CHANNELMASK_FRONT_RIGHT | FMOD_CHANNELMASK_FRONT_CENTER  | FMOD_CHANNELMASK_LOW_FREQUENCY | FMOD_CHANNELMASK_SURROUND_LEFT  | FMOD_CHANNELMASK_SURROUND_RIGHT | FMOD_CHANNELMASK_BACK_LEFT | FMOD_CHANNELMASK_BACK_RIGHT;

    public static final long FMOD_PORT_INDEX_NONE = 0xFFFFFFFFFFFFFFFFL;

    public static final int
        FMOD_THREAD_PRIORITY_PLATFORM_MIN       = -32 * 1024,
        FMOD_THREAD_PRIORITY_PLATFORM_MAX       = 32 * 1024,
        FMOD_THREAD_PRIORITY_DEFAULT            = FMOD_THREAD_PRIORITY_PLATFORM_MIN - 1,
        FMOD_THREAD_PRIORITY_LOW                = FMOD_THREAD_PRIORITY_PLATFORM_MIN - 2,
        FMOD_THREAD_PRIORITY_MEDIUM             = FMOD_THREAD_PRIORITY_PLATFORM_MIN - 3,
        FMOD_THREAD_PRIORITY_HIGH               = FMOD_THREAD_PRIORITY_PLATFORM_MIN - 4,
        FMOD_THREAD_PRIORITY_VERY_HIGH          = FMOD_THREAD_PRIORITY_PLATFORM_MIN - 5,
        FMOD_THREAD_PRIORITY_EXTREME            = FMOD_THREAD_PRIORITY_PLATFORM_MIN - 6,
        FMOD_THREAD_PRIORITY_CRITICAL           = FMOD_THREAD_PRIORITY_PLATFORM_MIN - 7,
        FMOD_THREAD_PRIORITY_MIXER              = FMOD_THREAD_PRIORITY_EXTREME,
        FMOD_THREAD_PRIORITY_FEEDER             = FMOD_THREAD_PRIORITY_CRITICAL,
        FMOD_THREAD_PRIORITY_STREAM             = FMOD_THREAD_PRIORITY_VERY_HIGH,
        FMOD_THREAD_PRIORITY_FILE               = FMOD_THREAD_PRIORITY_HIGH,
        FMOD_THREAD_PRIORITY_NONBLOCKING        = FMOD_THREAD_PRIORITY_HIGH,
        FMOD_THREAD_PRIORITY_RECORD             = FMOD_THREAD_PRIORITY_HIGH,
        FMOD_THREAD_PRIORITY_GEOMETRY           = FMOD_THREAD_PRIORITY_LOW,
        FMOD_THREAD_PRIORITY_PROFILER           = FMOD_THREAD_PRIORITY_MEDIUM,
        FMOD_THREAD_PRIORITY_STUDIO_UPDATE      = FMOD_THREAD_PRIORITY_MEDIUM,
        FMOD_THREAD_PRIORITY_STUDIO_LOAD_BANK   = FMOD_THREAD_PRIORITY_MEDIUM,
        FMOD_THREAD_PRIORITY_STUDIO_LOAD_SAMPLE = FMOD_THREAD_PRIORITY_MEDIUM,
        FMOD_THREAD_PRIORITY_CONVOLUTION1       = FMOD_THREAD_PRIORITY_VERY_HIGH,
        FMOD_THREAD_PRIORITY_CONVOLUTION2       = FMOD_THREAD_PRIORITY_VERY_HIGH;

    public static final int
        FMOD_THREAD_STACK_SIZE_DEFAULT            = 0,
        FMOD_THREAD_STACK_SIZE_MIXER              = 80  * 1024,
        FMOD_THREAD_STACK_SIZE_FEEDER             = 16  * 1024,
        FMOD_THREAD_STACK_SIZE_STREAM             = 96  * 1024,
        FMOD_THREAD_STACK_SIZE_FILE               = 64  * 1024,
        FMOD_THREAD_STACK_SIZE_NONBLOCKING        = 112 * 1024,
        FMOD_THREAD_STACK_SIZE_RECORD             = 16  * 1024,
        FMOD_THREAD_STACK_SIZE_GEOMETRY           = 48  * 1024,
        FMOD_THREAD_STACK_SIZE_PROFILER           = 128 * 1024,
        FMOD_THREAD_STACK_SIZE_STUDIO_UPDATE      = 96  * 1024,
        FMOD_THREAD_STACK_SIZE_STUDIO_LOAD_BANK   = 96  * 1024,
        FMOD_THREAD_STACK_SIZE_STUDIO_LOAD_SAMPLE = 96  * 1024,
        FMOD_THREAD_STACK_SIZE_CONVOLUTION1       = 16  * 1024,
        FMOD_THREAD_STACK_SIZE_CONVOLUTION2       = 16  * 1024;

    public static final long
        FMOD_THREAD_AFFINITY_GROUP_DEFAULT      = 0x4000000000000000L,
        FMOD_THREAD_AFFINITY_GROUP_A            = 0x4000000000000001L,
        FMOD_THREAD_AFFINITY_GROUP_B            = 0x4000000000000002L,
        FMOD_THREAD_AFFINITY_GROUP_C            = 0x4000000000000003L,
        FMOD_THREAD_AFFINITY_MIXER              = FMOD_THREAD_AFFINITY_GROUP_A,
        FMOD_THREAD_AFFINITY_FEEDER             = FMOD_THREAD_AFFINITY_GROUP_C,
        FMOD_THREAD_AFFINITY_STREAM             = FMOD_THREAD_AFFINITY_GROUP_C,
        FMOD_THREAD_AFFINITY_FILE               = FMOD_THREAD_AFFINITY_GROUP_C,
        FMOD_THREAD_AFFINITY_NONBLOCKING        = FMOD_THREAD_AFFINITY_GROUP_C,
        FMOD_THREAD_AFFINITY_RECORD             = FMOD_THREAD_AFFINITY_GROUP_C,
        FMOD_THREAD_AFFINITY_GEOMETRY           = FMOD_THREAD_AFFINITY_GROUP_C,
        FMOD_THREAD_AFFINITY_PROFILER           = FMOD_THREAD_AFFINITY_GROUP_C,
        FMOD_THREAD_AFFINITY_STUDIO_UPDATE      = FMOD_THREAD_AFFINITY_GROUP_B,
        FMOD_THREAD_AFFINITY_STUDIO_LOAD_BANK   = FMOD_THREAD_AFFINITY_GROUP_C,
        FMOD_THREAD_AFFINITY_STUDIO_LOAD_SAMPLE = FMOD_THREAD_AFFINITY_GROUP_C,
        FMOD_THREAD_AFFINITY_CONVOLUTION1       = FMOD_THREAD_AFFINITY_GROUP_C,
        FMOD_THREAD_AFFINITY_CONVOLUTION2       = FMOD_THREAD_AFFINITY_GROUP_C;

    public static final int
        FMOD_THREAD_AFFINITY_CORE_ALL = 0,
        FMOD_THREAD_AFFINITY_CORE_0   = 1 << 0,
        FMOD_THREAD_AFFINITY_CORE_1   = 1 << 1,
        FMOD_THREAD_AFFINITY_CORE_2   = 1 << 2,
        FMOD_THREAD_AFFINITY_CORE_3   = 1 << 3,
        FMOD_THREAD_AFFINITY_CORE_4   = 1 << 4,
        FMOD_THREAD_AFFINITY_CORE_5   = 1 << 5,
        FMOD_THREAD_AFFINITY_CORE_6   = 1 << 6,
        FMOD_THREAD_AFFINITY_CORE_7   = 1 << 7,
        FMOD_THREAD_AFFINITY_CORE_8   = 1 << 8,
        FMOD_THREAD_AFFINITY_CORE_9   = 1 << 9,
        FMOD_THREAD_AFFINITY_CORE_10  = 1 << 10,
        FMOD_THREAD_AFFINITY_CORE_11  = 1 << 11,
        FMOD_THREAD_AFFINITY_CORE_12  = 1 << 12,
        FMOD_THREAD_AFFINITY_CORE_13  = 1 << 13,
        FMOD_THREAD_AFFINITY_CORE_14  = 1 << 14,
        FMOD_THREAD_AFFINITY_CORE_15  = 1 << 15;

    public static final int FMOD_MAX_CHANNEL_WIDTH = 32;

    public static final int FMOD_MAX_SYSTEMS = 8;

    public static final int FMOD_MAX_LISTENERS = 8;

    public static final int FMOD_REVERB_MAXINSTANCES = 4;

    public static final int FMOD_CODEC_PLUGIN_VERSION = 1;

    public static final int
        FMOD_CODEC_SEEK_METHOD_SET     = 0,
        FMOD_CODEC_SEEK_METHOD_CURRENT = 1,
        FMOD_CODEC_SEEK_METHOD_END     = 2;

    public static final int FMOD_DSP_LOUDNESS_METER_HISTOGRAM_SAMPLES = 66;

    public static final int FMOD_PLUGIN_SDK_VERSION = 110;

    public static final int FMOD_DSP_GETPARAM_VALUESTR_LENGTH = 32;

    public static final int FMOD_OUTPUT_PLUGIN_VERSION = 5;

    public static final int
        FMOD_OUTPUT_METHOD_MIX_DIRECT   = 0,
        FMOD_OUTPUT_METHOD_MIX_BUFFERED = 1;

    public static final int
        FMOD_THREAD_TYPE_MIXER              = 0,
        FMOD_THREAD_TYPE_FEEDER             = 1,
        FMOD_THREAD_TYPE_STREAM             = 2,
        FMOD_THREAD_TYPE_FILE               = 3,
        FMOD_THREAD_TYPE_NONBLOCKING        = 4,
        FMOD_THREAD_TYPE_RECORD             = 5,
        FMOD_THREAD_TYPE_GEOMETRY           = 6,
        FMOD_THREAD_TYPE_PROFILER           = 7,
        FMOD_THREAD_TYPE_STUDIO_UPDATE      = 8,
        FMOD_THREAD_TYPE_STUDIO_LOAD_BANK   = 9,
        FMOD_THREAD_TYPE_STUDIO_LOAD_SAMPLE = 10,
        FMOD_THREAD_TYPE_CONVOLUTION1       = 11,
        FMOD_THREAD_TYPE_CONVOLUTION2       = 12,
        FMOD_THREAD_TYPE_MAX                = 13;

    public static final int
        FMOD_OK                            = 0,
        FMOD_ERR_BADCOMMAND                = 1,
        FMOD_ERR_CHANNEL_ALLOC             = 2,
        FMOD_ERR_CHANNEL_STOLEN            = 3,
        FMOD_ERR_DMA                       = 4,
        FMOD_ERR_DSP_CONNECTION            = 5,
        FMOD_ERR_DSP_DONTPROCESS           = 6,
        FMOD_ERR_DSP_FORMAT                = 7,
        FMOD_ERR_DSP_INUSE                 = 8,
        FMOD_ERR_DSP_NOTFOUND              = 9,
        FMOD_ERR_DSP_RESERVED              = 10,
        FMOD_ERR_DSP_SILENCE               = 11,
        FMOD_ERR_DSP_TYPE                  = 12,
        FMOD_ERR_FILE_BAD                  = 13,
        FMOD_ERR_FILE_COULDNOTSEEK         = 14,
        FMOD_ERR_FILE_DISKEJECTED          = 15,
        FMOD_ERR_FILE_EOF                  = 16,
        FMOD_ERR_FILE_ENDOFDATA            = 17,
        FMOD_ERR_FILE_NOTFOUND             = 18,
        FMOD_ERR_FORMAT                    = 19,
        FMOD_ERR_HEADER_MISMATCH           = 20,
        FMOD_ERR_HTTP                      = 21,
        FMOD_ERR_HTTP_ACCESS               = 22,
        FMOD_ERR_HTTP_PROXY_AUTH           = 23,
        FMOD_ERR_HTTP_SERVER_ERROR         = 24,
        FMOD_ERR_HTTP_TIMEOUT              = 25,
        FMOD_ERR_INITIALIZATION            = 26,
        FMOD_ERR_INITIALIZED               = 27,
        FMOD_ERR_INTERNAL                  = 28,
        FMOD_ERR_INVALID_FLOAT             = 29,
        FMOD_ERR_INVALID_HANDLE            = 30,
        FMOD_ERR_INVALID_PARAM             = 31,
        FMOD_ERR_INVALID_POSITION          = 32,
        FMOD_ERR_INVALID_SPEAKER           = 33,
        FMOD_ERR_INVALID_SYNCPOINT         = 34,
        FMOD_ERR_INVALID_THREAD            = 35,
        FMOD_ERR_INVALID_VECTOR            = 36,
        FMOD_ERR_MAXAUDIBLE                = 37,
        FMOD_ERR_MEMORY                    = 38,
        FMOD_ERR_MEMORY_CANTPOINT          = 39,
        FMOD_ERR_NEEDS3D                   = 40,
        FMOD_ERR_NEEDSHARDWARE             = 41,
        FMOD_ERR_NET_CONNECT               = 42,
        FMOD_ERR_NET_SOCKET_ERROR          = 43,
        FMOD_ERR_NET_URL                   = 44,
        FMOD_ERR_NET_WOULD_BLOCK           = 45,
        FMOD_ERR_NOTREADY                  = 46,
        FMOD_ERR_OUTPUT_ALLOCATED          = 47,
        FMOD_ERR_OUTPUT_CREATEBUFFER       = 48,
        FMOD_ERR_OUTPUT_DRIVERCALL         = 49,
        FMOD_ERR_OUTPUT_FORMAT             = 50,
        FMOD_ERR_OUTPUT_INIT               = 51,
        FMOD_ERR_OUTPUT_NODRIVERS          = 52,
        FMOD_ERR_PLUGIN                    = 53,
        FMOD_ERR_PLUGIN_MISSING            = 54,
        FMOD_ERR_PLUGIN_RESOURCE           = 55,
        FMOD_ERR_PLUGIN_VERSION            = 56,
        FMOD_ERR_RECORD                    = 57,
        FMOD_ERR_REVERB_CHANNELGROUP       = 58,
        FMOD_ERR_REVERB_INSTANCE           = 59,
        FMOD_ERR_SUBSOUNDS                 = 60,
        FMOD_ERR_SUBSOUND_ALLOCATED        = 61,
        FMOD_ERR_SUBSOUND_CANTMOVE         = 62,
        FMOD_ERR_TAGNOTFOUND               = 63,
        FMOD_ERR_TOOMANYCHANNELS           = 64,
        FMOD_ERR_TRUNCATED                 = 65,
        FMOD_ERR_UNIMPLEMENTED             = 66,
        FMOD_ERR_UNINITIALIZED             = 67,
        FMOD_ERR_UNSUPPORTED               = 68,
        FMOD_ERR_VERSION                   = 69,
        FMOD_ERR_EVENT_ALREADY_LOADED      = 70,
        FMOD_ERR_EVENT_LIVEUPDATE_BUSY     = 71,
        FMOD_ERR_EVENT_LIVEUPDATE_MISMATCH = 72,
        FMOD_ERR_EVENT_LIVEUPDATE_TIMEOUT  = 73,
        FMOD_ERR_EVENT_NOTFOUND            = 74,
        FMOD_ERR_STUDIO_UNINITIALIZED      = 75,
        FMOD_ERR_STUDIO_NOT_LOADED         = 76,
        FMOD_ERR_INVALID_STRING            = 77,
        FMOD_ERR_ALREADY_LOCKED            = 78,
        FMOD_ERR_NOT_LOCKED                = 79,
        FMOD_ERR_RECORD_DISCONNECTED       = 80,
        FMOD_ERR_TOOMANYSAMPLES            = 81;

    public static final int
        FMOD_CHANNELCONTROL_CHANNEL      = 0,
        FMOD_CHANNELCONTROL_CHANNELGROUP = 1,
        FMOD_CHANNELCONTROL_MAX          = 2;

    public static final int
        FMOD_OUTPUTTYPE_AUTODETECT    = 0,
        FMOD_OUTPUTTYPE_UNKNOWN       = 1,
        FMOD_OUTPUTTYPE_NOSOUND       = 2,
        FMOD_OUTPUTTYPE_WAVWRITER     = 3,
        FMOD_OUTPUTTYPE_NOSOUND_NRT   = 4,
        FMOD_OUTPUTTYPE_WAVWRITER_NRT = 5,
        FMOD_OUTPUTTYPE_WASAPI        = 6,
        FMOD_OUTPUTTYPE_ASIO          = 7,
        FMOD_OUTPUTTYPE_PULSEAUDIO    = 8,
        FMOD_OUTPUTTYPE_ALSA          = 9,
        FMOD_OUTPUTTYPE_COREAUDIO     = 10,
        FMOD_OUTPUTTYPE_AUDIOTRACK    = 11,
        FMOD_OUTPUTTYPE_OPENSL        = 12,
        FMOD_OUTPUTTYPE_AUDIOOUT      = 13,
        FMOD_OUTPUTTYPE_AUDIO3D       = 14,
        FMOD_OUTPUTTYPE_WEBAUDIO      = 15,
        FMOD_OUTPUTTYPE_NNAUDIO       = 16,
        FMOD_OUTPUTTYPE_WINSONIC      = 17,
        FMOD_OUTPUTTYPE_AAUDIO        = 18,
        FMOD_OUTPUTTYPE_AUDIOWORKLET  = 19,
        FMOD_OUTPUTTYPE_PHASE         = 20,
        FMOD_OUTPUTTYPE_OHAUDIO       = 21,
        FMOD_OUTPUTTYPE_MAX           = 22;

    public static final int
        FMOD_DEBUG_MODE_TTY      = 0,
        FMOD_DEBUG_MODE_FILE     = 1,
        FMOD_DEBUG_MODE_CALLBACK = 2;

    public static final int
        FMOD_SPEAKERMODE_DEFAULT       = 0,
        FMOD_SPEAKERMODE_RAW           = 1,
        FMOD_SPEAKERMODE_MONO          = 2,
        FMOD_SPEAKERMODE_STEREO        = 3,
        FMOD_SPEAKERMODE_QUAD          = 4,
        FMOD_SPEAKERMODE_SURROUND      = 5,
        FMOD_SPEAKERMODE_5POINT1       = 6,
        FMOD_SPEAKERMODE_7POINT1       = 7,
        FMOD_SPEAKERMODE_7POINT1POINT4 = 8,
        FMOD_SPEAKERMODE_MAX           = 9;

    public static final int
        FMOD_SPEAKER_NONE            = -1,
        FMOD_SPEAKER_FRONT_LEFT      = 0,
        FMOD_SPEAKER_FRONT_RIGHT     = 1,
        FMOD_SPEAKER_FRONT_CENTER    = 2,
        FMOD_SPEAKER_LOW_FREQUENCY   = 3,
        FMOD_SPEAKER_SURROUND_LEFT   = 4,
        FMOD_SPEAKER_SURROUND_RIGHT  = 5,
        FMOD_SPEAKER_BACK_LEFT       = 6,
        FMOD_SPEAKER_BACK_RIGHT      = 7,
        FMOD_SPEAKER_TOP_FRONT_LEFT  = 8,
        FMOD_SPEAKER_TOP_FRONT_RIGHT = 9,
        FMOD_SPEAKER_TOP_BACK_LEFT   = 10,
        FMOD_SPEAKER_TOP_BACK_RIGHT  = 11,
        FMOD_SPEAKER_MAX             = 12;

    public static final int
        FMOD_CHANNELORDER_DEFAULT    = 0,
        FMOD_CHANNELORDER_WAVEFORMAT = 1,
        FMOD_CHANNELORDER_PROTOOLS   = 2,
        FMOD_CHANNELORDER_ALLMONO    = 3,
        FMOD_CHANNELORDER_ALLSTEREO  = 4,
        FMOD_CHANNELORDER_ALSA       = 5,
        FMOD_CHANNELORDER_MAX        = 6;

    public static final int
        FMOD_PLUGINTYPE_OUTPUT = 0,
        FMOD_PLUGINTYPE_CODEC  = 1,
        FMOD_PLUGINTYPE_DSP    = 2,
        FMOD_PLUGINTYPE_MAX    = 3;

    public static final int
        FMOD_SOUND_TYPE_UNKNOWN          = 0,
        FMOD_SOUND_TYPE_AIFF             = 1,
        FMOD_SOUND_TYPE_ASF              = 2,
        FMOD_SOUND_TYPE_DLS              = 3,
        FMOD_SOUND_TYPE_FLAC             = 4,
        FMOD_SOUND_TYPE_FSB              = 5,
        FMOD_SOUND_TYPE_IT               = 6,
        FMOD_SOUND_TYPE_MIDI             = 7,
        FMOD_SOUND_TYPE_MOD              = 8,
        FMOD_SOUND_TYPE_MPEG             = 9,
        FMOD_SOUND_TYPE_OGGVORBIS        = 10,
        FMOD_SOUND_TYPE_PLAYLIST         = 11,
        FMOD_SOUND_TYPE_RAW              = 12,
        FMOD_SOUND_TYPE_S3M              = 13,
        FMOD_SOUND_TYPE_USER             = 14,
        FMOD_SOUND_TYPE_WAV              = 15,
        FMOD_SOUND_TYPE_XM               = 16,
        FMOD_SOUND_TYPE_XMA              = 17,
        FMOD_SOUND_TYPE_AUDIOQUEUE       = 18,
        FMOD_SOUND_TYPE_AT9              = 19,
        FMOD_SOUND_TYPE_VORBIS           = 20,
        FMOD_SOUND_TYPE_MEDIA_FOUNDATION = 21,
        FMOD_SOUND_TYPE_MEDIACODEC       = 22,
        FMOD_SOUND_TYPE_FADPCM           = 23,
        FMOD_SOUND_TYPE_OPUS             = 24,
        FMOD_SOUND_TYPE_MAX              = 25;

    public static final int
        FMOD_SOUND_FORMAT_NONE      = 0,
        FMOD_SOUND_FORMAT_PCM8      = 1,
        FMOD_SOUND_FORMAT_PCM16     = 2,
        FMOD_SOUND_FORMAT_PCM24     = 3,
        FMOD_SOUND_FORMAT_PCM32     = 4,
        FMOD_SOUND_FORMAT_PCMFLOAT  = 5,
        FMOD_SOUND_FORMAT_BITSTREAM = 6,
        FMOD_SOUND_FORMAT_MAX       = 7;

    public static final int
        FMOD_OPENSTATE_READY       = 0,
        FMOD_OPENSTATE_LOADING     = 1,
        FMOD_OPENSTATE_ERROR       = 2,
        FMOD_OPENSTATE_CONNECTING  = 3,
        FMOD_OPENSTATE_BUFFERING   = 4,
        FMOD_OPENSTATE_SEEKING     = 5,
        FMOD_OPENSTATE_PLAYING     = 6,
        FMOD_OPENSTATE_SETPOSITION = 7,
        FMOD_OPENSTATE_MAX         = 8;

    public static final int
        FMOD_SOUNDGROUP_BEHAVIOR_FAIL        = 0,
        FMOD_SOUNDGROUP_BEHAVIOR_MUTE        = 1,
        FMOD_SOUNDGROUP_BEHAVIOR_STEALLOWEST = 2,
        FMOD_SOUNDGROUP_BEHAVIOR_MAX         = 3;

    public static final int
        FMOD_CHANNELCONTROL_CALLBACK_END          = 0,
        FMOD_CHANNELCONTROL_CALLBACK_VIRTUALVOICE = 1,
        FMOD_CHANNELCONTROL_CALLBACK_SYNCPOINT    = 2,
        FMOD_CHANNELCONTROL_CALLBACK_OCCLUSION    = 3,
        FMOD_CHANNELCONTROL_CALLBACK_MAX          = 4;

    public static final int
        FMOD_CHANNELCONTROL_DSP_HEAD  = -1,
        FMOD_CHANNELCONTROL_DSP_FADER = -2,
        FMOD_CHANNELCONTROL_DSP_TAIL  = -3;

    public static final int
        FMOD_ERRORCALLBACK_INSTANCETYPE_NONE                     = 0,
        FMOD_ERRORCALLBACK_INSTANCETYPE_SYSTEM                   = 1,
        FMOD_ERRORCALLBACK_INSTANCETYPE_CHANNEL                  = 2,
        FMOD_ERRORCALLBACK_INSTANCETYPE_CHANNELGROUP             = 3,
        FMOD_ERRORCALLBACK_INSTANCETYPE_CHANNELCONTROL           = 4,
        FMOD_ERRORCALLBACK_INSTANCETYPE_SOUND                    = 5,
        FMOD_ERRORCALLBACK_INSTANCETYPE_SOUNDGROUP               = 6,
        FMOD_ERRORCALLBACK_INSTANCETYPE_DSP                      = 7,
        FMOD_ERRORCALLBACK_INSTANCETYPE_DSPCONNECTION            = 8,
        FMOD_ERRORCALLBACK_INSTANCETYPE_GEOMETRY                 = 9,
        FMOD_ERRORCALLBACK_INSTANCETYPE_REVERB3D                 = 10,
        FMOD_ERRORCALLBACK_INSTANCETYPE_STUDIO_SYSTEM            = 11,
        FMOD_ERRORCALLBACK_INSTANCETYPE_STUDIO_EVENTDESCRIPTION  = 12,
        FMOD_ERRORCALLBACK_INSTANCETYPE_STUDIO_EVENTINSTANCE     = 13,
        FMOD_ERRORCALLBACK_INSTANCETYPE_STUDIO_PARAMETERINSTANCE = 14,
        FMOD_ERRORCALLBACK_INSTANCETYPE_STUDIO_BUS               = 15,
        FMOD_ERRORCALLBACK_INSTANCETYPE_STUDIO_VCA               = 16,
        FMOD_ERRORCALLBACK_INSTANCETYPE_STUDIO_BANK              = 17,
        FMOD_ERRORCALLBACK_INSTANCETYPE_STUDIO_COMMANDREPLAY     = 18;

    public static final int
        FMOD_DSP_RESAMPLER_DEFAULT  = 0,
        FMOD_DSP_RESAMPLER_NOINTERP = 1,
        FMOD_DSP_RESAMPLER_LINEAR   = 2,
        FMOD_DSP_RESAMPLER_CUBIC    = 3,
        FMOD_DSP_RESAMPLER_SPLINE   = 4,
        FMOD_DSP_RESAMPLER_MAX      = 5;

    public static final int
        FMOD_DSP_CALLBACK_DATAPARAMETERRELEASE = 0,
        FMOD_DSP_CALLBACK_MAX                  = 1;

    public static final int
        FMOD_DSPCONNECTION_TYPE_STANDARD       = 0,
        FMOD_DSPCONNECTION_TYPE_SIDECHAIN      = 1,
        FMOD_DSPCONNECTION_TYPE_SEND           = 2,
        FMOD_DSPCONNECTION_TYPE_SEND_SIDECHAIN = 3,
        FMOD_DSPCONNECTION_TYPE_PREALLOCATED   = 4,
        FMOD_DSPCONNECTION_TYPE_MAX            = 5;

    public static final int
        FMOD_TAGTYPE_UNKNOWN       = 0,
        FMOD_TAGTYPE_ID3V1         = 1,
        FMOD_TAGTYPE_ID3V2         = 2,
        FMOD_TAGTYPE_VORBISCOMMENT = 3,
        FMOD_TAGTYPE_SHOUTCAST     = 4,
        FMOD_TAGTYPE_ICECAST       = 5,
        FMOD_TAGTYPE_ASF           = 6,
        FMOD_TAGTYPE_MIDI          = 7,
        FMOD_TAGTYPE_PLAYLIST      = 8,
        FMOD_TAGTYPE_FMOD          = 9,
        FMOD_TAGTYPE_USER          = 10,
        FMOD_TAGTYPE_MAX           = 11;

    public static final int
        FMOD_TAGDATATYPE_BINARY         = 0,
        FMOD_TAGDATATYPE_INT            = 1,
        FMOD_TAGDATATYPE_FLOAT          = 2,
        FMOD_TAGDATATYPE_STRING         = 3,
        FMOD_TAGDATATYPE_STRING_UTF16   = 4,
        FMOD_TAGDATATYPE_STRING_UTF16BE = 5,
        FMOD_TAGDATATYPE_STRING_UTF8    = 6,
        FMOD_TAGDATATYPE_MAX            = 7;

    public static final int
        FMOD_PORT_TYPE_MUSIC           = 0,
        FMOD_PORT_TYPE_COPYRIGHT_MUSIC = 1,
        FMOD_PORT_TYPE_VOICE           = 2,
        FMOD_PORT_TYPE_CONTROLLER      = 3,
        FMOD_PORT_TYPE_PERSONAL        = 4,
        FMOD_PORT_TYPE_VIBRATION       = 5,
        FMOD_PORT_TYPE_AUX             = 6,
        FMOD_PORT_TYPE_PASSTHROUGH     = 7,
        FMOD_PORT_TYPE_VR_VIBRATION    = 8,
        FMOD_PORT_TYPE_MAX             = 9;

    public static final int
        FMOD_DSP_TYPE_UNKNOWN            = 0,
        FMOD_DSP_TYPE_MIXER              = 1,
        FMOD_DSP_TYPE_OSCILLATOR         = 2,
        FMOD_DSP_TYPE_LOWPASS            = 3,
        FMOD_DSP_TYPE_ITLOWPASS          = 4,
        FMOD_DSP_TYPE_HIGHPASS           = 5,
        FMOD_DSP_TYPE_ECHO               = 6,
        FMOD_DSP_TYPE_FADER              = 7,
        FMOD_DSP_TYPE_FLANGE             = 8,
        FMOD_DSP_TYPE_DISTORTION         = 9,
        FMOD_DSP_TYPE_NORMALIZE          = 10,
        FMOD_DSP_TYPE_LIMITER            = 11,
        FMOD_DSP_TYPE_PARAMEQ            = 12,
        FMOD_DSP_TYPE_PITCHSHIFT         = 13,
        FMOD_DSP_TYPE_CHORUS             = 14,
        FMOD_DSP_TYPE_ITECHO             = 15,
        FMOD_DSP_TYPE_COMPRESSOR         = 16,
        FMOD_DSP_TYPE_SFXREVERB          = 17,
        FMOD_DSP_TYPE_LOWPASS_SIMPLE     = 18,
        FMOD_DSP_TYPE_DELAY              = 19,
        FMOD_DSP_TYPE_TREMOLO            = 20,
        FMOD_DSP_TYPE_SEND               = 21,
        FMOD_DSP_TYPE_RETURN             = 22,
        FMOD_DSP_TYPE_HIGHPASS_SIMPLE    = 23,
        FMOD_DSP_TYPE_PAN                = 24,
        FMOD_DSP_TYPE_THREE_EQ           = 25,
        FMOD_DSP_TYPE_FFT                = 26,
        FMOD_DSP_TYPE_LOUDNESS_METER     = 27,
        FMOD_DSP_TYPE_CONVOLUTIONREVERB  = 28,
        FMOD_DSP_TYPE_CHANNELMIX         = 29,
        FMOD_DSP_TYPE_TRANSCEIVER        = 30,
        FMOD_DSP_TYPE_OBJECTPAN          = 31,
        FMOD_DSP_TYPE_MULTIBAND_EQ       = 32,
        FMOD_DSP_TYPE_MULTIBAND_DYNAMICS = 33,
        FMOD_DSP_TYPE_MAX                = 34;

    public static final int
        FMOD_DSP_OSCILLATOR_TYPE = 0,
        FMOD_DSP_OSCILLATOR_RATE = 1;

    public static final int
        FMOD_DSP_LOWPASS_CUTOFF    = 0,
        FMOD_DSP_LOWPASS_RESONANCE = 1;

    public static final int
        FMOD_DSP_ITLOWPASS_CUTOFF    = 0,
        FMOD_DSP_ITLOWPASS_RESONANCE = 1;

    public static final int
        FMOD_DSP_HIGHPASS_CUTOFF    = 0,
        FMOD_DSP_HIGHPASS_RESONANCE = 1;

    public static final int
        FMOD_DSP_ECHO_DELAY           = 0,
        FMOD_DSP_ECHO_FEEDBACK        = 1,
        FMOD_DSP_ECHO_DRYLEVEL        = 2,
        FMOD_DSP_ECHO_WETLEVEL        = 3,
        FMOD_DSP_ECHO_DELAYCHANGEMODE = 4;

    public static final int
        FMOD_DSP_ECHO_DELAYCHANGEMODE_FADE = 0,
        FMOD_DSP_ECHO_DELAYCHANGEMODE_LERP = 1,
        FMOD_DSP_ECHO_DELAYCHANGEMODE_NONE = 2;

    public static final int
        FMOD_DSP_FADER_GAIN         = 0,
        FMOD_DSP_FADER_OVERALL_GAIN = 1;

    public static final int
        FMOD_DSP_FLANGE_MIX   = 0,
        FMOD_DSP_FLANGE_DEPTH = 1,
        FMOD_DSP_FLANGE_RATE  = 2;

    public static final int FMOD_DSP_DISTORTION_LEVEL = 0;

    public static final int
        FMOD_DSP_NORMALIZE_FADETIME  = 0,
        FMOD_DSP_NORMALIZE_THRESHOLD = 1,
        FMOD_DSP_NORMALIZE_MAXAMP    = 2;

    public static final int
        FMOD_DSP_LIMITER_RELEASETIME   = 0,
        FMOD_DSP_LIMITER_CEILING       = 1,
        FMOD_DSP_LIMITER_MAXIMIZERGAIN = 2,
        FMOD_DSP_LIMITER_MODE          = 3;

    public static final int
        FMOD_DSP_PARAMEQ_CENTER    = 0,
        FMOD_DSP_PARAMEQ_BANDWIDTH = 1,
        FMOD_DSP_PARAMEQ_GAIN      = 2;

    public static final int
        FMOD_DSP_MULTIBAND_EQ_A_FILTER    = 0,
        FMOD_DSP_MULTIBAND_EQ_A_FREQUENCY = 1,
        FMOD_DSP_MULTIBAND_EQ_A_Q         = 2,
        FMOD_DSP_MULTIBAND_EQ_A_GAIN      = 3,
        FMOD_DSP_MULTIBAND_EQ_B_FILTER    = 4,
        FMOD_DSP_MULTIBAND_EQ_B_FREQUENCY = 5,
        FMOD_DSP_MULTIBAND_EQ_B_Q         = 6,
        FMOD_DSP_MULTIBAND_EQ_B_GAIN      = 7,
        FMOD_DSP_MULTIBAND_EQ_C_FILTER    = 8,
        FMOD_DSP_MULTIBAND_EQ_C_FREQUENCY = 9,
        FMOD_DSP_MULTIBAND_EQ_C_Q         = 10,
        FMOD_DSP_MULTIBAND_EQ_C_GAIN      = 11,
        FMOD_DSP_MULTIBAND_EQ_D_FILTER    = 12,
        FMOD_DSP_MULTIBAND_EQ_D_FREQUENCY = 13,
        FMOD_DSP_MULTIBAND_EQ_D_Q         = 14,
        FMOD_DSP_MULTIBAND_EQ_D_GAIN      = 15,
        FMOD_DSP_MULTIBAND_EQ_E_FILTER    = 16,
        FMOD_DSP_MULTIBAND_EQ_E_FREQUENCY = 17,
        FMOD_DSP_MULTIBAND_EQ_E_Q         = 18,
        FMOD_DSP_MULTIBAND_EQ_E_GAIN      = 19;

    public static final int
        FMOD_DSP_MULTIBAND_EQ_FILTER_DISABLED      = 0,
        FMOD_DSP_MULTIBAND_EQ_FILTER_LOWPASS_12DB  = 1,
        FMOD_DSP_MULTIBAND_EQ_FILTER_LOWPASS_24DB  = 2,
        FMOD_DSP_MULTIBAND_EQ_FILTER_LOWPASS_48DB  = 3,
        FMOD_DSP_MULTIBAND_EQ_FILTER_HIGHPASS_12DB = 4,
        FMOD_DSP_MULTIBAND_EQ_FILTER_HIGHPASS_24DB = 5,
        FMOD_DSP_MULTIBAND_EQ_FILTER_HIGHPASS_48DB = 6,
        FMOD_DSP_MULTIBAND_EQ_FILTER_LOWSHELF      = 7,
        FMOD_DSP_MULTIBAND_EQ_FILTER_HIGHSHELF     = 8,
        FMOD_DSP_MULTIBAND_EQ_FILTER_PEAKING       = 9,
        FMOD_DSP_MULTIBAND_EQ_FILTER_BANDPASS      = 10,
        FMOD_DSP_MULTIBAND_EQ_FILTER_NOTCH         = 11,
        FMOD_DSP_MULTIBAND_EQ_FILTER_ALLPASS       = 12,
        FMOD_DSP_MULTIBAND_EQ_FILTER_LOWPASS_6DB   = 13,
        FMOD_DSP_MULTIBAND_EQ_FILTER_HIGHPASS_6DB  = 14;

    public static final int
        FMOD_DSP_MULTIBAND_DYNAMICS_LOWER_FREQUENCY = 0,
        FMOD_DSP_MULTIBAND_DYNAMICS_UPPER_FREQUENCY = 1,
        FMOD_DSP_MULTIBAND_DYNAMICS_LINKED          = 2,
        FMOD_DSP_MULTIBAND_DYNAMICS_USE_SIDECHAIN   = 3,
        FMOD_DSP_MULTIBAND_DYNAMICS_A_MODE          = 4,
        FMOD_DSP_MULTIBAND_DYNAMICS_A_GAIN          = 5,
        FMOD_DSP_MULTIBAND_DYNAMICS_A_THRESHOLD     = 6,
        FMOD_DSP_MULTIBAND_DYNAMICS_A_RATIO         = 7,
        FMOD_DSP_MULTIBAND_DYNAMICS_A_ATTACK        = 8,
        FMOD_DSP_MULTIBAND_DYNAMICS_A_RELEASE       = 9,
        FMOD_DSP_MULTIBAND_DYNAMICS_A_GAIN_MAKEUP   = 10,
        FMOD_DSP_MULTIBAND_DYNAMICS_A_RESPONSE_DATA = 11,
        FMOD_DSP_MULTIBAND_DYNAMICS_B_MODE          = 12,
        FMOD_DSP_MULTIBAND_DYNAMICS_B_GAIN          = 13,
        FMOD_DSP_MULTIBAND_DYNAMICS_B_THRESHOLD     = 14,
        FMOD_DSP_MULTIBAND_DYNAMICS_B_RATIO         = 15,
        FMOD_DSP_MULTIBAND_DYNAMICS_B_ATTACK        = 16,
        FMOD_DSP_MULTIBAND_DYNAMICS_B_RELEASE       = 17,
        FMOD_DSP_MULTIBAND_DYNAMICS_B_GAIN_MAKEUP   = 18,
        FMOD_DSP_MULTIBAND_DYNAMICS_B_RESPONSE_DATA = 19,
        FMOD_DSP_MULTIBAND_DYNAMICS_C_MODE          = 20,
        FMOD_DSP_MULTIBAND_DYNAMICS_C_GAIN          = 21,
        FMOD_DSP_MULTIBAND_DYNAMICS_C_THRESHOLD     = 22,
        FMOD_DSP_MULTIBAND_DYNAMICS_C_RATIO         = 23,
        FMOD_DSP_MULTIBAND_DYNAMICS_C_ATTACK        = 24,
        FMOD_DSP_MULTIBAND_DYNAMICS_C_RELEASE       = 25,
        FMOD_DSP_MULTIBAND_DYNAMICS_C_GAIN_MAKEUP   = 26,
        FMOD_DSP_MULTIBAND_DYNAMICS_C_RESPONSE_DATA = 27;

    public static final int
        FMOD_DSP_MULTIBAND_DYNAMICS_MODE_DISABLED      = 0,
        FMOD_DSP_MULTIBAND_DYNAMICS_MODE_COMPRESS_UP   = 1,
        FMOD_DSP_MULTIBAND_DYNAMICS_MODE_COMPRESS_DOWN = 2,
        FMOD_DSP_MULTIBAND_DYNAMICS_MODE_EXPAND_UP     = 3,
        FMOD_DSP_MULTIBAND_DYNAMICS_MODE_EXPAND_DOWN   = 4;

    public static final int
        FMOD_DSP_PITCHSHIFT_PITCH       = 0,
        FMOD_DSP_PITCHSHIFT_FFTSIZE     = 1,
        FMOD_DSP_PITCHSHIFT_OVERLAP     = 2,
        FMOD_DSP_PITCHSHIFT_MAXCHANNELS = 3;

    public static final int
        FMOD_DSP_CHORUS_MIX   = 0,
        FMOD_DSP_CHORUS_RATE  = 1,
        FMOD_DSP_CHORUS_DEPTH = 2;

    public static final int
        FMOD_DSP_ITECHO_WETDRYMIX  = 0,
        FMOD_DSP_ITECHO_FEEDBACK   = 1,
        FMOD_DSP_ITECHO_LEFTDELAY  = 2,
        FMOD_DSP_ITECHO_RIGHTDELAY = 3,
        FMOD_DSP_ITECHO_PANDELAY   = 4;

    public static final int
        FMOD_DSP_COMPRESSOR_THRESHOLD    = 0,
        FMOD_DSP_COMPRESSOR_RATIO        = 1,
        FMOD_DSP_COMPRESSOR_ATTACK       = 2,
        FMOD_DSP_COMPRESSOR_RELEASE      = 3,
        FMOD_DSP_COMPRESSOR_GAINMAKEUP   = 4,
        FMOD_DSP_COMPRESSOR_USESIDECHAIN = 5,
        FMOD_DSP_COMPRESSOR_LINKED       = 6;

    public static final int
        FMOD_DSP_SFXREVERB_DECAYTIME         = 0,
        FMOD_DSP_SFXREVERB_EARLYDELAY        = 1,
        FMOD_DSP_SFXREVERB_LATEDELAY         = 2,
        FMOD_DSP_SFXREVERB_HFREFERENCE       = 3,
        FMOD_DSP_SFXREVERB_HFDECAYRATIO      = 4,
        FMOD_DSP_SFXREVERB_DIFFUSION         = 5,
        FMOD_DSP_SFXREVERB_DENSITY           = 6,
        FMOD_DSP_SFXREVERB_LOWSHELFFREQUENCY = 7,
        FMOD_DSP_SFXREVERB_LOWSHELFGAIN      = 8,
        FMOD_DSP_SFXREVERB_HIGHCUT           = 9,
        FMOD_DSP_SFXREVERB_EARLYLATEMIX      = 10,
        FMOD_DSP_SFXREVERB_WETLEVEL          = 11,
        FMOD_DSP_SFXREVERB_DRYLEVEL          = 12;

    public static final int FMOD_DSP_LOWPASS_SIMPLE_CUTOFF = 0;

    public static final int
        FMOD_DSP_DELAY_CH0      = 0,
        FMOD_DSP_DELAY_CH1      = 1,
        FMOD_DSP_DELAY_CH2      = 2,
        FMOD_DSP_DELAY_CH3      = 3,
        FMOD_DSP_DELAY_CH4      = 4,
        FMOD_DSP_DELAY_CH5      = 5,
        FMOD_DSP_DELAY_CH6      = 6,
        FMOD_DSP_DELAY_CH7      = 7,
        FMOD_DSP_DELAY_CH8      = 8,
        FMOD_DSP_DELAY_CH9      = 9,
        FMOD_DSP_DELAY_CH10     = 10,
        FMOD_DSP_DELAY_CH11     = 11,
        FMOD_DSP_DELAY_CH12     = 12,
        FMOD_DSP_DELAY_CH13     = 13,
        FMOD_DSP_DELAY_CH14     = 14,
        FMOD_DSP_DELAY_CH15     = 15,
        FMOD_DSP_DELAY_MAXDELAY = 16;

    public static final int
        FMOD_DSP_TREMOLO_FREQUENCY = 0,
        FMOD_DSP_TREMOLO_DEPTH     = 1,
        FMOD_DSP_TREMOLO_SHAPE     = 2,
        FMOD_DSP_TREMOLO_SKEW      = 3,
        FMOD_DSP_TREMOLO_DUTY      = 4,
        FMOD_DSP_TREMOLO_SQUARE    = 5,
        FMOD_DSP_TREMOLO_PHASE     = 6,
        FMOD_DSP_TREMOLO_SPREAD    = 7;

    public static final int
        FMOD_DSP_SEND_RETURNID = 0,
        FMOD_DSP_SEND_LEVEL    = 1;

    public static final int
        FMOD_DSP_RETURN_ID                 = 0,
        FMOD_DSP_RETURN_INPUT_SPEAKER_MODE = 1;

    public static final int FMOD_DSP_HIGHPASS_SIMPLE_CUTOFF = 0;

    public static final int
        FMOD_DSP_PAN_2D_STEREO_MODE_DISTRIBUTED = 0,
        FMOD_DSP_PAN_2D_STEREO_MODE_DISCRETE    = 1;

    public static final int
        FMOD_DSP_PAN_MODE_MONO     = 0,
        FMOD_DSP_PAN_MODE_STEREO   = 1,
        FMOD_DSP_PAN_MODE_SURROUND = 2;

    public static final int
        FMOD_DSP_PAN_3D_ROLLOFF_LINEARSQUARED  = 0,
        FMOD_DSP_PAN_3D_ROLLOFF_LINEAR         = 1,
        FMOD_DSP_PAN_3D_ROLLOFF_INVERSE        = 2,
        FMOD_DSP_PAN_3D_ROLLOFF_INVERSETAPERED = 3,
        FMOD_DSP_PAN_3D_ROLLOFF_CUSTOM         = 4;

    public static final int
        FMOD_DSP_PAN_3D_EXTENT_MODE_AUTO = 0,
        FMOD_DSP_PAN_3D_EXTENT_MODE_USER = 1,
        FMOD_DSP_PAN_3D_EXTENT_MODE_OFF  = 2;

    public static final int
        FMOD_DSP_PAN_MODE                  = 0,
        FMOD_DSP_PAN_2D_STEREO_POSITION    = 1,
        FMOD_DSP_PAN_2D_DIRECTION          = 2,
        FMOD_DSP_PAN_2D_EXTENT             = 3,
        FMOD_DSP_PAN_2D_ROTATION           = 4,
        FMOD_DSP_PAN_2D_LFE_LEVEL          = 5,
        FMOD_DSP_PAN_2D_STEREO_MODE        = 6,
        FMOD_DSP_PAN_2D_STEREO_SEPARATION  = 7,
        FMOD_DSP_PAN_2D_STEREO_AXIS        = 8,
        FMOD_DSP_PAN_ENABLED_SPEAKERS      = 9,
        FMOD_DSP_PAN_3D_POSITION           = 10,
        FMOD_DSP_PAN_3D_ROLLOFF            = 11,
        FMOD_DSP_PAN_3D_MIN_DISTANCE       = 12,
        FMOD_DSP_PAN_3D_MAX_DISTANCE       = 13,
        FMOD_DSP_PAN_3D_EXTENT_MODE        = 14,
        FMOD_DSP_PAN_3D_SOUND_SIZE         = 15,
        FMOD_DSP_PAN_3D_MIN_EXTENT         = 16,
        FMOD_DSP_PAN_3D_PAN_BLEND          = 17,
        FMOD_DSP_PAN_LFE_UPMIX_ENABLED     = 18,
        FMOD_DSP_PAN_OVERALL_GAIN          = 19,
        FMOD_DSP_PAN_SURROUND_SPEAKER_MODE = 20,
        FMOD_DSP_PAN_2D_HEIGHT_BLEND       = 21,
        FMOD_DSP_PAN_ATTENUATION_RANGE     = 22,
        FMOD_DSP_PAN_OVERRIDE_RANGE        = 23;

    public static final int
        FMOD_DSP_THREE_EQ_CROSSOVERSLOPE_12DB = 0,
        FMOD_DSP_THREE_EQ_CROSSOVERSLOPE_24DB = 1,
        FMOD_DSP_THREE_EQ_CROSSOVERSLOPE_48DB = 2;

    public static final int
        FMOD_DSP_THREE_EQ_LOWGAIN        = 0,
        FMOD_DSP_THREE_EQ_MIDGAIN        = 1,
        FMOD_DSP_THREE_EQ_HIGHGAIN       = 2,
        FMOD_DSP_THREE_EQ_LOWCROSSOVER   = 3,
        FMOD_DSP_THREE_EQ_HIGHCROSSOVER  = 4,
        FMOD_DSP_THREE_EQ_CROSSOVERSLOPE = 5;

    public static final int
        FMOD_DSP_FFT_WINDOW_RECT           = 0,
        FMOD_DSP_FFT_WINDOW_TRIANGLE       = 1,
        FMOD_DSP_FFT_WINDOW_HAMMING        = 2,
        FMOD_DSP_FFT_WINDOW_HANNING        = 3,
        FMOD_DSP_FFT_WINDOW_BLACKMAN       = 4,
        FMOD_DSP_FFT_WINDOW_BLACKMANHARRIS = 5;

    public static final int
        FMOD_DSP_FFT_DOWNMIX_NONE = 0,
        FMOD_DSP_FFT_DOWNMIX_MONO = 1;

    public static final int
        FMOD_DSP_FFT_WINDOWSIZE        = 0,
        FMOD_DSP_FFT_WINDOW            = 1,
        FMOD_DSP_FFT_BAND_START_FREQ   = 2,
        FMOD_DSP_FFT_BAND_STOP_FREQ    = 3,
        FMOD_DSP_FFT_SPECTRUMDATA      = 4,
        FMOD_DSP_FFT_RMS               = 5,
        FMOD_DSP_FFT_SPECTRAL_CENTROID = 6,
        FMOD_DSP_FFT_IMMEDIATE_MODE    = 7,
        FMOD_DSP_FFT_DOWNMIX           = 8,
        FMOD_DSP_FFT_CHANNEL           = 9;

    public static final int
        FMOD_DSP_LOUDNESS_METER_STATE     = 0,
        FMOD_DSP_LOUDNESS_METER_WEIGHTING = 1,
        FMOD_DSP_LOUDNESS_METER_INFO      = 2;

    public static final int
        FMOD_DSP_LOUDNESS_METER_STATE_RESET_INTEGRATED = -3,
        FMOD_DSP_LOUDNESS_METER_STATE_RESET_MAXPEAK    = -2,
        FMOD_DSP_LOUDNESS_METER_STATE_RESET_ALL        = -1,
        FMOD_DSP_LOUDNESS_METER_STATE_PAUSED           = 0,
        FMOD_DSP_LOUDNESS_METER_STATE_ANALYZING        = 1;

    public static final int
        FMOD_DSP_CONVOLUTION_REVERB_PARAM_IR     = 0,
        FMOD_DSP_CONVOLUTION_REVERB_PARAM_WET    = 1,
        FMOD_DSP_CONVOLUTION_REVERB_PARAM_DRY    = 2,
        FMOD_DSP_CONVOLUTION_REVERB_PARAM_LINKED = 3;

    public static final int
        FMOD_DSP_CHANNELMIX_OUTPUT_DEFAULT          = 0,
        FMOD_DSP_CHANNELMIX_OUTPUT_ALLMONO          = 1,
        FMOD_DSP_CHANNELMIX_OUTPUT_ALLSTEREO        = 2,
        FMOD_DSP_CHANNELMIX_OUTPUT_ALLQUAD          = 3,
        FMOD_DSP_CHANNELMIX_OUTPUT_ALL5POINT1       = 4,
        FMOD_DSP_CHANNELMIX_OUTPUT_ALL7POINT1       = 5,
        FMOD_DSP_CHANNELMIX_OUTPUT_ALLLFE           = 6,
        FMOD_DSP_CHANNELMIX_OUTPUT_ALL7POINT1POINT4 = 7;

    public static final int
        FMOD_DSP_CHANNELMIX_OUTPUTGROUPING = 0,
        FMOD_DSP_CHANNELMIX_GAIN_CH0       = 1,
        FMOD_DSP_CHANNELMIX_GAIN_CH1       = 2,
        FMOD_DSP_CHANNELMIX_GAIN_CH2       = 3,
        FMOD_DSP_CHANNELMIX_GAIN_CH3       = 4,
        FMOD_DSP_CHANNELMIX_GAIN_CH4       = 5,
        FMOD_DSP_CHANNELMIX_GAIN_CH5       = 6,
        FMOD_DSP_CHANNELMIX_GAIN_CH6       = 7,
        FMOD_DSP_CHANNELMIX_GAIN_CH7       = 8,
        FMOD_DSP_CHANNELMIX_GAIN_CH8       = 9,
        FMOD_DSP_CHANNELMIX_GAIN_CH9       = 10,
        FMOD_DSP_CHANNELMIX_GAIN_CH10      = 11,
        FMOD_DSP_CHANNELMIX_GAIN_CH11      = 12,
        FMOD_DSP_CHANNELMIX_GAIN_CH12      = 13,
        FMOD_DSP_CHANNELMIX_GAIN_CH13      = 14,
        FMOD_DSP_CHANNELMIX_GAIN_CH14      = 15,
        FMOD_DSP_CHANNELMIX_GAIN_CH15      = 16,
        FMOD_DSP_CHANNELMIX_GAIN_CH16      = 17,
        FMOD_DSP_CHANNELMIX_GAIN_CH17      = 18,
        FMOD_DSP_CHANNELMIX_GAIN_CH18      = 19,
        FMOD_DSP_CHANNELMIX_GAIN_CH19      = 20,
        FMOD_DSP_CHANNELMIX_GAIN_CH20      = 21,
        FMOD_DSP_CHANNELMIX_GAIN_CH21      = 22,
        FMOD_DSP_CHANNELMIX_GAIN_CH22      = 23,
        FMOD_DSP_CHANNELMIX_GAIN_CH23      = 24,
        FMOD_DSP_CHANNELMIX_GAIN_CH24      = 25,
        FMOD_DSP_CHANNELMIX_GAIN_CH25      = 26,
        FMOD_DSP_CHANNELMIX_GAIN_CH26      = 27,
        FMOD_DSP_CHANNELMIX_GAIN_CH27      = 28,
        FMOD_DSP_CHANNELMIX_GAIN_CH28      = 29,
        FMOD_DSP_CHANNELMIX_GAIN_CH29      = 30,
        FMOD_DSP_CHANNELMIX_GAIN_CH30      = 31,
        FMOD_DSP_CHANNELMIX_GAIN_CH31      = 32,
        FMOD_DSP_CHANNELMIX_OUTPUT_CH0     = 33,
        FMOD_DSP_CHANNELMIX_OUTPUT_CH1     = 34,
        FMOD_DSP_CHANNELMIX_OUTPUT_CH2     = 35,
        FMOD_DSP_CHANNELMIX_OUTPUT_CH3     = 36,
        FMOD_DSP_CHANNELMIX_OUTPUT_CH4     = 37,
        FMOD_DSP_CHANNELMIX_OUTPUT_CH5     = 38,
        FMOD_DSP_CHANNELMIX_OUTPUT_CH6     = 39,
        FMOD_DSP_CHANNELMIX_OUTPUT_CH7     = 40,
        FMOD_DSP_CHANNELMIX_OUTPUT_CH8     = 41,
        FMOD_DSP_CHANNELMIX_OUTPUT_CH9     = 42,
        FMOD_DSP_CHANNELMIX_OUTPUT_CH10    = 43,
        FMOD_DSP_CHANNELMIX_OUTPUT_CH11    = 44,
        FMOD_DSP_CHANNELMIX_OUTPUT_CH12    = 45,
        FMOD_DSP_CHANNELMIX_OUTPUT_CH13    = 46,
        FMOD_DSP_CHANNELMIX_OUTPUT_CH14    = 47,
        FMOD_DSP_CHANNELMIX_OUTPUT_CH15    = 48,
        FMOD_DSP_CHANNELMIX_OUTPUT_CH16    = 49,
        FMOD_DSP_CHANNELMIX_OUTPUT_CH17    = 50,
        FMOD_DSP_CHANNELMIX_OUTPUT_CH18    = 51,
        FMOD_DSP_CHANNELMIX_OUTPUT_CH19    = 52,
        FMOD_DSP_CHANNELMIX_OUTPUT_CH20    = 53,
        FMOD_DSP_CHANNELMIX_OUTPUT_CH21    = 54,
        FMOD_DSP_CHANNELMIX_OUTPUT_CH22    = 55,
        FMOD_DSP_CHANNELMIX_OUTPUT_CH23    = 56,
        FMOD_DSP_CHANNELMIX_OUTPUT_CH24    = 57,
        FMOD_DSP_CHANNELMIX_OUTPUT_CH25    = 58,
        FMOD_DSP_CHANNELMIX_OUTPUT_CH26    = 59,
        FMOD_DSP_CHANNELMIX_OUTPUT_CH27    = 60,
        FMOD_DSP_CHANNELMIX_OUTPUT_CH28    = 61,
        FMOD_DSP_CHANNELMIX_OUTPUT_CH29    = 62,
        FMOD_DSP_CHANNELMIX_OUTPUT_CH30    = 63,
        FMOD_DSP_CHANNELMIX_OUTPUT_CH31    = 64;

    public static final int
        FMOD_DSP_TRANSCEIVER_SPEAKERMODE_AUTO     = -1,
        FMOD_DSP_TRANSCEIVER_SPEAKERMODE_MONO     = 0,
        FMOD_DSP_TRANSCEIVER_SPEAKERMODE_STEREO   = 1,
        FMOD_DSP_TRANSCEIVER_SPEAKERMODE_SURROUND = 2;

    public static final int
        FMOD_DSP_TRANSCEIVER_TRANSMIT            = 0,
        FMOD_DSP_TRANSCEIVER_GAIN                = 1,
        FMOD_DSP_TRANSCEIVER_CHANNEL             = 2,
        FMOD_DSP_TRANSCEIVER_TRANSMITSPEAKERMODE = 3;

    public static final int
        FMOD_DSP_OBJECTPAN_3D_POSITION       = 0,
        FMOD_DSP_OBJECTPAN_3D_ROLLOFF        = 1,
        FMOD_DSP_OBJECTPAN_3D_MIN_DISTANCE   = 2,
        FMOD_DSP_OBJECTPAN_3D_MAX_DISTANCE   = 3,
        FMOD_DSP_OBJECTPAN_3D_EXTENT_MODE    = 4,
        FMOD_DSP_OBJECTPAN_3D_SOUND_SIZE     = 5,
        FMOD_DSP_OBJECTPAN_3D_MIN_EXTENT     = 6,
        FMOD_DSP_OBJECTPAN_OVERALL_GAIN      = 7,
        FMOD_DSP_OBJECTPAN_OUTPUTGAIN        = 8,
        FMOD_DSP_OBJECTPAN_ATTENUATION_RANGE = 9,
        FMOD_DSP_OBJECTPAN_OVERRIDE_RANGE    = 10;

    public static final int
        FMOD_DSP_PROCESS_PERFORM = 0,
        FMOD_DSP_PROCESS_QUERY   = 1;

    public static final int
        FMOD_DSP_PAN_SURROUND_DEFAULT             = 0,
        FMOD_DSP_PAN_SURROUND_ROTATION_NOT_BIASED = 1;

    public static final int
        FMOD_DSP_PARAMETER_TYPE_FLOAT = 0,
        FMOD_DSP_PARAMETER_TYPE_INT   = 1,
        FMOD_DSP_PARAMETER_TYPE_BOOL  = 2,
        FMOD_DSP_PARAMETER_TYPE_DATA  = 3,
        FMOD_DSP_PARAMETER_TYPE_MAX   = 4;

    public static final int
        FMOD_DSP_PARAMETER_FLOAT_MAPPING_TYPE_LINEAR           = 0,
        FMOD_DSP_PARAMETER_FLOAT_MAPPING_TYPE_AUTO             = 1,
        FMOD_DSP_PARAMETER_FLOAT_MAPPING_TYPE_PIECEWISE_LINEAR = 2;

    public static final int
        FMOD_DSP_PARAMETER_DATA_TYPE_USER               = 0,
        FMOD_DSP_PARAMETER_DATA_TYPE_OVERALLGAIN        = -1,
        FMOD_DSP_PARAMETER_DATA_TYPE_3DATTRIBUTES       = -2,
        FMOD_DSP_PARAMETER_DATA_TYPE_SIDECHAIN          = -3,
        FMOD_DSP_PARAMETER_DATA_TYPE_FFT                = -4,
        FMOD_DSP_PARAMETER_DATA_TYPE_3DATTRIBUTES_MULTI = -5,
        FMOD_DSP_PARAMETER_DATA_TYPE_ATTENUATION_RANGE  = -6,
        FMOD_DSP_PARAMETER_DATA_TYPE_DYNAMIC_RESPONSE   = -7,
        FMOD_DSP_PARAMETER_DATA_TYPE_FINITE_LENGTH      = -8;

    protected FMOD() {
        throw new UnsupportedOperationException();
    }

    // --- [ FMOD_Memory_Initialize ] ---

    /** {@code FMOD_RESULT FMOD_Memory_Initialize(void * poolmem, int poollen, FMOD_MEMORY_ALLOC_CALLBACK useralloc, FMOD_MEMORY_REALLOC_CALLBACK userrealloc, FMOD_MEMORY_FREE_CALLBACK userfree, FMOD_MEMORY_TYPE memtypeflags)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Memory_Initialize(@Nullable @NativeType("void *") ByteBuffer poolmem, @Nullable FMOD_MEMORY_ALLOC_CALLBACK useralloc, @Nullable FMOD_MEMORY_REALLOC_CALLBACK userrealloc, @Nullable FMOD_MEMORY_FREE_CALLBACK userfree, @NativeType("FMOD_MEMORY_TYPE") int memtypeflags) {
        return $.Memory_Initialize(memAddressSafe(poolmem), remainingSafe(poolmem), memAddressSafe(useralloc), memAddressSafe(userrealloc), memAddressSafe(userfree), memtypeflags);
    }

    // --- [ FMOD_Memory_GetStats ] ---

    /** {@code FMOD_RESULT FMOD_Memory_GetStats(int * currentalloced, int * maxalloced, FMOD_BOOL blocking)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Memory_GetStats(@Nullable @NativeType("int *") IntBuffer currentalloced, @Nullable @NativeType("int *") IntBuffer maxalloced, @NativeType("FMOD_BOOL") int blocking) {
        if (CHECKS) {
            checkSafe(currentalloced, 1);
            checkSafe(maxalloced, 1);
        }
        return $.Memory_GetStats(memAddressSafe(currentalloced), memAddressSafe(maxalloced), blocking);
    }

    // --- [ FMOD_Debug_Initialize ] ---

    /** {@code FMOD_RESULT FMOD_Debug_Initialize(FMOD_DEBUG_FLAGS flags, FMOD_DEBUG_MODE mode, FMOD_DEBUG_CALLBACK callback, char const * filename)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Debug_Initialize(@NativeType("FMOD_DEBUG_FLAGS") int flags, @NativeType("FMOD_DEBUG_MODE") int mode, @Nullable FMOD_DEBUG_CALLBACK callback, @Nullable @NativeType("char const *") ByteBuffer filename) {
        if (CHECKS) {
            checkNT1Safe(filename);
        }
        return $.Debug_Initialize(flags, mode, memAddressSafe(callback), memAddressSafe(filename));
    }

    /** {@code FMOD_RESULT FMOD_Debug_Initialize(FMOD_DEBUG_FLAGS flags, FMOD_DEBUG_MODE mode, FMOD_DEBUG_CALLBACK callback, char const * filename)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Debug_Initialize(@NativeType("FMOD_DEBUG_FLAGS") int flags, @NativeType("FMOD_DEBUG_MODE") int mode, @Nullable FMOD_DEBUG_CALLBACK callback, @Nullable @NativeType("char const *") CharSequence filename) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8Safe(filename, true);
            var filenameEncoded = filename == null ? NULL : stack.getPointerAddress();
            return $.Debug_Initialize(flags, mode, memAddressSafe(callback), filenameEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ FMOD_File_SetDiskBusy ] ---

    /** {@code FMOD_RESULT FMOD_File_SetDiskBusy(int busy)} */
    public static @NativeType("FMOD_RESULT") int FMOD_File_SetDiskBusy(int busy) {
        return $.File_SetDiskBusy(busy);
    }

    // --- [ FMOD_File_GetDiskBusy ] ---

    /** {@code FMOD_RESULT FMOD_File_GetDiskBusy(int * busy)} */
    public static @NativeType("FMOD_RESULT") int FMOD_File_GetDiskBusy(@NativeType("int *") IntBuffer busy) {
        if (CHECKS) {
            check(busy, 1);
        }
        return $.File_GetDiskBusy(memAddress(busy));
    }

    // --- [ FMOD_Thread_SetAttributes ] ---

    /** {@code FMOD_RESULT FMOD_Thread_SetAttributes(FMOD_THREAD_TYPE type, FMOD_THREAD_AFFINITY affinity, FMOD_THREAD_PRIORITY priority, FMOD_THREAD_STACK_SIZE stacksize)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Thread_SetAttributes(@NativeType("FMOD_THREAD_TYPE") int type, @NativeType("FMOD_THREAD_AFFINITY") long affinity, @NativeType("FMOD_THREAD_PRIORITY") int priority, @NativeType("FMOD_THREAD_STACK_SIZE") int stacksize) {
        return $.Thread_SetAttributes(type, affinity, priority, stacksize);
    }

    // --- [ FMOD_System_Create ] ---

    /** {@code FMOD_RESULT FMOD_System_Create(FMOD_SYSTEM ** system, unsigned int headerversion)} */
    public static @NativeType("FMOD_RESULT") int FMOD_System_Create(@NativeType("FMOD_SYSTEM **") PointerBuffer system, @NativeType("unsigned int") int headerversion) {
        if (CHECKS) {
            check(system, 1);
        }
        return $.System_Create(memAddress(system), headerversion);
    }

    // --- [ FMOD_System_Release ] ---

    /** {@code FMOD_RESULT FMOD_System_Release(FMOD_SYSTEM * system)} */
    public static @NativeType("FMOD_RESULT") int FMOD_System_Release(@NativeType("FMOD_SYSTEM *") long system) {
        return $.System_Release(system);
    }

    // --- [ FMOD_System_SetOutput ] ---

    /** {@code FMOD_RESULT FMOD_System_SetOutput(FMOD_SYSTEM * system, FMOD_OUTPUTTYPE output)} */
    public static @NativeType("FMOD_RESULT") int FMOD_System_SetOutput(@NativeType("FMOD_SYSTEM *") long system, @NativeType("FMOD_OUTPUTTYPE") int output) {
        return $.System_SetOutput(system, output);
    }

    // --- [ FMOD_System_GetOutput ] ---

    /** {@code FMOD_RESULT FMOD_System_GetOutput(FMOD_SYSTEM * system, FMOD_OUTPUTTYPE * output)} */
    public static @NativeType("FMOD_RESULT") int FMOD_System_GetOutput(@NativeType("FMOD_SYSTEM *") long system, @NativeType("FMOD_OUTPUTTYPE *") IntBuffer output) {
        if (CHECKS) {
            check(output, 1);
        }
        return $.System_GetOutput(system, memAddress(output));
    }

    // --- [ FMOD_System_GetNumDrivers ] ---

    /** {@code FMOD_RESULT FMOD_System_GetNumDrivers(FMOD_SYSTEM * system, int * numdrivers)} */
    public static @NativeType("FMOD_RESULT") int FMOD_System_GetNumDrivers(@NativeType("FMOD_SYSTEM *") long system, @NativeType("int *") IntBuffer numdrivers) {
        if (CHECKS) {
            check(numdrivers, 1);
        }
        return $.System_GetNumDrivers(system, memAddress(numdrivers));
    }

    // --- [ FMOD_System_GetDriverInfo ] ---

    /** {@code FMOD_RESULT FMOD_System_GetDriverInfo(FMOD_SYSTEM * system, int id, char * name, int namelen, FMOD_GUID * guid, int * systemrate, FMOD_SPEAKERMODE * speakermode, int * speakermodechannels)} */
    public static @NativeType("FMOD_RESULT") int FMOD_System_GetDriverInfo(@NativeType("FMOD_SYSTEM *") long system, int id, @Nullable @NativeType("char *") ByteBuffer name, @Nullable @NativeType("FMOD_GUID *") FMOD_GUID guid, @Nullable @NativeType("int *") IntBuffer systemrate, @Nullable @NativeType("FMOD_SPEAKERMODE *") IntBuffer speakermode, @Nullable @NativeType("int *") IntBuffer speakermodechannels) {
        if (CHECKS) {
            checkSafe(systemrate, 1);
            checkSafe(speakermode, 1);
            checkSafe(speakermodechannels, 1);
        }
        return $.System_GetDriverInfo(system, id, memAddressSafe(name), remainingSafe(name), memAddressSafe(guid), memAddressSafe(systemrate), memAddressSafe(speakermode), memAddressSafe(speakermodechannels));
    }

    // --- [ FMOD_System_SetDriver ] ---

    /** {@code FMOD_RESULT FMOD_System_SetDriver(FMOD_SYSTEM * system, int driver)} */
    public static @NativeType("FMOD_RESULT") int FMOD_System_SetDriver(@NativeType("FMOD_SYSTEM *") long system, int driver) {
        return $.System_SetDriver(system, driver);
    }

    // --- [ FMOD_System_GetDriver ] ---

    /** {@code FMOD_RESULT FMOD_System_GetDriver(FMOD_SYSTEM * system, int * driver)} */
    public static @NativeType("FMOD_RESULT") int FMOD_System_GetDriver(@NativeType("FMOD_SYSTEM *") long system, @NativeType("int *") IntBuffer driver) {
        if (CHECKS) {
            check(driver, 1);
        }
        return $.System_GetDriver(system, memAddress(driver));
    }

    // --- [ FMOD_System_SetSoftwareChannels ] ---

    /** {@code FMOD_RESULT FMOD_System_SetSoftwareChannels(FMOD_SYSTEM * system, int numsoftwarechannels)} */
    public static @NativeType("FMOD_RESULT") int FMOD_System_SetSoftwareChannels(@NativeType("FMOD_SYSTEM *") long system, int numsoftwarechannels) {
        return $.System_SetSoftwareChannels(system, numsoftwarechannels);
    }

    // --- [ FMOD_System_GetSoftwareChannels ] ---

    /** {@code FMOD_RESULT FMOD_System_GetSoftwareChannels(FMOD_SYSTEM * system, int * numsoftwarechannels)} */
    public static @NativeType("FMOD_RESULT") int FMOD_System_GetSoftwareChannels(@NativeType("FMOD_SYSTEM *") long system, @NativeType("int *") IntBuffer numsoftwarechannels) {
        if (CHECKS) {
            check(numsoftwarechannels, 1);
        }
        return $.System_GetSoftwareChannels(system, memAddress(numsoftwarechannels));
    }

    // --- [ FMOD_System_SetSoftwareFormat ] ---

    /** {@code FMOD_RESULT FMOD_System_SetSoftwareFormat(FMOD_SYSTEM * system, int samplerate, FMOD_SPEAKERMODE speakermode, int numrawspeakers)} */
    public static @NativeType("FMOD_RESULT") int FMOD_System_SetSoftwareFormat(@NativeType("FMOD_SYSTEM *") long system, int samplerate, @NativeType("FMOD_SPEAKERMODE") int speakermode, int numrawspeakers) {
        return $.System_SetSoftwareFormat(system, samplerate, speakermode, numrawspeakers);
    }

    // --- [ FMOD_System_GetSoftwareFormat ] ---

    /** {@code FMOD_RESULT FMOD_System_GetSoftwareFormat(FMOD_SYSTEM * system, int * samplerate, FMOD_SPEAKERMODE * speakermode, int * numrawspeakers)} */
    public static @NativeType("FMOD_RESULT") int FMOD_System_GetSoftwareFormat(@NativeType("FMOD_SYSTEM *") long system, @Nullable @NativeType("int *") IntBuffer samplerate, @Nullable @NativeType("FMOD_SPEAKERMODE *") IntBuffer speakermode, @Nullable @NativeType("int *") IntBuffer numrawspeakers) {
        if (CHECKS) {
            checkSafe(samplerate, 1);
            checkSafe(speakermode, 1);
            checkSafe(numrawspeakers, 1);
        }
        return $.System_GetSoftwareFormat(system, memAddressSafe(samplerate), memAddressSafe(speakermode), memAddressSafe(numrawspeakers));
    }

    // --- [ FMOD_System_SetDSPBufferSize ] ---

    /** {@code FMOD_RESULT FMOD_System_SetDSPBufferSize(FMOD_SYSTEM * system, unsigned int bufferlength, int numbuffers)} */
    public static @NativeType("FMOD_RESULT") int FMOD_System_SetDSPBufferSize(@NativeType("FMOD_SYSTEM *") long system, @NativeType("unsigned int") int bufferlength, int numbuffers) {
        return $.System_SetDSPBufferSize(system, bufferlength, numbuffers);
    }

    // --- [ FMOD_System_GetDSPBufferSize ] ---

    /** {@code FMOD_RESULT FMOD_System_GetDSPBufferSize(FMOD_SYSTEM * system, unsigned int * bufferlength, int * numbuffers)} */
    public static @NativeType("FMOD_RESULT") int FMOD_System_GetDSPBufferSize(@NativeType("FMOD_SYSTEM *") long system, @Nullable @NativeType("unsigned int *") IntBuffer bufferlength, @Nullable @NativeType("int *") IntBuffer numbuffers) {
        if (CHECKS) {
            checkSafe(bufferlength, 1);
            checkSafe(numbuffers, 1);
        }
        return $.System_GetDSPBufferSize(system, memAddressSafe(bufferlength), memAddressSafe(numbuffers));
    }

    // --- [ FMOD_System_SetFileSystem ] ---

    /** {@code FMOD_RESULT FMOD_System_SetFileSystem(FMOD_SYSTEM * system, FMOD_FILE_OPEN_CALLBACK useropen, FMOD_FILE_CLOSE_CALLBACK userclose, FMOD_FILE_READ_CALLBACK userread, FMOD_FILE_SEEK_CALLBACK userseek, FMOD_FILE_ASYNCREAD_CALLBACK userasyncread, FMOD_FILE_ASYNCCANCEL_CALLBACK userasynccancel, int blockalign)} */
    public static @NativeType("FMOD_RESULT") int FMOD_System_SetFileSystem(@NativeType("FMOD_SYSTEM *") long system, @Nullable FMOD_FILE_OPEN_CALLBACK useropen, @Nullable FMOD_FILE_CLOSE_CALLBACK userclose, @Nullable FMOD_FILE_READ_CALLBACK userread, @Nullable FMOD_FILE_SEEK_CALLBACK userseek, @Nullable FMOD_FILE_ASYNCREAD_CALLBACK userasyncread, @Nullable FMOD_FILE_ASYNCCANCEL_CALLBACK userasynccancel, int blockalign) {
        return $.System_SetFileSystem(system, memAddressSafe(useropen), memAddressSafe(userclose), memAddressSafe(userread), memAddressSafe(userseek), memAddressSafe(userasyncread), memAddressSafe(userasynccancel), blockalign);
    }

    // --- [ FMOD_System_AttachFileSystem ] ---

    /** {@code FMOD_RESULT FMOD_System_AttachFileSystem(FMOD_SYSTEM * system, FMOD_FILE_OPEN_CALLBACK useropen, FMOD_FILE_CLOSE_CALLBACK userclose, FMOD_FILE_READ_CALLBACK userread, FMOD_FILE_SEEK_CALLBACK userseek)} */
    public static @NativeType("FMOD_RESULT") int FMOD_System_AttachFileSystem(@NativeType("FMOD_SYSTEM *") long system, @Nullable FMOD_FILE_OPEN_CALLBACK useropen, @Nullable FMOD_FILE_CLOSE_CALLBACK userclose, @Nullable FMOD_FILE_READ_CALLBACK userread, @Nullable FMOD_FILE_SEEK_CALLBACK userseek) {
        return $.System_AttachFileSystem(system, memAddressSafe(useropen), memAddressSafe(userclose), memAddressSafe(userread), memAddressSafe(userseek));
    }

    // --- [ FMOD_System_SetAdvancedSettings ] ---

    /** {@code FMOD_RESULT FMOD_System_SetAdvancedSettings(FMOD_SYSTEM * system, FMOD_ADVANCEDSETTINGS * settings)} */
    public static @NativeType("FMOD_RESULT") int FMOD_System_SetAdvancedSettings(@NativeType("FMOD_SYSTEM *") long system, @NativeType("FMOD_ADVANCEDSETTINGS *") FMOD_ADVANCEDSETTINGS settings) {
        return $.System_SetAdvancedSettings(system, settings.address());
    }

    // --- [ FMOD_System_GetAdvancedSettings ] ---

    /** {@code FMOD_RESULT FMOD_System_GetAdvancedSettings(FMOD_SYSTEM * system, FMOD_ADVANCEDSETTINGS * settings)} */
    public static @NativeType("FMOD_RESULT") int FMOD_System_GetAdvancedSettings(@NativeType("FMOD_SYSTEM *") long system, @NativeType("FMOD_ADVANCEDSETTINGS *") FMOD_ADVANCEDSETTINGS settings) {
        return $.System_GetAdvancedSettings(system, settings.address());
    }

    // --- [ FMOD_System_SetCallback ] ---

    /** {@code FMOD_RESULT FMOD_System_SetCallback(FMOD_SYSTEM * system, FMOD_SYSTEM_CALLBACK callback, FMOD_SYSTEM_CALLBACK_TYPE callbackmask)} */
    public static @NativeType("FMOD_RESULT") int FMOD_System_SetCallback(@NativeType("FMOD_SYSTEM *") long system, FMOD_SYSTEM_CALLBACK callback, @NativeType("FMOD_SYSTEM_CALLBACK_TYPE") int callbackmask) {
        return $.System_SetCallback(system, callback.address(), callbackmask);
    }

    // --- [ FMOD_System_SetPluginPath ] ---

    /** {@code FMOD_RESULT FMOD_System_SetPluginPath(FMOD_SYSTEM * system, char const * path)} */
    public static @NativeType("FMOD_RESULT") int FMOD_System_SetPluginPath(@NativeType("FMOD_SYSTEM *") long system, @NativeType("char const *") ByteBuffer path) {
        if (CHECKS) {
            checkNT1(path);
        }
        return $.System_SetPluginPath(system, memAddress(path));
    }

    /** {@code FMOD_RESULT FMOD_System_SetPluginPath(FMOD_SYSTEM * system, char const * path)} */
    public static @NativeType("FMOD_RESULT") int FMOD_System_SetPluginPath(@NativeType("FMOD_SYSTEM *") long system, @NativeType("char const *") CharSequence path) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(path, true);
            var pathEncoded = stack.getPointerAddress();
            return $.System_SetPluginPath(system, pathEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ FMOD_System_LoadPlugin ] ---

    /** {@code FMOD_RESULT FMOD_System_LoadPlugin(FMOD_SYSTEM * system, char const * filename, unsigned int * handle, unsigned int priority)} */
    public static @NativeType("FMOD_RESULT") int FMOD_System_LoadPlugin(@NativeType("FMOD_SYSTEM *") long system, @NativeType("char const *") ByteBuffer filename, @NativeType("unsigned int *") IntBuffer handle, @NativeType("unsigned int") int priority) {
        if (CHECKS) {
            checkNT1(filename);
            check(handle, 1);
        }
        return $.System_LoadPlugin(system, memAddress(filename), memAddress(handle), priority);
    }

    /** {@code FMOD_RESULT FMOD_System_LoadPlugin(FMOD_SYSTEM * system, char const * filename, unsigned int * handle, unsigned int priority)} */
    public static @NativeType("FMOD_RESULT") int FMOD_System_LoadPlugin(@NativeType("FMOD_SYSTEM *") long system, @NativeType("char const *") CharSequence filename, @NativeType("unsigned int *") IntBuffer handle, @NativeType("unsigned int") int priority) {
        if (CHECKS) {
            check(handle, 1);
        }
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(filename, true);
            var filenameEncoded = stack.getPointerAddress();
            return $.System_LoadPlugin(system, filenameEncoded, memAddress(handle), priority);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ FMOD_System_UnloadPlugin ] ---

    /** {@code FMOD_RESULT FMOD_System_UnloadPlugin(FMOD_SYSTEM * system, unsigned int handle)} */
    public static @NativeType("FMOD_RESULT") int FMOD_System_UnloadPlugin(@NativeType("FMOD_SYSTEM *") long system, @NativeType("unsigned int") int handle) {
        return $.System_UnloadPlugin(system, handle);
    }

    // --- [ FMOD_System_GetNumNestedPlugins ] ---

    /** {@code FMOD_RESULT FMOD_System_GetNumNestedPlugins(FMOD_SYSTEM * system, unsigned int handle, int * count)} */
    public static @NativeType("FMOD_RESULT") int FMOD_System_GetNumNestedPlugins(@NativeType("FMOD_SYSTEM *") long system, @NativeType("unsigned int") int handle, @NativeType("int *") IntBuffer count) {
        if (CHECKS) {
            check(count, 1);
        }
        return $.System_GetNumNestedPlugins(system, handle, memAddress(count));
    }

    // --- [ FMOD_System_GetNestedPlugin ] ---

    /** {@code FMOD_RESULT FMOD_System_GetNestedPlugin(FMOD_SYSTEM * system, unsigned int handle, int index, unsigned int * nestedhandle)} */
    public static @NativeType("FMOD_RESULT") int FMOD_System_GetNestedPlugin(@NativeType("FMOD_SYSTEM *") long system, @NativeType("unsigned int") int handle, int index, @NativeType("unsigned int *") IntBuffer nestedhandle) {
        if (CHECKS) {
            check(nestedhandle, 1);
        }
        return $.System_GetNestedPlugin(system, handle, index, memAddress(nestedhandle));
    }

    // --- [ FMOD_System_GetNumPlugins ] ---

    /** {@code FMOD_RESULT FMOD_System_GetNumPlugins(FMOD_SYSTEM * system, FMOD_PLUGINTYPE plugintype, int * numplugins)} */
    public static @NativeType("FMOD_RESULT") int FMOD_System_GetNumPlugins(@NativeType("FMOD_SYSTEM *") long system, @NativeType("FMOD_PLUGINTYPE") int plugintype, @NativeType("int *") IntBuffer numplugins) {
        if (CHECKS) {
            check(numplugins, 1);
        }
        return $.System_GetNumPlugins(system, plugintype, memAddress(numplugins));
    }

    // --- [ FMOD_System_GetPluginHandle ] ---

    /** {@code FMOD_RESULT FMOD_System_GetPluginHandle(FMOD_SYSTEM * system, FMOD_PLUGINTYPE plugintype, int index, unsigned int * handle)} */
    public static @NativeType("FMOD_RESULT") int FMOD_System_GetPluginHandle(@NativeType("FMOD_SYSTEM *") long system, @NativeType("FMOD_PLUGINTYPE") int plugintype, int index, @NativeType("unsigned int *") IntBuffer handle) {
        if (CHECKS) {
            check(handle, 1);
        }
        return $.System_GetPluginHandle(system, plugintype, index, memAddress(handle));
    }

    // --- [ FMOD_System_GetPluginInfo ] ---

    /** {@code FMOD_RESULT FMOD_System_GetPluginInfo(FMOD_SYSTEM * system, unsigned int handle, FMOD_PLUGINTYPE * plugintype, char * name, int namelen, unsigned int * version)} */
    public static @NativeType("FMOD_RESULT") int FMOD_System_GetPluginInfo(@NativeType("FMOD_SYSTEM *") long system, @NativeType("unsigned int") int handle, @Nullable @NativeType("FMOD_PLUGINTYPE *") IntBuffer plugintype, @Nullable @NativeType("char *") ByteBuffer name, @Nullable @NativeType("unsigned int *") IntBuffer version) {
        if (CHECKS) {
            checkSafe(plugintype, 1);
            checkSafe(version, 1);
        }
        return $.System_GetPluginInfo(system, handle, memAddressSafe(plugintype), memAddressSafe(name), remainingSafe(name), memAddressSafe(version));
    }

    // --- [ FMOD_System_SetOutputByPlugin ] ---

    /** {@code FMOD_RESULT FMOD_System_SetOutputByPlugin(FMOD_SYSTEM * system, unsigned int handle)} */
    public static @NativeType("FMOD_RESULT") int FMOD_System_SetOutputByPlugin(@NativeType("FMOD_SYSTEM *") long system, @NativeType("unsigned int") int handle) {
        return $.System_SetOutputByPlugin(system, handle);
    }

    // --- [ FMOD_System_GetOutputByPlugin ] ---

    /** {@code FMOD_RESULT FMOD_System_GetOutputByPlugin(FMOD_SYSTEM * system, unsigned int * handle)} */
    public static @NativeType("FMOD_RESULT") int FMOD_System_GetOutputByPlugin(@NativeType("FMOD_SYSTEM *") long system, @NativeType("unsigned int *") IntBuffer handle) {
        if (CHECKS) {
            check(handle, 1);
        }
        return $.System_GetOutputByPlugin(system, memAddress(handle));
    }

    // --- [ FMOD_System_CreateDSPByPlugin ] ---

    /** {@code FMOD_RESULT FMOD_System_CreateDSPByPlugin(FMOD_SYSTEM * system, unsigned int handle, FMOD_DSP ** dsp)} */
    public static @NativeType("FMOD_RESULT") int FMOD_System_CreateDSPByPlugin(@NativeType("FMOD_SYSTEM *") long system, @NativeType("unsigned int") int handle, @NativeType("FMOD_DSP **") PointerBuffer dsp) {
        if (CHECKS) {
            check(dsp, 1);
        }
        return $.System_CreateDSPByPlugin(system, handle, memAddress(dsp));
    }

    // --- [ FMOD_System_GetDSPInfoByPlugin ] ---

    /** {@code FMOD_RESULT FMOD_System_GetDSPInfoByPlugin(FMOD_SYSTEM * system, unsigned int handle, FMOD_DSP_DESCRIPTION const ** description)} */
    public static @NativeType("FMOD_RESULT") int FMOD_System_GetDSPInfoByPlugin(@NativeType("FMOD_SYSTEM *") long system, @NativeType("unsigned int") int handle, @NativeType("FMOD_DSP_DESCRIPTION const **") PointerBuffer description) {
        if (CHECKS) {
            check(description, 1);
        }
        return $.System_GetDSPInfoByPlugin(system, handle, memAddress(description));
    }

    // --- [ FMOD_System_RegisterCodec ] ---

    /** {@code FMOD_RESULT FMOD_System_RegisterCodec(FMOD_SYSTEM * system, FMOD_CODEC_DESCRIPTION * description, unsigned int * handle, unsigned int priority)} */
    public static @NativeType("FMOD_RESULT") int FMOD_System_RegisterCodec(@NativeType("FMOD_SYSTEM *") long system, @NativeType("FMOD_CODEC_DESCRIPTION *") FMOD_CODEC_DESCRIPTION description, @NativeType("unsigned int *") IntBuffer handle, @NativeType("unsigned int") int priority) {
        if (CHECKS) {
            check(handle, 1);
        }
        return $.System_RegisterCodec(system, description.address(), memAddress(handle), priority);
    }

    // --- [ FMOD_System_RegisterDSP ] ---

    /** {@code FMOD_RESULT FMOD_System_RegisterDSP(FMOD_SYSTEM * system, FMOD_DSP_DESCRIPTION const * description, unsigned int * handle)} */
    public static int nFMOD_System_RegisterDSP(long system, long description, long handle) {
        if (CHECKS) {
            FMOD_DSP_DESCRIPTION.validate(description);
        }
        return $.System_RegisterDSP(system, description, handle);
    }

    /** {@code FMOD_RESULT FMOD_System_RegisterDSP(FMOD_SYSTEM * system, FMOD_DSP_DESCRIPTION const * description, unsigned int * handle)} */
    public static @NativeType("FMOD_RESULT") int FMOD_System_RegisterDSP(@NativeType("FMOD_SYSTEM *") long system, @NativeType("FMOD_DSP_DESCRIPTION const *") FMOD_DSP_DESCRIPTION description, @NativeType("unsigned int *") IntBuffer handle) {
        if (CHECKS) {
            check(handle, 1);
        }
        return nFMOD_System_RegisterDSP(system, description.address(), memAddress(handle));
    }

    // --- [ FMOD_System_RegisterOutput ] ---

    /** {@code FMOD_RESULT FMOD_System_RegisterOutput(FMOD_SYSTEM * system, FMOD_OUTPUT_DESCRIPTION const * description, unsigned int * handle)} */
    public static int nFMOD_System_RegisterOutput(long system, long description, long handle) {
        if (CHECKS) {
            FMOD_OUTPUT_DESCRIPTION.validate(description);
        }
        return $.System_RegisterOutput(system, description, handle);
    }

    /** {@code FMOD_RESULT FMOD_System_RegisterOutput(FMOD_SYSTEM * system, FMOD_OUTPUT_DESCRIPTION const * description, unsigned int * handle)} */
    public static @NativeType("FMOD_RESULT") int FMOD_System_RegisterOutput(@NativeType("FMOD_SYSTEM *") long system, @NativeType("FMOD_OUTPUT_DESCRIPTION const *") FMOD_OUTPUT_DESCRIPTION description, @NativeType("unsigned int *") IntBuffer handle) {
        if (CHECKS) {
            check(handle, 1);
        }
        return nFMOD_System_RegisterOutput(system, description.address(), memAddress(handle));
    }

    // --- [ FMOD_System_Init ] ---

    /** {@code FMOD_RESULT FMOD_System_Init(FMOD_SYSTEM * system, int maxchannels, FMOD_INITFLAGS flags, void * extradriverdata)} */
    public static @NativeType("FMOD_RESULT") int FMOD_System_Init(@NativeType("FMOD_SYSTEM *") long system, int maxchannels, @NativeType("FMOD_INITFLAGS") int flags, @NativeType("void *") long extradriverdata) {
        return $.System_Init(system, maxchannels, flags, extradriverdata);
    }

    // --- [ FMOD_System_Close ] ---

    /** {@code FMOD_RESULT FMOD_System_Close(FMOD_SYSTEM * system)} */
    public static @NativeType("FMOD_RESULT") int FMOD_System_Close(@NativeType("FMOD_SYSTEM *") long system) {
        return $.System_Close(system);
    }

    // --- [ FMOD_System_Update ] ---

    /** {@code FMOD_RESULT FMOD_System_Update(FMOD_SYSTEM * system)} */
    public static @NativeType("FMOD_RESULT") int FMOD_System_Update(@NativeType("FMOD_SYSTEM *") long system) {
        return $.System_Update(system);
    }

    // --- [ FMOD_System_SetSpeakerPosition ] ---

    /** {@code FMOD_RESULT FMOD_System_SetSpeakerPosition(FMOD_SYSTEM * system, FMOD_SPEAKER speaker, float x, float y, FMOD_BOOL active)} */
    public static @NativeType("FMOD_RESULT") int FMOD_System_SetSpeakerPosition(@NativeType("FMOD_SYSTEM *") long system, @NativeType("FMOD_SPEAKER") int speaker, float x, float y, @NativeType("FMOD_BOOL") int active) {
        return $.System_SetSpeakerPosition(system, speaker, x, y, active);
    }

    // --- [ FMOD_System_GetSpeakerPosition ] ---

    /** {@code FMOD_RESULT FMOD_System_GetSpeakerPosition(FMOD_SYSTEM * system, FMOD_SPEAKER speaker, float * x, float * y, FMOD_BOOL * active)} */
    public static @NativeType("FMOD_RESULT") int FMOD_System_GetSpeakerPosition(@NativeType("FMOD_SYSTEM *") long system, @NativeType("FMOD_SPEAKER") int speaker, @Nullable @NativeType("float *") FloatBuffer x, @Nullable @NativeType("float *") FloatBuffer y, @Nullable @NativeType("FMOD_BOOL *") IntBuffer active) {
        if (CHECKS) {
            checkSafe(x, 1);
            checkSafe(y, 1);
            checkSafe(active, 1);
        }
        return $.System_GetSpeakerPosition(system, speaker, memAddressSafe(x), memAddressSafe(y), memAddressSafe(active));
    }

    // --- [ FMOD_System_SetStreamBufferSize ] ---

    /** {@code FMOD_RESULT FMOD_System_SetStreamBufferSize(FMOD_SYSTEM * system, unsigned int filebuffersize, FMOD_TIMEUNIT filebuffersizetype)} */
    public static @NativeType("FMOD_RESULT") int FMOD_System_SetStreamBufferSize(@NativeType("FMOD_SYSTEM *") long system, @NativeType("unsigned int") int filebuffersize, @NativeType("FMOD_TIMEUNIT") int filebuffersizetype) {
        return $.System_SetStreamBufferSize(system, filebuffersize, filebuffersizetype);
    }

    // --- [ FMOD_System_GetStreamBufferSize ] ---

    /** {@code FMOD_RESULT FMOD_System_GetStreamBufferSize(FMOD_SYSTEM * system, unsigned int * filebuffersize, FMOD_TIMEUNIT * filebuffersizetype)} */
    public static @NativeType("FMOD_RESULT") int FMOD_System_GetStreamBufferSize(@NativeType("FMOD_SYSTEM *") long system, @Nullable @NativeType("unsigned int *") IntBuffer filebuffersize, @Nullable @NativeType("FMOD_TIMEUNIT *") IntBuffer filebuffersizetype) {
        if (CHECKS) {
            checkSafe(filebuffersize, 1);
            checkSafe(filebuffersizetype, 1);
        }
        return $.System_GetStreamBufferSize(system, memAddressSafe(filebuffersize), memAddressSafe(filebuffersizetype));
    }

    // --- [ FMOD_System_Set3DSettings ] ---

    /** {@code FMOD_RESULT FMOD_System_Set3DSettings(FMOD_SYSTEM * system, float dopplerscale, float distancefactor, float rolloffscale)} */
    public static @NativeType("FMOD_RESULT") int FMOD_System_Set3DSettings(@NativeType("FMOD_SYSTEM *") long system, float dopplerscale, float distancefactor, float rolloffscale) {
        return $.System_Set3DSettings(system, dopplerscale, distancefactor, rolloffscale);
    }

    // --- [ FMOD_System_Get3DSettings ] ---

    /** {@code FMOD_RESULT FMOD_System_Get3DSettings(FMOD_SYSTEM * system, float * dopplerscale, float * distancefactor, float * rolloffscale)} */
    public static @NativeType("FMOD_RESULT") int FMOD_System_Get3DSettings(@NativeType("FMOD_SYSTEM *") long system, @Nullable @NativeType("float *") FloatBuffer dopplerscale, @Nullable @NativeType("float *") FloatBuffer distancefactor, @Nullable @NativeType("float *") FloatBuffer rolloffscale) {
        if (CHECKS) {
            checkSafe(dopplerscale, 1);
            checkSafe(distancefactor, 1);
            checkSafe(rolloffscale, 1);
        }
        return $.System_Get3DSettings(system, memAddressSafe(dopplerscale), memAddressSafe(distancefactor), memAddressSafe(rolloffscale));
    }

    // --- [ FMOD_System_Set3DNumListeners ] ---

    /** {@code FMOD_RESULT FMOD_System_Set3DNumListeners(FMOD_SYSTEM * system, int numlisteners)} */
    public static @NativeType("FMOD_RESULT") int FMOD_System_Set3DNumListeners(@NativeType("FMOD_SYSTEM *") long system, int numlisteners) {
        return $.System_Set3DNumListeners(system, numlisteners);
    }

    // --- [ FMOD_System_Get3DNumListeners ] ---

    /** {@code FMOD_RESULT FMOD_System_Get3DNumListeners(FMOD_SYSTEM * system, int * numlisteners)} */
    public static @NativeType("FMOD_RESULT") int FMOD_System_Get3DNumListeners(@NativeType("FMOD_SYSTEM *") long system, @NativeType("int *") IntBuffer numlisteners) {
        if (CHECKS) {
            check(numlisteners, 1);
        }
        return $.System_Get3DNumListeners(system, memAddress(numlisteners));
    }

    // --- [ FMOD_System_Set3DListenerAttributes ] ---

    /** {@code FMOD_RESULT FMOD_System_Set3DListenerAttributes(FMOD_SYSTEM * system, int listener, FMOD_VECTOR const * pos, FMOD_VECTOR const * vel, FMOD_VECTOR const * forward, FMOD_VECTOR const * up)} */
    public static @NativeType("FMOD_RESULT") int FMOD_System_Set3DListenerAttributes(@NativeType("FMOD_SYSTEM *") long system, int listener, @Nullable @NativeType("FMOD_VECTOR const *") FMOD_VECTOR pos, @Nullable @NativeType("FMOD_VECTOR const *") FMOD_VECTOR vel, @Nullable @NativeType("FMOD_VECTOR const *") FMOD_VECTOR forward, @Nullable @NativeType("FMOD_VECTOR const *") FMOD_VECTOR up) {
        return $.System_Set3DListenerAttributes(system, listener, memAddressSafe(pos), memAddressSafe(vel), memAddressSafe(forward), memAddressSafe(up));
    }

    // --- [ FMOD_System_Get3DListenerAttributes ] ---

    /** {@code FMOD_RESULT FMOD_System_Get3DListenerAttributes(FMOD_SYSTEM * system, int listener, FMOD_VECTOR * pos, FMOD_VECTOR * vel, FMOD_VECTOR * forward, FMOD_VECTOR * up)} */
    public static @NativeType("FMOD_RESULT") int FMOD_System_Get3DListenerAttributes(@NativeType("FMOD_SYSTEM *") long system, int listener, @Nullable @NativeType("FMOD_VECTOR *") FMOD_VECTOR pos, @Nullable @NativeType("FMOD_VECTOR *") FMOD_VECTOR vel, @Nullable @NativeType("FMOD_VECTOR *") FMOD_VECTOR forward, @Nullable @NativeType("FMOD_VECTOR *") FMOD_VECTOR up) {
        return $.System_Get3DListenerAttributes(system, listener, memAddressSafe(pos), memAddressSafe(vel), memAddressSafe(forward), memAddressSafe(up));
    }

    // --- [ FMOD_System_Set3DRolloffCallback ] ---

    /** {@code FMOD_RESULT FMOD_System_Set3DRolloffCallback(FMOD_SYSTEM * system, FMOD_3D_ROLLOFF_CALLBACK callback)} */
    public static @NativeType("FMOD_RESULT") int FMOD_System_Set3DRolloffCallback(@NativeType("FMOD_SYSTEM *") long system, FMOD_3D_ROLLOFF_CALLBACK callback) {
        return $.System_Set3DRolloffCallback(system, callback.address());
    }

    // --- [ FMOD_System_MixerSuspend ] ---

    /** {@code FMOD_RESULT FMOD_System_MixerSuspend(FMOD_SYSTEM * system)} */
    public static @NativeType("FMOD_RESULT") int FMOD_System_MixerSuspend(@NativeType("FMOD_SYSTEM *") long system) {
        return $.System_MixerSuspend(system);
    }

    // --- [ FMOD_System_MixerResume ] ---

    /** {@code FMOD_RESULT FMOD_System_MixerResume(FMOD_SYSTEM * system)} */
    public static @NativeType("FMOD_RESULT") int FMOD_System_MixerResume(@NativeType("FMOD_SYSTEM *") long system) {
        return $.System_MixerResume(system);
    }

    // --- [ FMOD_System_GetDefaultMixMatrix ] ---

    /** {@code FMOD_RESULT FMOD_System_GetDefaultMixMatrix(FMOD_SYSTEM * system, FMOD_SPEAKERMODE sourcespeakermode, FMOD_SPEAKERMODE targetspeakermode, float * matrix, int matrixhop)} */
    public static @NativeType("FMOD_RESULT") int FMOD_System_GetDefaultMixMatrix(@NativeType("FMOD_SYSTEM *") long system, @NativeType("FMOD_SPEAKERMODE") int sourcespeakermode, @NativeType("FMOD_SPEAKERMODE") int targetspeakermode, @NativeType("float *") FloatBuffer matrix, int matrixhop) {
        return $.System_GetDefaultMixMatrix(system, sourcespeakermode, targetspeakermode, memAddress(matrix), matrixhop);
    }

    // --- [ FMOD_System_GetSpeakerModeChannels ] ---

    /** {@code FMOD_RESULT FMOD_System_GetSpeakerModeChannels(FMOD_SYSTEM * system, FMOD_SPEAKERMODE mode, int * channels)} */
    public static @NativeType("FMOD_RESULT") int FMOD_System_GetSpeakerModeChannels(@NativeType("FMOD_SYSTEM *") long system, @NativeType("FMOD_SPEAKERMODE") int mode, @NativeType("int *") IntBuffer channels) {
        if (CHECKS) {
            check(channels, 1);
        }
        return $.System_GetSpeakerModeChannels(system, mode, memAddress(channels));
    }

    // --- [ FMOD_System_GetVersion ] ---

    /** {@code FMOD_RESULT FMOD_System_GetVersion(FMOD_SYSTEM * system, unsigned int * version, unsigned int * buildnumber)} */
    public static @NativeType("FMOD_RESULT") int FMOD_System_GetVersion(@NativeType("FMOD_SYSTEM *") long system, @NativeType("unsigned int *") IntBuffer version, @NativeType("unsigned int *") IntBuffer buildnumber) {
        if (CHECKS) {
            check(version, 1);
            check(buildnumber, 1);
        }
        return $.System_GetVersion(system, memAddress(version), memAddress(buildnumber));
    }

    // --- [ FMOD_System_GetOutputHandle ] ---

    /** {@code FMOD_RESULT FMOD_System_GetOutputHandle(FMOD_SYSTEM * system, void ** handle)} */
    public static @NativeType("FMOD_RESULT") int FMOD_System_GetOutputHandle(@NativeType("FMOD_SYSTEM *") long system, @NativeType("void **") PointerBuffer handle) {
        if (CHECKS) {
            check(handle, 1);
        }
        return $.System_GetOutputHandle(system, memAddress(handle));
    }

    // --- [ FMOD_System_GetChannelsPlaying ] ---

    /** {@code FMOD_RESULT FMOD_System_GetChannelsPlaying(FMOD_SYSTEM * system, int * channels, int * realchannels)} */
    public static @NativeType("FMOD_RESULT") int FMOD_System_GetChannelsPlaying(@NativeType("FMOD_SYSTEM *") long system, @Nullable @NativeType("int *") IntBuffer channels, @Nullable @NativeType("int *") IntBuffer realchannels) {
        if (CHECKS) {
            checkSafe(channels, 1);
            checkSafe(realchannels, 1);
        }
        return $.System_GetChannelsPlaying(system, memAddressSafe(channels), memAddressSafe(realchannels));
    }

    // --- [ FMOD_System_GetCPUUsage ] ---

    /** {@code FMOD_RESULT FMOD_System_GetCPUUsage(FMOD_SYSTEM * system, FMOD_CPU_USAGE * usage)} */
    public static @NativeType("FMOD_RESULT") int FMOD_System_GetCPUUsage(@NativeType("FMOD_SYSTEM *") long system, @NativeType("FMOD_CPU_USAGE *") FMOD_CPU_USAGE usage) {
        return $.System_GetCPUUsage(system, usage.address());
    }

    // --- [ FMOD_System_GetFileUsage ] ---

    /** {@code FMOD_RESULT FMOD_System_GetFileUsage(FMOD_SYSTEM * system, long long * sampleBytesRead, long long * streamBytesRead, long long * otherBytesRead)} */
    public static @NativeType("FMOD_RESULT") int FMOD_System_GetFileUsage(@NativeType("FMOD_SYSTEM *") long system, @Nullable @NativeType("long long *") LongBuffer sampleBytesRead, @Nullable @NativeType("long long *") LongBuffer streamBytesRead, @Nullable @NativeType("long long *") LongBuffer otherBytesRead) {
        if (CHECKS) {
            checkSafe(sampleBytesRead, 1);
            checkSafe(streamBytesRead, 1);
            checkSafe(otherBytesRead, 1);
        }
        return $.System_GetFileUsage(system, memAddressSafe(sampleBytesRead), memAddressSafe(streamBytesRead), memAddressSafe(otherBytesRead));
    }

    // --- [ FMOD_System_CreateSound ] ---

    /** {@code FMOD_RESULT FMOD_System_CreateSound(FMOD_SYSTEM * system, char const * name_or_data, FMOD_MODE mode, FMOD_CREATESOUNDEXINFO * exinfo, FMOD_SOUND ** sound)} */
    public static @NativeType("FMOD_RESULT") int FMOD_System_CreateSound(@NativeType("FMOD_SYSTEM *") long system, @NativeType("char const *") ByteBuffer name_or_data, @NativeType("FMOD_MODE") int mode, @Nullable @NativeType("FMOD_CREATESOUNDEXINFO *") FMOD_CREATESOUNDEXINFO exinfo, @NativeType("FMOD_SOUND **") PointerBuffer sound) {
        if (CHECKS) {
            check(sound, 1);
        }
        return $.System_CreateSound(system, memAddress(name_or_data), mode, memAddressSafe(exinfo), memAddress(sound));
    }

    // --- [ FMOD_System_CreateStream ] ---

    /** {@code FMOD_RESULT FMOD_System_CreateStream(FMOD_SYSTEM * system, char const * name_or_data, FMOD_MODE mode, FMOD_CREATESOUNDEXINFO * exinfo, FMOD_SOUND ** sound)} */
    public static @NativeType("FMOD_RESULT") int FMOD_System_CreateStream(@NativeType("FMOD_SYSTEM *") long system, @NativeType("char const *") ByteBuffer name_or_data, @NativeType("FMOD_MODE") int mode, @Nullable @NativeType("FMOD_CREATESOUNDEXINFO *") FMOD_CREATESOUNDEXINFO exinfo, @NativeType("FMOD_SOUND **") PointerBuffer sound) {
        if (CHECKS) {
            check(sound, 1);
        }
        return $.System_CreateStream(system, memAddress(name_or_data), mode, memAddressSafe(exinfo), memAddress(sound));
    }

    // --- [ FMOD_System_CreateDSP ] ---

    /** {@code FMOD_RESULT FMOD_System_CreateDSP(FMOD_SYSTEM * system, FMOD_DSP_DESCRIPTION const * description, FMOD_DSP ** dsp)} */
    public static int nFMOD_System_CreateDSP(long system, long description, long dsp) {
        if (CHECKS) {
            FMOD_DSP_DESCRIPTION.validate(description);
        }
        return $.System_CreateDSP(system, description, dsp);
    }

    /** {@code FMOD_RESULT FMOD_System_CreateDSP(FMOD_SYSTEM * system, FMOD_DSP_DESCRIPTION const * description, FMOD_DSP ** dsp)} */
    public static @NativeType("FMOD_RESULT") int FMOD_System_CreateDSP(@NativeType("FMOD_SYSTEM *") long system, @NativeType("FMOD_DSP_DESCRIPTION const *") FMOD_DSP_DESCRIPTION description, @NativeType("FMOD_DSP **") PointerBuffer dsp) {
        if (CHECKS) {
            check(dsp, 1);
        }
        return nFMOD_System_CreateDSP(system, description.address(), memAddress(dsp));
    }

    // --- [ FMOD_System_CreateDSPByType ] ---

    /** {@code FMOD_RESULT FMOD_System_CreateDSPByType(FMOD_SYSTEM * system, FMOD_DSP_TYPE type, FMOD_DSP ** dsp)} */
    public static @NativeType("FMOD_RESULT") int FMOD_System_CreateDSPByType(@NativeType("FMOD_SYSTEM *") long system, @NativeType("FMOD_DSP_TYPE") int type, @NativeType("FMOD_DSP **") PointerBuffer dsp) {
        if (CHECKS) {
            check(dsp, 1);
        }
        return $.System_CreateDSPByType(system, type, memAddress(dsp));
    }

    // --- [ FMOD_System_CreateDSPConnection ] ---

    /** {@code FMOD_RESULT FMOD_System_CreateDSPConnection(FMOD_SYSTEM * system, FMOD_DSPCONNECTION_TYPE type, FMOD_DSPCONNECTION ** connection)} */
    public static @NativeType("FMOD_RESULT") int FMOD_System_CreateDSPConnection(@NativeType("FMOD_SYSTEM *") long system, @NativeType("FMOD_DSPCONNECTION_TYPE") int type, @NativeType("FMOD_DSPCONNECTION **") PointerBuffer connection) {
        if (CHECKS) {
            check(connection, 1);
        }
        return $.System_CreateDSPConnection(system, type, memAddress(connection));
    }

    // --- [ FMOD_System_CreateChannelGroup ] ---

    /** {@code FMOD_RESULT FMOD_System_CreateChannelGroup(FMOD_SYSTEM * system, char const * name, FMOD_CHANNELGROUP ** channelgroup)} */
    public static @NativeType("FMOD_RESULT") int FMOD_System_CreateChannelGroup(@NativeType("FMOD_SYSTEM *") long system, @Nullable @NativeType("char const *") ByteBuffer name, @NativeType("FMOD_CHANNELGROUP **") PointerBuffer channelgroup) {
        if (CHECKS) {
            checkNT1Safe(name);
            check(channelgroup, 1);
        }
        return $.System_CreateChannelGroup(system, memAddressSafe(name), memAddress(channelgroup));
    }

    /** {@code FMOD_RESULT FMOD_System_CreateChannelGroup(FMOD_SYSTEM * system, char const * name, FMOD_CHANNELGROUP ** channelgroup)} */
    public static @NativeType("FMOD_RESULT") int FMOD_System_CreateChannelGroup(@NativeType("FMOD_SYSTEM *") long system, @Nullable @NativeType("char const *") CharSequence name, @NativeType("FMOD_CHANNELGROUP **") PointerBuffer channelgroup) {
        if (CHECKS) {
            check(channelgroup, 1);
        }
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8Safe(name, true);
            var nameEncoded = name == null ? NULL : stack.getPointerAddress();
            return $.System_CreateChannelGroup(system, nameEncoded, memAddress(channelgroup));
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ FMOD_System_CreateSoundGroup ] ---

    /** {@code FMOD_RESULT FMOD_System_CreateSoundGroup(FMOD_SYSTEM * system, char const * name, FMOD_SOUNDGROUP ** soundgroup)} */
    public static @NativeType("FMOD_RESULT") int FMOD_System_CreateSoundGroup(@NativeType("FMOD_SYSTEM *") long system, @NativeType("char const *") ByteBuffer name, @NativeType("FMOD_SOUNDGROUP **") PointerBuffer soundgroup) {
        if (CHECKS) {
            checkNT1(name);
            check(soundgroup, 1);
        }
        return $.System_CreateSoundGroup(system, memAddress(name), memAddress(soundgroup));
    }

    /** {@code FMOD_RESULT FMOD_System_CreateSoundGroup(FMOD_SYSTEM * system, char const * name, FMOD_SOUNDGROUP ** soundgroup)} */
    public static @NativeType("FMOD_RESULT") int FMOD_System_CreateSoundGroup(@NativeType("FMOD_SYSTEM *") long system, @NativeType("char const *") CharSequence name, @NativeType("FMOD_SOUNDGROUP **") PointerBuffer soundgroup) {
        if (CHECKS) {
            check(soundgroup, 1);
        }
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(name, true);
            var nameEncoded = stack.getPointerAddress();
            return $.System_CreateSoundGroup(system, nameEncoded, memAddress(soundgroup));
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ FMOD_System_CreateReverb3D ] ---

    /** {@code FMOD_RESULT FMOD_System_CreateReverb3D(FMOD_SYSTEM * system, FMOD_REVERB3D ** reverb)} */
    public static @NativeType("FMOD_RESULT") int FMOD_System_CreateReverb3D(@NativeType("FMOD_SYSTEM *") long system, @NativeType("FMOD_REVERB3D **") PointerBuffer reverb) {
        if (CHECKS) {
            check(reverb, 1);
        }
        return $.System_CreateReverb3D(system, memAddress(reverb));
    }

    // --- [ FMOD_System_PlaySound ] ---

    /** {@code FMOD_RESULT FMOD_System_PlaySound(FMOD_SYSTEM * system, FMOD_SOUND * sound, FMOD_CHANNELGROUP * channelgroup, FMOD_BOOL paused, FMOD_CHANNEL ** channel)} */
    public static @NativeType("FMOD_RESULT") int FMOD_System_PlaySound(@NativeType("FMOD_SYSTEM *") long system, @NativeType("FMOD_SOUND *") long sound, @NativeType("FMOD_CHANNELGROUP *") long channelgroup, @NativeType("FMOD_BOOL") int paused, @Nullable @NativeType("FMOD_CHANNEL **") PointerBuffer channel) {
        if (CHECKS) {
            checkSafe(channel, 1);
        }
        return $.System_PlaySound(system, sound, channelgroup, paused, memAddressSafe(channel));
    }

    // --- [ FMOD_System_PlayDSP ] ---

    /** {@code FMOD_RESULT FMOD_System_PlayDSP(FMOD_SYSTEM * system, FMOD_DSP * dsp, FMOD_CHANNELGROUP * channelgroup, FMOD_BOOL paused, FMOD_CHANNEL ** channel)} */
    public static @NativeType("FMOD_RESULT") int FMOD_System_PlayDSP(@NativeType("FMOD_SYSTEM *") long system, @NativeType("FMOD_DSP *") long dsp, @NativeType("FMOD_CHANNELGROUP *") long channelgroup, @NativeType("FMOD_BOOL") int paused, @Nullable @NativeType("FMOD_CHANNEL **") PointerBuffer channel) {
        if (CHECKS) {
            checkSafe(channel, 1);
        }
        return $.System_PlayDSP(system, dsp, channelgroup, paused, memAddressSafe(channel));
    }

    // --- [ FMOD_System_GetChannel ] ---

    /** {@code FMOD_RESULT FMOD_System_GetChannel(FMOD_SYSTEM * system, int channelid, FMOD_CHANNEL ** channel)} */
    public static @NativeType("FMOD_RESULT") int FMOD_System_GetChannel(@NativeType("FMOD_SYSTEM *") long system, int channelid, @NativeType("FMOD_CHANNEL **") PointerBuffer channel) {
        if (CHECKS) {
            check(channel, 1);
        }
        return $.System_GetChannel(system, channelid, memAddress(channel));
    }

    // --- [ FMOD_System_GetDSPInfoByType ] ---

    /** {@code FMOD_RESULT FMOD_System_GetDSPInfoByType(FMOD_SYSTEM * system, FMOD_DSP_TYPE type, FMOD_DSP_DESCRIPTION const ** description)} */
    public static @NativeType("FMOD_RESULT") int FMOD_System_GetDSPInfoByType(@NativeType("FMOD_SYSTEM *") long system, @NativeType("FMOD_DSP_TYPE") int type, @NativeType("FMOD_DSP_DESCRIPTION const **") PointerBuffer description) {
        if (CHECKS) {
            check(description, 1);
        }
        return $.System_GetDSPInfoByType(system, type, memAddress(description));
    }

    // --- [ FMOD_System_GetMasterChannelGroup ] ---

    /** {@code FMOD_RESULT FMOD_System_GetMasterChannelGroup(FMOD_SYSTEM * system, FMOD_CHANNELGROUP ** channelgroup)} */
    public static @NativeType("FMOD_RESULT") int FMOD_System_GetMasterChannelGroup(@NativeType("FMOD_SYSTEM *") long system, @NativeType("FMOD_CHANNELGROUP **") PointerBuffer channelgroup) {
        if (CHECKS) {
            check(channelgroup, 1);
        }
        return $.System_GetMasterChannelGroup(system, memAddress(channelgroup));
    }

    // --- [ FMOD_System_GetMasterSoundGroup ] ---

    /** {@code FMOD_RESULT FMOD_System_GetMasterSoundGroup(FMOD_SYSTEM * system, FMOD_SOUNDGROUP ** soundgroup)} */
    public static @NativeType("FMOD_RESULT") int FMOD_System_GetMasterSoundGroup(@NativeType("FMOD_SYSTEM *") long system, @NativeType("FMOD_SOUNDGROUP **") PointerBuffer soundgroup) {
        if (CHECKS) {
            check(soundgroup, 1);
        }
        return $.System_GetMasterSoundGroup(system, memAddress(soundgroup));
    }

    // --- [ FMOD_System_AttachChannelGroupToPort ] ---

    /** {@code FMOD_RESULT FMOD_System_AttachChannelGroupToPort(FMOD_SYSTEM * system, FMOD_PORT_TYPE portType, FMOD_PORT_INDEX portIndex, FMOD_CHANNELGROUP * channelgroup, FMOD_BOOL passThru)} */
    public static @NativeType("FMOD_RESULT") int FMOD_System_AttachChannelGroupToPort(@NativeType("FMOD_SYSTEM *") long system, @NativeType("FMOD_PORT_TYPE") int portType, @NativeType("FMOD_PORT_INDEX") long portIndex, @NativeType("FMOD_CHANNELGROUP *") long channelgroup, @NativeType("FMOD_BOOL") int passThru) {
        return $.System_AttachChannelGroupToPort(system, portType, portIndex, channelgroup, passThru);
    }

    // --- [ FMOD_System_DetachChannelGroupFromPort ] ---

    /** {@code FMOD_RESULT FMOD_System_DetachChannelGroupFromPort(FMOD_SYSTEM * system, FMOD_CHANNELGROUP * channelgroup)} */
    public static @NativeType("FMOD_RESULT") int FMOD_System_DetachChannelGroupFromPort(@NativeType("FMOD_SYSTEM *") long system, @NativeType("FMOD_CHANNELGROUP *") long channelgroup) {
        return $.System_DetachChannelGroupFromPort(system, channelgroup);
    }

    // --- [ FMOD_System_SetReverbProperties ] ---

    /** {@code FMOD_RESULT FMOD_System_SetReverbProperties(FMOD_SYSTEM * system, int instance, FMOD_REVERB_PROPERTIES const * prop)} */
    public static @NativeType("FMOD_RESULT") int FMOD_System_SetReverbProperties(@NativeType("FMOD_SYSTEM *") long system, int instance, @Nullable @NativeType("FMOD_REVERB_PROPERTIES const *") FMOD_REVERB_PROPERTIES prop) {
        return $.System_SetReverbProperties(system, instance, memAddressSafe(prop));
    }

    // --- [ FMOD_System_GetReverbProperties ] ---

    /** {@code FMOD_RESULT FMOD_System_GetReverbProperties(FMOD_SYSTEM * system, int instance, FMOD_REVERB_PROPERTIES * prop)} */
    public static @NativeType("FMOD_RESULT") int FMOD_System_GetReverbProperties(@NativeType("FMOD_SYSTEM *") long system, int instance, @NativeType("FMOD_REVERB_PROPERTIES *") FMOD_REVERB_PROPERTIES prop) {
        return $.System_GetReverbProperties(system, instance, prop.address());
    }

    // --- [ FMOD_System_LockDSP ] ---

    /** {@code FMOD_RESULT FMOD_System_LockDSP(FMOD_SYSTEM * system)} */
    public static @NativeType("FMOD_RESULT") int FMOD_System_LockDSP(@NativeType("FMOD_SYSTEM *") long system) {
        return $.System_LockDSP(system);
    }

    // --- [ FMOD_System_UnlockDSP ] ---

    /** {@code FMOD_RESULT FMOD_System_UnlockDSP(FMOD_SYSTEM * system)} */
    public static @NativeType("FMOD_RESULT") int FMOD_System_UnlockDSP(@NativeType("FMOD_SYSTEM *") long system) {
        return $.System_UnlockDSP(system);
    }

    // --- [ FMOD_System_GetRecordNumDrivers ] ---

    /** {@code FMOD_RESULT FMOD_System_GetRecordNumDrivers(FMOD_SYSTEM * system, int * numdrivers, int * numconnected)} */
    public static @NativeType("FMOD_RESULT") int FMOD_System_GetRecordNumDrivers(@NativeType("FMOD_SYSTEM *") long system, @Nullable @NativeType("int *") IntBuffer numdrivers, @Nullable @NativeType("int *") IntBuffer numconnected) {
        if (CHECKS) {
            checkSafe(numdrivers, 1);
            checkSafe(numconnected, 1);
        }
        return $.System_GetRecordNumDrivers(system, memAddressSafe(numdrivers), memAddressSafe(numconnected));
    }

    // --- [ FMOD_System_GetRecordDriverInfo ] ---

    /** {@code FMOD_RESULT FMOD_System_GetRecordDriverInfo(FMOD_SYSTEM * system, int id, char * name, int namelen, FMOD_GUID * guid, int * systemrate, FMOD_SPEAKERMODE * speakermode, int * speakermodechannels, FMOD_DRIVER_STATE * state)} */
    public static @NativeType("FMOD_RESULT") int FMOD_System_GetRecordDriverInfo(@NativeType("FMOD_SYSTEM *") long system, int id, @Nullable @NativeType("char *") ByteBuffer name, @Nullable @NativeType("FMOD_GUID *") FMOD_GUID guid, @Nullable @NativeType("int *") IntBuffer systemrate, @Nullable @NativeType("FMOD_SPEAKERMODE *") IntBuffer speakermode, @Nullable @NativeType("int *") IntBuffer speakermodechannels, @Nullable @NativeType("FMOD_DRIVER_STATE *") IntBuffer state) {
        if (CHECKS) {
            checkSafe(systemrate, 1);
            checkSafe(speakermode, 1);
            checkSafe(speakermodechannels, 1);
            checkSafe(state, 1);
        }
        return $.System_GetRecordDriverInfo(system, id, memAddressSafe(name), remainingSafe(name), memAddressSafe(guid), memAddressSafe(systemrate), memAddressSafe(speakermode), memAddressSafe(speakermodechannels), memAddressSafe(state));
    }

    // --- [ FMOD_System_GetRecordPosition ] ---

    /** {@code FMOD_RESULT FMOD_System_GetRecordPosition(FMOD_SYSTEM * system, int id, unsigned int * position)} */
    public static @NativeType("FMOD_RESULT") int FMOD_System_GetRecordPosition(@NativeType("FMOD_SYSTEM *") long system, int id, @NativeType("unsigned int *") IntBuffer position) {
        if (CHECKS) {
            check(position, 1);
        }
        return $.System_GetRecordPosition(system, id, memAddress(position));
    }

    // --- [ FMOD_System_RecordStart ] ---

    /** {@code FMOD_RESULT FMOD_System_RecordStart(FMOD_SYSTEM * system, int id, FMOD_SOUND * sound, FMOD_BOOL loop)} */
    public static @NativeType("FMOD_RESULT") int FMOD_System_RecordStart(@NativeType("FMOD_SYSTEM *") long system, int id, @NativeType("FMOD_SOUND *") long sound, @NativeType("FMOD_BOOL") int loop) {
        return $.System_RecordStart(system, id, sound, loop);
    }

    // --- [ FMOD_System_RecordStop ] ---

    /** {@code FMOD_RESULT FMOD_System_RecordStop(FMOD_SYSTEM * system, int id)} */
    public static @NativeType("FMOD_RESULT") int FMOD_System_RecordStop(@NativeType("FMOD_SYSTEM *") long system, int id) {
        return $.System_RecordStop(system, id);
    }

    // --- [ FMOD_System_IsRecording ] ---

    /** {@code FMOD_RESULT FMOD_System_IsRecording(FMOD_SYSTEM * system, int id, FMOD_BOOL * recording)} */
    public static @NativeType("FMOD_RESULT") int FMOD_System_IsRecording(@NativeType("FMOD_SYSTEM *") long system, int id, @Nullable @NativeType("FMOD_BOOL *") IntBuffer recording) {
        if (CHECKS) {
            checkSafe(recording, 1);
        }
        return $.System_IsRecording(system, id, memAddressSafe(recording));
    }

    // --- [ FMOD_System_CreateGeometry ] ---

    /** {@code FMOD_RESULT FMOD_System_CreateGeometry(FMOD_SYSTEM * system, int maxpolygons, int maxvertices, FMOD_GEOMETRY ** geometry)} */
    public static @NativeType("FMOD_RESULT") int FMOD_System_CreateGeometry(@NativeType("FMOD_SYSTEM *") long system, int maxpolygons, int maxvertices, @NativeType("FMOD_GEOMETRY **") PointerBuffer geometry) {
        if (CHECKS) {
            check(geometry, 1);
        }
        return $.System_CreateGeometry(system, maxpolygons, maxvertices, memAddress(geometry));
    }

    // --- [ FMOD_System_SetGeometrySettings ] ---

    /** {@code FMOD_RESULT FMOD_System_SetGeometrySettings(FMOD_SYSTEM * system, float maxworldsize)} */
    public static @NativeType("FMOD_RESULT") int FMOD_System_SetGeometrySettings(@NativeType("FMOD_SYSTEM *") long system, float maxworldsize) {
        return $.System_SetGeometrySettings(system, maxworldsize);
    }

    // --- [ FMOD_System_GetGeometrySettings ] ---

    /** {@code FMOD_RESULT FMOD_System_GetGeometrySettings(FMOD_SYSTEM * system, float * maxworldsize)} */
    public static @NativeType("FMOD_RESULT") int FMOD_System_GetGeometrySettings(@NativeType("FMOD_SYSTEM *") long system, @NativeType("float *") FloatBuffer maxworldsize) {
        if (CHECKS) {
            check(maxworldsize, 1);
        }
        return $.System_GetGeometrySettings(system, memAddress(maxworldsize));
    }

    // --- [ FMOD_System_LoadGeometry ] ---

    /** {@code FMOD_RESULT FMOD_System_LoadGeometry(FMOD_SYSTEM * system, void const * data, int datasize, FMOD_GEOMETRY ** geometry)} */
    public static @NativeType("FMOD_RESULT") int FMOD_System_LoadGeometry(@NativeType("FMOD_SYSTEM *") long system, @NativeType("void const *") ByteBuffer data, @NativeType("FMOD_GEOMETRY **") PointerBuffer geometry) {
        if (CHECKS) {
            check(geometry, 1);
        }
        return $.System_LoadGeometry(system, memAddress(data), data.remaining(), memAddress(geometry));
    }

    // --- [ FMOD_System_GetGeometryOcclusion ] ---

    /** {@code FMOD_RESULT FMOD_System_GetGeometryOcclusion(FMOD_SYSTEM * system, FMOD_VECTOR const * listener, FMOD_VECTOR const * source, float * direct, float * reverb)} */
    public static @NativeType("FMOD_RESULT") int FMOD_System_GetGeometryOcclusion(@NativeType("FMOD_SYSTEM *") long system, @NativeType("FMOD_VECTOR const *") FMOD_VECTOR listener, @NativeType("FMOD_VECTOR const *") FMOD_VECTOR source, @Nullable @NativeType("float *") FloatBuffer direct, @Nullable @NativeType("float *") FloatBuffer reverb) {
        if (CHECKS) {
            checkSafe(direct, 1);
            checkSafe(reverb, 1);
        }
        return $.System_GetGeometryOcclusion(system, listener.address(), source.address(), memAddressSafe(direct), memAddressSafe(reverb));
    }

    // --- [ FMOD_System_SetNetworkProxy ] ---

    /** {@code FMOD_RESULT FMOD_System_SetNetworkProxy(FMOD_SYSTEM * system, char const * proxy)} */
    public static @NativeType("FMOD_RESULT") int FMOD_System_SetNetworkProxy(@NativeType("FMOD_SYSTEM *") long system, @NativeType("char const *") ByteBuffer proxy) {
        if (CHECKS) {
            checkNT1(proxy);
        }
        return $.System_SetNetworkProxy(system, memAddress(proxy));
    }

    /** {@code FMOD_RESULT FMOD_System_SetNetworkProxy(FMOD_SYSTEM * system, char const * proxy)} */
    public static @NativeType("FMOD_RESULT") int FMOD_System_SetNetworkProxy(@NativeType("FMOD_SYSTEM *") long system, @NativeType("char const *") CharSequence proxy) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(proxy, true);
            var proxyEncoded = stack.getPointerAddress();
            return $.System_SetNetworkProxy(system, proxyEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ FMOD_System_GetNetworkProxy ] ---

    /** {@code FMOD_RESULT FMOD_System_GetNetworkProxy(FMOD_SYSTEM * system, char * proxy, int proxylen)} */
    public static @NativeType("FMOD_RESULT") int FMOD_System_GetNetworkProxy(@NativeType("FMOD_SYSTEM *") long system, @NativeType("char *") ByteBuffer proxy) {
        return $.System_GetNetworkProxy(system, memAddress(proxy), proxy.remaining());
    }

    // --- [ FMOD_System_SetNetworkTimeout ] ---

    /** {@code FMOD_RESULT FMOD_System_SetNetworkTimeout(FMOD_SYSTEM * system, int timeout)} */
    public static @NativeType("FMOD_RESULT") int FMOD_System_SetNetworkTimeout(@NativeType("FMOD_SYSTEM *") long system, int timeout) {
        return $.System_SetNetworkTimeout(system, timeout);
    }

    // --- [ FMOD_System_GetNetworkTimeout ] ---

    /** {@code FMOD_RESULT FMOD_System_GetNetworkTimeout(FMOD_SYSTEM * system, int * timeout)} */
    public static @NativeType("FMOD_RESULT") int FMOD_System_GetNetworkTimeout(@NativeType("FMOD_SYSTEM *") long system, @NativeType("int *") IntBuffer timeout) {
        if (CHECKS) {
            check(timeout, 1);
        }
        return $.System_GetNetworkTimeout(system, memAddress(timeout));
    }

    // --- [ FMOD_System_SetUserData ] ---

    /** {@code FMOD_RESULT FMOD_System_SetUserData(FMOD_SYSTEM * system, void * userdata)} */
    public static @NativeType("FMOD_RESULT") int FMOD_System_SetUserData(@NativeType("FMOD_SYSTEM *") long system, @NativeType("void *") long userdata) {
        return $.System_SetUserData(system, userdata);
    }

    // --- [ FMOD_System_GetUserData ] ---

    /** {@code FMOD_RESULT FMOD_System_GetUserData(FMOD_SYSTEM * system, void ** userdata)} */
    public static @NativeType("FMOD_RESULT") int FMOD_System_GetUserData(@NativeType("FMOD_SYSTEM *") long system, @NativeType("void **") PointerBuffer userdata) {
        if (CHECKS) {
            check(userdata, 1);
        }
        return $.System_GetUserData(system, memAddress(userdata));
    }

    // --- [ FMOD_Sound_Release ] ---

    /** {@code FMOD_RESULT FMOD_Sound_Release(FMOD_SOUND * sound)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Sound_Release(@NativeType("FMOD_SOUND *") long sound) {
        return $.Sound_Release(sound);
    }

    // --- [ FMOD_Sound_GetSystemObject ] ---

    /** {@code FMOD_RESULT FMOD_Sound_GetSystemObject(FMOD_SOUND * sound, FMOD_SYSTEM ** system)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Sound_GetSystemObject(@NativeType("FMOD_SOUND *") long sound, @NativeType("FMOD_SYSTEM **") PointerBuffer system) {
        if (CHECKS) {
            check(system, 1);
        }
        return $.Sound_GetSystemObject(sound, memAddress(system));
    }

    // --- [ FMOD_Sound_Lock ] ---

    /** {@code FMOD_RESULT FMOD_Sound_Lock(FMOD_SOUND * sound, unsigned int offset, unsigned int length, void ** ptr1, void ** ptr2, unsigned int * len1, unsigned int * len2)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Sound_Lock(@NativeType("FMOD_SOUND *") long sound, @NativeType("unsigned int") int offset, @NativeType("unsigned int") int length, @NativeType("void **") PointerBuffer ptr1, @NativeType("void **") PointerBuffer ptr2, @NativeType("unsigned int *") IntBuffer len1, @NativeType("unsigned int *") IntBuffer len2) {
        if (CHECKS) {
            check(ptr1, 1);
            check(ptr2, 1);
            check(len1, 1);
            check(len2, 1);
        }
        return $.Sound_Lock(sound, offset, length, memAddress(ptr1), memAddress(ptr2), memAddress(len1), memAddress(len2));
    }

    // --- [ FMOD_Sound_Unlock ] ---

    /** {@code FMOD_RESULT FMOD_Sound_Unlock(FMOD_SOUND * sound, void * ptr1, void * ptr2, unsigned int len1, unsigned int len2)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Sound_Unlock(@NativeType("FMOD_SOUND *") long sound, @NativeType("void *") ByteBuffer ptr1, @NativeType("void *") ByteBuffer ptr2) {
        return $.Sound_Unlock(sound, memAddress(ptr1), memAddress(ptr2), ptr1.remaining(), ptr2.remaining());
    }

    // --- [ FMOD_Sound_SetDefaults ] ---

    /** {@code FMOD_RESULT FMOD_Sound_SetDefaults(FMOD_SOUND * sound, float frequency, int priority)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Sound_SetDefaults(@NativeType("FMOD_SOUND *") long sound, float frequency, int priority) {
        return $.Sound_SetDefaults(sound, frequency, priority);
    }

    // --- [ FMOD_Sound_GetDefaults ] ---

    /** {@code FMOD_RESULT FMOD_Sound_GetDefaults(FMOD_SOUND * sound, float * frequency, int * priority)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Sound_GetDefaults(@NativeType("FMOD_SOUND *") long sound, @Nullable @NativeType("float *") FloatBuffer frequency, @Nullable @NativeType("int *") IntBuffer priority) {
        if (CHECKS) {
            checkSafe(frequency, 1);
            checkSafe(priority, 1);
        }
        return $.Sound_GetDefaults(sound, memAddressSafe(frequency), memAddressSafe(priority));
    }

    // --- [ FMOD_Sound_Set3DMinMaxDistance ] ---

    /** {@code FMOD_RESULT FMOD_Sound_Set3DMinMaxDistance(FMOD_SOUND * sound, float min, float max)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Sound_Set3DMinMaxDistance(@NativeType("FMOD_SOUND *") long sound, float min, float max) {
        return $.Sound_Set3DMinMaxDistance(sound, min, max);
    }

    // --- [ FMOD_Sound_Get3DMinMaxDistance ] ---

    /** {@code FMOD_RESULT FMOD_Sound_Get3DMinMaxDistance(FMOD_SOUND * sound, float * min, float * max)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Sound_Get3DMinMaxDistance(@NativeType("FMOD_SOUND *") long sound, @Nullable @NativeType("float *") FloatBuffer min, @Nullable @NativeType("float *") FloatBuffer max) {
        if (CHECKS) {
            checkSafe(min, 1);
            checkSafe(max, 1);
        }
        return $.Sound_Get3DMinMaxDistance(sound, memAddressSafe(min), memAddressSafe(max));
    }

    // --- [ FMOD_Sound_Set3DConeSettings ] ---

    /** {@code FMOD_RESULT FMOD_Sound_Set3DConeSettings(FMOD_SOUND * sound, float insideconeangle, float outsideconeangle, float outsidevolume)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Sound_Set3DConeSettings(@NativeType("FMOD_SOUND *") long sound, float insideconeangle, float outsideconeangle, float outsidevolume) {
        return $.Sound_Set3DConeSettings(sound, insideconeangle, outsideconeangle, outsidevolume);
    }

    // --- [ FMOD_Sound_Get3DConeSettings ] ---

    /** {@code FMOD_RESULT FMOD_Sound_Get3DConeSettings(FMOD_SOUND * sound, float * insideconeangle, float * outsideconeangle, float * outsidevolume)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Sound_Get3DConeSettings(@NativeType("FMOD_SOUND *") long sound, @Nullable @NativeType("float *") FloatBuffer insideconeangle, @Nullable @NativeType("float *") FloatBuffer outsideconeangle, @Nullable @NativeType("float *") FloatBuffer outsidevolume) {
        if (CHECKS) {
            checkSafe(insideconeangle, 1);
            checkSafe(outsideconeangle, 1);
            checkSafe(outsidevolume, 1);
        }
        return $.Sound_Get3DConeSettings(sound, memAddressSafe(insideconeangle), memAddressSafe(outsideconeangle), memAddressSafe(outsidevolume));
    }

    // --- [ FMOD_Sound_Set3DCustomRolloff ] ---

    /** {@code FMOD_RESULT FMOD_Sound_Set3DCustomRolloff(FMOD_SOUND * sound, FMOD_VECTOR * points, int numpoints)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Sound_Set3DCustomRolloff(@NativeType("FMOD_SOUND *") long sound, @NativeType("FMOD_VECTOR *") FMOD_VECTOR.Buffer points) {
        return $.Sound_Set3DCustomRolloff(sound, points.address(), points.remaining());
    }

    // --- [ FMOD_Sound_Get3DCustomRolloff ] ---

    /** {@code FMOD_RESULT FMOD_Sound_Get3DCustomRolloff(FMOD_SOUND * sound, FMOD_VECTOR ** points, int * numpoints)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Sound_Get3DCustomRolloff(@NativeType("FMOD_SOUND *") long sound, @Nullable @NativeType("FMOD_VECTOR **") PointerBuffer points, @Nullable @NativeType("int *") IntBuffer numpoints) {
        if (CHECKS) {
            checkSafe(points, 1);
            checkSafe(numpoints, 1);
        }
        return $.Sound_Get3DCustomRolloff(sound, memAddressSafe(points), memAddressSafe(numpoints));
    }

    // --- [ FMOD_Sound_GetSubSound ] ---

    /** {@code FMOD_RESULT FMOD_Sound_GetSubSound(FMOD_SOUND * sound, int index, FMOD_SOUND ** subsound)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Sound_GetSubSound(@NativeType("FMOD_SOUND *") long sound, int index, @NativeType("FMOD_SOUND **") PointerBuffer subsound) {
        if (CHECKS) {
            check(subsound, 1);
        }
        return $.Sound_GetSubSound(sound, index, memAddress(subsound));
    }

    // --- [ FMOD_Sound_GetSubSoundParent ] ---

    /** {@code FMOD_RESULT FMOD_Sound_GetSubSoundParent(FMOD_SOUND * sound, FMOD_SOUND ** parentsound)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Sound_GetSubSoundParent(@NativeType("FMOD_SOUND *") long sound, @NativeType("FMOD_SOUND **") PointerBuffer parentsound) {
        if (CHECKS) {
            check(parentsound, 1);
        }
        return $.Sound_GetSubSoundParent(sound, memAddress(parentsound));
    }

    // --- [ FMOD_Sound_GetName ] ---

    /** {@code FMOD_RESULT FMOD_Sound_GetName(FMOD_SOUND * sound, char * name, int namelen)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Sound_GetName(@NativeType("FMOD_SOUND *") long sound, @NativeType("char *") ByteBuffer name) {
        return $.Sound_GetName(sound, memAddress(name), name.remaining());
    }

    // --- [ FMOD_Sound_GetLength ] ---

    /** {@code FMOD_RESULT FMOD_Sound_GetLength(FMOD_SOUND * sound, unsigned int * length, FMOD_TIMEUNIT lengthtype)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Sound_GetLength(@NativeType("FMOD_SOUND *") long sound, @NativeType("unsigned int *") IntBuffer length, @NativeType("FMOD_TIMEUNIT") int lengthtype) {
        if (CHECKS) {
            check(length, 1);
        }
        return $.Sound_GetLength(sound, memAddress(length), lengthtype);
    }

    // --- [ FMOD_Sound_GetFormat ] ---

    /** {@code FMOD_RESULT FMOD_Sound_GetFormat(FMOD_SOUND * sound, FMOD_SOUND_TYPE * type, FMOD_SOUND_FORMAT * format, int * channels, int * bits)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Sound_GetFormat(@NativeType("FMOD_SOUND *") long sound, @Nullable @NativeType("FMOD_SOUND_TYPE *") IntBuffer type, @Nullable @NativeType("FMOD_SOUND_FORMAT *") IntBuffer format, @Nullable @NativeType("int *") IntBuffer channels, @Nullable @NativeType("int *") IntBuffer bits) {
        if (CHECKS) {
            checkSafe(type, 1);
            checkSafe(format, 1);
            checkSafe(channels, 1);
            checkSafe(bits, 1);
        }
        return $.Sound_GetFormat(sound, memAddressSafe(type), memAddressSafe(format), memAddressSafe(channels), memAddressSafe(bits));
    }

    // --- [ FMOD_Sound_GetNumSubSounds ] ---

    /** {@code FMOD_RESULT FMOD_Sound_GetNumSubSounds(FMOD_SOUND * sound, int * numsubsounds)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Sound_GetNumSubSounds(@NativeType("FMOD_SOUND *") long sound, @NativeType("int *") IntBuffer numsubsounds) {
        if (CHECKS) {
            check(numsubsounds, 1);
        }
        return $.Sound_GetNumSubSounds(sound, memAddress(numsubsounds));
    }

    // --- [ FMOD_Sound_GetNumTags ] ---

    /** {@code FMOD_RESULT FMOD_Sound_GetNumTags(FMOD_SOUND * sound, int * numtags, int * numtagsupdated)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Sound_GetNumTags(@NativeType("FMOD_SOUND *") long sound, @Nullable @NativeType("int *") IntBuffer numtags, @Nullable @NativeType("int *") IntBuffer numtagsupdated) {
        if (CHECKS) {
            checkSafe(numtags, 1);
            checkSafe(numtagsupdated, 1);
        }
        return $.Sound_GetNumTags(sound, memAddressSafe(numtags), memAddressSafe(numtagsupdated));
    }

    // --- [ FMOD_Sound_GetTag ] ---

    /** {@code FMOD_RESULT FMOD_Sound_GetTag(FMOD_SOUND * sound, char const * name, int index, FMOD_TAG * tag)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Sound_GetTag(@NativeType("FMOD_SOUND *") long sound, @NativeType("char const *") ByteBuffer name, int index, @NativeType("FMOD_TAG *") FMOD_TAG tag) {
        if (CHECKS) {
            checkNT1(name);
        }
        return $.Sound_GetTag(sound, memAddress(name), index, tag.address());
    }

    /** {@code FMOD_RESULT FMOD_Sound_GetTag(FMOD_SOUND * sound, char const * name, int index, FMOD_TAG * tag)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Sound_GetTag(@NativeType("FMOD_SOUND *") long sound, @NativeType("char const *") CharSequence name, int index, @NativeType("FMOD_TAG *") FMOD_TAG tag) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(name, true);
            var nameEncoded = stack.getPointerAddress();
            return $.Sound_GetTag(sound, nameEncoded, index, tag.address());
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ FMOD_Sound_GetOpenState ] ---

    /** {@code FMOD_RESULT FMOD_Sound_GetOpenState(FMOD_SOUND * sound, FMOD_OPENSTATE * openstate, unsigned int * percentbuffered, FMOD_BOOL * starving, FMOD_BOOL * diskbusy)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Sound_GetOpenState(@NativeType("FMOD_SOUND *") long sound, @Nullable @NativeType("FMOD_OPENSTATE *") IntBuffer openstate, @Nullable @NativeType("unsigned int *") IntBuffer percentbuffered, @Nullable @NativeType("FMOD_BOOL *") IntBuffer starving, @Nullable @NativeType("FMOD_BOOL *") IntBuffer diskbusy) {
        if (CHECKS) {
            checkSafe(openstate, 1);
            checkSafe(percentbuffered, 1);
            checkSafe(starving, 1);
            checkSafe(diskbusy, 1);
        }
        return $.Sound_GetOpenState(sound, memAddressSafe(openstate), memAddressSafe(percentbuffered), memAddressSafe(starving), memAddressSafe(diskbusy));
    }

    // --- [ FMOD_Sound_ReadData ] ---

    /** {@code FMOD_RESULT FMOD_Sound_ReadData(FMOD_SOUND * sound, void * buffer, unsigned int length, unsigned int * read)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Sound_ReadData(@NativeType("FMOD_SOUND *") long sound, @NativeType("void *") ByteBuffer buffer, @Nullable @NativeType("unsigned int *") IntBuffer read) {
        if (CHECKS) {
            checkSafe(read, 1);
        }
        return $.Sound_ReadData(sound, memAddress(buffer), buffer.remaining(), memAddressSafe(read));
    }

    // --- [ FMOD_Sound_SeekData ] ---

    /** {@code FMOD_RESULT FMOD_Sound_SeekData(FMOD_SOUND * sound, unsigned int pcm)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Sound_SeekData(@NativeType("FMOD_SOUND *") long sound, @NativeType("unsigned int") int pcm) {
        return $.Sound_SeekData(sound, pcm);
    }

    // --- [ FMOD_Sound_SetSoundGroup ] ---

    /** {@code FMOD_RESULT FMOD_Sound_SetSoundGroup(FMOD_SOUND * sound, FMOD_SOUNDGROUP * soundgroup)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Sound_SetSoundGroup(@NativeType("FMOD_SOUND *") long sound, @NativeType("FMOD_SOUNDGROUP *") long soundgroup) {
        return $.Sound_SetSoundGroup(sound, soundgroup);
    }

    // --- [ FMOD_Sound_GetSoundGroup ] ---

    /** {@code FMOD_RESULT FMOD_Sound_GetSoundGroup(FMOD_SOUND * sound, FMOD_SOUNDGROUP ** soundgroup)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Sound_GetSoundGroup(@NativeType("FMOD_SOUND *") long sound, @NativeType("FMOD_SOUNDGROUP **") PointerBuffer soundgroup) {
        if (CHECKS) {
            check(soundgroup, 1);
        }
        return $.Sound_GetSoundGroup(sound, memAddress(soundgroup));
    }

    // --- [ FMOD_Sound_GetNumSyncPoints ] ---

    /** {@code FMOD_RESULT FMOD_Sound_GetNumSyncPoints(FMOD_SOUND * sound, int * numsyncpoints)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Sound_GetNumSyncPoints(@NativeType("FMOD_SOUND *") long sound, @NativeType("int *") IntBuffer numsyncpoints) {
        if (CHECKS) {
            check(numsyncpoints, 1);
        }
        return $.Sound_GetNumSyncPoints(sound, memAddress(numsyncpoints));
    }

    // --- [ FMOD_Sound_GetSyncPoint ] ---

    /** {@code FMOD_RESULT FMOD_Sound_GetSyncPoint(FMOD_SOUND * sound, int index, FMOD_SYNCPOINT ** point)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Sound_GetSyncPoint(@NativeType("FMOD_SOUND *") long sound, int index, @NativeType("FMOD_SYNCPOINT **") PointerBuffer point) {
        if (CHECKS) {
            check(point, 1);
        }
        return $.Sound_GetSyncPoint(sound, index, memAddress(point));
    }

    // --- [ FMOD_Sound_GetSyncPointInfo ] ---

    /** {@code FMOD_RESULT FMOD_Sound_GetSyncPointInfo(FMOD_SOUND * sound, FMOD_SYNCPOINT * point, char * name, int namelen, unsigned int * offset, FMOD_TIMEUNIT offsettype)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Sound_GetSyncPointInfo(@NativeType("FMOD_SOUND *") long sound, @NativeType("FMOD_SYNCPOINT *") long point, @NativeType("char *") ByteBuffer name, @Nullable @NativeType("unsigned int *") IntBuffer offset, @NativeType("FMOD_TIMEUNIT") int offsettype) {
        if (CHECKS) {
            checkSafe(offset, 1);
        }
        return $.Sound_GetSyncPointInfo(sound, point, memAddress(name), name.remaining(), memAddressSafe(offset), offsettype);
    }

    // --- [ FMOD_Sound_AddSyncPoint ] ---

    /** {@code FMOD_RESULT FMOD_Sound_AddSyncPoint(FMOD_SOUND * sound, unsigned int offset, FMOD_TIMEUNIT offsettype, char const * name, FMOD_SYNCPOINT ** point)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Sound_AddSyncPoint(@NativeType("FMOD_SOUND *") long sound, @NativeType("unsigned int") int offset, @NativeType("FMOD_TIMEUNIT") int offsettype, @NativeType("char const *") ByteBuffer name, @Nullable @NativeType("FMOD_SYNCPOINT **") PointerBuffer point) {
        if (CHECKS) {
            checkNT1(name);
            checkSafe(point, 1);
        }
        return $.Sound_AddSyncPoint(sound, offset, offsettype, memAddress(name), memAddressSafe(point));
    }

    /** {@code FMOD_RESULT FMOD_Sound_AddSyncPoint(FMOD_SOUND * sound, unsigned int offset, FMOD_TIMEUNIT offsettype, char const * name, FMOD_SYNCPOINT ** point)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Sound_AddSyncPoint(@NativeType("FMOD_SOUND *") long sound, @NativeType("unsigned int") int offset, @NativeType("FMOD_TIMEUNIT") int offsettype, @NativeType("char const *") CharSequence name, @Nullable @NativeType("FMOD_SYNCPOINT **") PointerBuffer point) {
        if (CHECKS) {
            checkSafe(point, 1);
        }
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(name, true);
            var nameEncoded = stack.getPointerAddress();
            return $.Sound_AddSyncPoint(sound, offset, offsettype, nameEncoded, memAddressSafe(point));
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ FMOD_Sound_DeleteSyncPoint ] ---

    /** {@code FMOD_RESULT FMOD_Sound_DeleteSyncPoint(FMOD_SOUND * sound, FMOD_SYNCPOINT * point)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Sound_DeleteSyncPoint(@NativeType("FMOD_SOUND *") long sound, @NativeType("FMOD_SYNCPOINT *") long point) {
        return $.Sound_DeleteSyncPoint(sound, point);
    }

    // --- [ FMOD_Sound_SetMode ] ---

    /** {@code FMOD_RESULT FMOD_Sound_SetMode(FMOD_SOUND * sound, FMOD_MODE mode)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Sound_SetMode(@NativeType("FMOD_SOUND *") long sound, @NativeType("FMOD_MODE") int mode) {
        return $.Sound_SetMode(sound, mode);
    }

    // --- [ FMOD_Sound_GetMode ] ---

    /** {@code FMOD_RESULT FMOD_Sound_GetMode(FMOD_SOUND * sound, FMOD_MODE * mode)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Sound_GetMode(@NativeType("FMOD_SOUND *") long sound, @NativeType("FMOD_MODE *") IntBuffer mode) {
        if (CHECKS) {
            check(mode, 1);
        }
        return $.Sound_GetMode(sound, memAddress(mode));
    }

    // --- [ FMOD_Sound_SetLoopCount ] ---

    /** {@code FMOD_RESULT FMOD_Sound_SetLoopCount(FMOD_SOUND * sound, int loopcount)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Sound_SetLoopCount(@NativeType("FMOD_SOUND *") long sound, int loopcount) {
        return $.Sound_SetLoopCount(sound, loopcount);
    }

    // --- [ FMOD_Sound_GetLoopCount ] ---

    /** {@code FMOD_RESULT FMOD_Sound_GetLoopCount(FMOD_SOUND * sound, int * loopcount)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Sound_GetLoopCount(@NativeType("FMOD_SOUND *") long sound, @NativeType("int *") IntBuffer loopcount) {
        if (CHECKS) {
            check(loopcount, 1);
        }
        return $.Sound_GetLoopCount(sound, memAddress(loopcount));
    }

    // --- [ FMOD_Sound_SetLoopPoints ] ---

    /** {@code FMOD_RESULT FMOD_Sound_SetLoopPoints(FMOD_SOUND * sound, unsigned int loopstart, FMOD_TIMEUNIT loopstarttype, unsigned int loopend, FMOD_TIMEUNIT loopendtype)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Sound_SetLoopPoints(@NativeType("FMOD_SOUND *") long sound, @NativeType("unsigned int") int loopstart, @NativeType("FMOD_TIMEUNIT") int loopstarttype, @NativeType("unsigned int") int loopend, @NativeType("FMOD_TIMEUNIT") int loopendtype) {
        return $.Sound_SetLoopPoints(sound, loopstart, loopstarttype, loopend, loopendtype);
    }

    // --- [ FMOD_Sound_GetLoopPoints ] ---

    /** {@code FMOD_RESULT FMOD_Sound_GetLoopPoints(FMOD_SOUND * sound, unsigned int * loopstart, FMOD_TIMEUNIT loopstarttype, unsigned int * loopend, FMOD_TIMEUNIT loopendtype)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Sound_GetLoopPoints(@NativeType("FMOD_SOUND *") long sound, @Nullable @NativeType("unsigned int *") IntBuffer loopstart, @NativeType("FMOD_TIMEUNIT") int loopstarttype, @Nullable @NativeType("unsigned int *") IntBuffer loopend, @NativeType("FMOD_TIMEUNIT") int loopendtype) {
        if (CHECKS) {
            checkSafe(loopstart, 1);
            checkSafe(loopend, 1);
        }
        return $.Sound_GetLoopPoints(sound, memAddressSafe(loopstart), loopstarttype, memAddressSafe(loopend), loopendtype);
    }

    // --- [ FMOD_Sound_GetMusicNumChannels ] ---

    /** {@code FMOD_RESULT FMOD_Sound_GetMusicNumChannels(FMOD_SOUND * sound, int * numchannels)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Sound_GetMusicNumChannels(@NativeType("FMOD_SOUND *") long sound, @NativeType("int *") IntBuffer numchannels) {
        if (CHECKS) {
            check(numchannels, 1);
        }
        return $.Sound_GetMusicNumChannels(sound, memAddress(numchannels));
    }

    // --- [ FMOD_Sound_SetMusicChannelVolume ] ---

    /** {@code FMOD_RESULT FMOD_Sound_SetMusicChannelVolume(FMOD_SOUND * sound, int channel, float volume)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Sound_SetMusicChannelVolume(@NativeType("FMOD_SOUND *") long sound, int channel, float volume) {
        return $.Sound_SetMusicChannelVolume(sound, channel, volume);
    }

    // --- [ FMOD_Sound_GetMusicChannelVolume ] ---

    /** {@code FMOD_RESULT FMOD_Sound_GetMusicChannelVolume(FMOD_SOUND * sound, int channel, float * volume)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Sound_GetMusicChannelVolume(@NativeType("FMOD_SOUND *") long sound, int channel, @NativeType("float *") FloatBuffer volume) {
        if (CHECKS) {
            check(volume, 1);
        }
        return $.Sound_GetMusicChannelVolume(sound, channel, memAddress(volume));
    }

    // --- [ FMOD_Sound_SetMusicSpeed ] ---

    /** {@code FMOD_RESULT FMOD_Sound_SetMusicSpeed(FMOD_SOUND * sound, float speed)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Sound_SetMusicSpeed(@NativeType("FMOD_SOUND *") long sound, float speed) {
        return $.Sound_SetMusicSpeed(sound, speed);
    }

    // --- [ FMOD_Sound_GetMusicSpeed ] ---

    /** {@code FMOD_RESULT FMOD_Sound_GetMusicSpeed(FMOD_SOUND * sound, float * speed)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Sound_GetMusicSpeed(@NativeType("FMOD_SOUND *") long sound, @NativeType("float *") FloatBuffer speed) {
        if (CHECKS) {
            check(speed, 1);
        }
        return $.Sound_GetMusicSpeed(sound, memAddress(speed));
    }

    // --- [ FMOD_Sound_SetUserData ] ---

    /** {@code FMOD_RESULT FMOD_Sound_SetUserData(FMOD_SOUND * sound, void * userdata)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Sound_SetUserData(@NativeType("FMOD_SOUND *") long sound, @NativeType("void *") long userdata) {
        return $.Sound_SetUserData(sound, userdata);
    }

    // --- [ FMOD_Sound_GetUserData ] ---

    /** {@code FMOD_RESULT FMOD_Sound_GetUserData(FMOD_SOUND * sound, void ** userdata)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Sound_GetUserData(@NativeType("FMOD_SOUND *") long sound, @NativeType("void **") PointerBuffer userdata) {
        if (CHECKS) {
            check(userdata, 1);
        }
        return $.Sound_GetUserData(sound, memAddress(userdata));
    }

    // --- [ FMOD_Channel_GetSystemObject ] ---

    /** {@code FMOD_RESULT FMOD_Channel_GetSystemObject(FMOD_CHANNEL * channel, FMOD_SYSTEM ** system)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Channel_GetSystemObject(@NativeType("FMOD_CHANNEL *") long channel, @NativeType("FMOD_SYSTEM **") PointerBuffer system) {
        if (CHECKS) {
            check(system, 1);
        }
        return $.Channel_GetSystemObject(channel, memAddress(system));
    }

    // --- [ FMOD_Channel_Stop ] ---

    /** {@code FMOD_RESULT FMOD_Channel_Stop(FMOD_CHANNEL * channel)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Channel_Stop(@NativeType("FMOD_CHANNEL *") long channel) {
        return $.Channel_Stop(channel);
    }

    // --- [ FMOD_Channel_SetPaused ] ---

    /** {@code FMOD_RESULT FMOD_Channel_SetPaused(FMOD_CHANNEL * channel, FMOD_BOOL paused)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Channel_SetPaused(@NativeType("FMOD_CHANNEL *") long channel, @NativeType("FMOD_BOOL") int paused) {
        return $.Channel_SetPaused(channel, paused);
    }

    // --- [ FMOD_Channel_GetPaused ] ---

    /** {@code FMOD_RESULT FMOD_Channel_GetPaused(FMOD_CHANNEL * channel, FMOD_BOOL * paused)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Channel_GetPaused(@NativeType("FMOD_CHANNEL *") long channel, @NativeType("FMOD_BOOL *") IntBuffer paused) {
        if (CHECKS) {
            check(paused, 1);
        }
        return $.Channel_GetPaused(channel, memAddress(paused));
    }

    // --- [ FMOD_Channel_SetVolume ] ---

    /** {@code FMOD_RESULT FMOD_Channel_SetVolume(FMOD_CHANNEL * channel, float volume)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Channel_SetVolume(@NativeType("FMOD_CHANNEL *") long channel, float volume) {
        return $.Channel_SetVolume(channel, volume);
    }

    // --- [ FMOD_Channel_GetVolume ] ---

    /** {@code FMOD_RESULT FMOD_Channel_GetVolume(FMOD_CHANNEL * channel, float * volume)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Channel_GetVolume(@NativeType("FMOD_CHANNEL *") long channel, @NativeType("float *") FloatBuffer volume) {
        if (CHECKS) {
            check(volume, 1);
        }
        return $.Channel_GetVolume(channel, memAddress(volume));
    }

    // --- [ FMOD_Channel_SetVolumeRamp ] ---

    /** {@code FMOD_RESULT FMOD_Channel_SetVolumeRamp(FMOD_CHANNEL * channel, FMOD_BOOL ramp)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Channel_SetVolumeRamp(@NativeType("FMOD_CHANNEL *") long channel, @NativeType("FMOD_BOOL") int ramp) {
        return $.Channel_SetVolumeRamp(channel, ramp);
    }

    // --- [ FMOD_Channel_GetVolumeRamp ] ---

    /** {@code FMOD_RESULT FMOD_Channel_GetVolumeRamp(FMOD_CHANNEL * channel, FMOD_BOOL * ramp)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Channel_GetVolumeRamp(@NativeType("FMOD_CHANNEL *") long channel, @NativeType("FMOD_BOOL *") IntBuffer ramp) {
        if (CHECKS) {
            check(ramp, 1);
        }
        return $.Channel_GetVolumeRamp(channel, memAddress(ramp));
    }

    // --- [ FMOD_Channel_GetAudibility ] ---

    /** {@code FMOD_RESULT FMOD_Channel_GetAudibility(FMOD_CHANNEL * channel, float * audibility)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Channel_GetAudibility(@NativeType("FMOD_CHANNEL *") long channel, @NativeType("float *") FloatBuffer audibility) {
        if (CHECKS) {
            check(audibility, 1);
        }
        return $.Channel_GetAudibility(channel, memAddress(audibility));
    }

    // --- [ FMOD_Channel_SetPitch ] ---

    /** {@code FMOD_RESULT FMOD_Channel_SetPitch(FMOD_CHANNEL * channel, float pitch)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Channel_SetPitch(@NativeType("FMOD_CHANNEL *") long channel, float pitch) {
        return $.Channel_SetPitch(channel, pitch);
    }

    // --- [ FMOD_Channel_GetPitch ] ---

    /** {@code FMOD_RESULT FMOD_Channel_GetPitch(FMOD_CHANNEL * channel, float * pitch)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Channel_GetPitch(@NativeType("FMOD_CHANNEL *") long channel, @NativeType("float *") FloatBuffer pitch) {
        if (CHECKS) {
            check(pitch, 1);
        }
        return $.Channel_GetPitch(channel, memAddress(pitch));
    }

    // --- [ FMOD_Channel_SetMute ] ---

    /** {@code FMOD_RESULT FMOD_Channel_SetMute(FMOD_CHANNEL * channel, FMOD_BOOL mute)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Channel_SetMute(@NativeType("FMOD_CHANNEL *") long channel, @NativeType("FMOD_BOOL") int mute) {
        return $.Channel_SetMute(channel, mute);
    }

    // --- [ FMOD_Channel_GetMute ] ---

    /** {@code FMOD_RESULT FMOD_Channel_GetMute(FMOD_CHANNEL * channel, FMOD_BOOL * mute)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Channel_GetMute(@NativeType("FMOD_CHANNEL *") long channel, @NativeType("FMOD_BOOL *") IntBuffer mute) {
        if (CHECKS) {
            check(mute, 1);
        }
        return $.Channel_GetMute(channel, memAddress(mute));
    }

    // --- [ FMOD_Channel_SetReverbProperties ] ---

    /** {@code FMOD_RESULT FMOD_Channel_SetReverbProperties(FMOD_CHANNEL * channel, int instance, float wet)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Channel_SetReverbProperties(@NativeType("FMOD_CHANNEL *") long channel, int instance, float wet) {
        return $.Channel_SetReverbProperties(channel, instance, wet);
    }

    // --- [ FMOD_Channel_GetReverbProperties ] ---

    /** {@code FMOD_RESULT FMOD_Channel_GetReverbProperties(FMOD_CHANNEL * channel, int instance, float * wet)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Channel_GetReverbProperties(@NativeType("FMOD_CHANNEL *") long channel, int instance, @NativeType("float *") FloatBuffer wet) {
        if (CHECKS) {
            check(wet, 1);
        }
        return $.Channel_GetReverbProperties(channel, instance, memAddress(wet));
    }

    // --- [ FMOD_Channel_SetLowPassGain ] ---

    /** {@code FMOD_RESULT FMOD_Channel_SetLowPassGain(FMOD_CHANNEL * channel, float gain)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Channel_SetLowPassGain(@NativeType("FMOD_CHANNEL *") long channel, float gain) {
        return $.Channel_SetLowPassGain(channel, gain);
    }

    // --- [ FMOD_Channel_GetLowPassGain ] ---

    /** {@code FMOD_RESULT FMOD_Channel_GetLowPassGain(FMOD_CHANNEL * channel, float * gain)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Channel_GetLowPassGain(@NativeType("FMOD_CHANNEL *") long channel, @NativeType("float *") FloatBuffer gain) {
        if (CHECKS) {
            check(gain, 1);
        }
        return $.Channel_GetLowPassGain(channel, memAddress(gain));
    }

    // --- [ FMOD_Channel_SetMode ] ---

    /** {@code FMOD_RESULT FMOD_Channel_SetMode(FMOD_CHANNEL * channel, FMOD_MODE mode)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Channel_SetMode(@NativeType("FMOD_CHANNEL *") long channel, @NativeType("FMOD_MODE") int mode) {
        return $.Channel_SetMode(channel, mode);
    }

    // --- [ FMOD_Channel_GetMode ] ---

    /** {@code FMOD_RESULT FMOD_Channel_GetMode(FMOD_CHANNEL * channel, FMOD_MODE * mode)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Channel_GetMode(@NativeType("FMOD_CHANNEL *") long channel, @NativeType("FMOD_MODE *") IntBuffer mode) {
        if (CHECKS) {
            check(mode, 1);
        }
        return $.Channel_GetMode(channel, memAddress(mode));
    }

    // --- [ FMOD_Channel_SetCallback ] ---

    /** {@code FMOD_RESULT FMOD_Channel_SetCallback(FMOD_CHANNEL * channel, FMOD_CHANNELCONTROL_CALLBACK callback)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Channel_SetCallback(@NativeType("FMOD_CHANNEL *") long channel, @Nullable FMOD_CHANNELCONTROL_CALLBACK callback) {
        return $.Channel_SetCallback(channel, memAddressSafe(callback));
    }

    // --- [ FMOD_Channel_IsPlaying ] ---

    /** {@code FMOD_RESULT FMOD_Channel_IsPlaying(FMOD_CHANNEL * channel, FMOD_BOOL * isplaying)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Channel_IsPlaying(@NativeType("FMOD_CHANNEL *") long channel, @NativeType("FMOD_BOOL *") IntBuffer isplaying) {
        if (CHECKS) {
            check(isplaying, 1);
        }
        return $.Channel_IsPlaying(channel, memAddress(isplaying));
    }

    // --- [ FMOD_Channel_SetPan ] ---

    /** {@code FMOD_RESULT FMOD_Channel_SetPan(FMOD_CHANNEL * channel, float pan)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Channel_SetPan(@NativeType("FMOD_CHANNEL *") long channel, float pan) {
        return $.Channel_SetPan(channel, pan);
    }

    // --- [ FMOD_Channel_SetMixLevelsOutput ] ---

    /** {@code FMOD_RESULT FMOD_Channel_SetMixLevelsOutput(FMOD_CHANNEL * channel, float frontleft, float frontright, float center, float lfe, float surroundleft, float surroundright, float backleft, float backright)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Channel_SetMixLevelsOutput(@NativeType("FMOD_CHANNEL *") long channel, float frontleft, float frontright, float center, float lfe, float surroundleft, float surroundright, float backleft, float backright) {
        return $.Channel_SetMixLevelsOutput(channel, frontleft, frontright, center, lfe, surroundleft, surroundright, backleft, backright);
    }

    // --- [ FMOD_Channel_SetMixLevelsInput ] ---

    /** {@code FMOD_RESULT FMOD_Channel_SetMixLevelsInput(FMOD_CHANNEL * channel, float * levels, int numlevels)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Channel_SetMixLevelsInput(@NativeType("FMOD_CHANNEL *") long channel, @NativeType("float *") FloatBuffer levels) {
        return $.Channel_SetMixLevelsInput(channel, memAddress(levels), levels.remaining());
    }

    // --- [ FMOD_Channel_SetMixMatrix ] ---

    /** {@code FMOD_RESULT FMOD_Channel_SetMixMatrix(FMOD_CHANNEL * channel, float * matrix, int outchannels, int inchannels, int inchannel_hop)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Channel_SetMixMatrix(@NativeType("FMOD_CHANNEL *") long channel, @Nullable @NativeType("float *") FloatBuffer matrix, int outchannels, int inchannels, int inchannel_hop) {
        if (CHECKS) {
            checkSafe(matrix, outchannels * (inchannel_hop == 0 ? inchannels : inchannel_hop));
        }
        return $.Channel_SetMixMatrix(channel, memAddressSafe(matrix), outchannels, inchannels, inchannel_hop);
    }

    // --- [ FMOD_Channel_GetMixMatrix ] ---

    /** {@code FMOD_RESULT FMOD_Channel_GetMixMatrix(FMOD_CHANNEL * channel, float * matrix, int * outchannels, int * inchannels, int inchannel_hop)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Channel_GetMixMatrix(@NativeType("FMOD_CHANNEL *") long channel, @Nullable @NativeType("float *") FloatBuffer matrix, @Nullable @NativeType("int *") IntBuffer outchannels, @Nullable @NativeType("int *") IntBuffer inchannels, int inchannel_hop) {
        if (CHECKS) {
            checkSafe(outchannels, 1);
            checkSafe(inchannels, 1);
        }
        return $.Channel_GetMixMatrix(channel, memAddressSafe(matrix), memAddressSafe(outchannels), memAddressSafe(inchannels), inchannel_hop);
    }

    // --- [ FMOD_Channel_GetDSPClock ] ---

    /** {@code FMOD_RESULT FMOD_Channel_GetDSPClock(FMOD_CHANNEL * channel, unsigned long long * dspclock, unsigned long long * parentclock)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Channel_GetDSPClock(@NativeType("FMOD_CHANNEL *") long channel, @Nullable @NativeType("unsigned long long *") LongBuffer dspclock, @Nullable @NativeType("unsigned long long *") LongBuffer parentclock) {
        if (CHECKS) {
            checkSafe(dspclock, 1);
            checkSafe(parentclock, 1);
        }
        return $.Channel_GetDSPClock(channel, memAddressSafe(dspclock), memAddressSafe(parentclock));
    }

    // --- [ FMOD_Channel_SetDelay ] ---

    /** {@code FMOD_RESULT FMOD_Channel_SetDelay(FMOD_CHANNEL * channel, unsigned long long dspclock_start, unsigned long long dspclock_end, FMOD_BOOL stopchannels)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Channel_SetDelay(@NativeType("FMOD_CHANNEL *") long channel, @NativeType("unsigned long long") long dspclock_start, @NativeType("unsigned long long") long dspclock_end, @NativeType("FMOD_BOOL") int stopchannels) {
        return $.Channel_SetDelay(channel, dspclock_start, dspclock_end, stopchannels);
    }

    // --- [ FMOD_Channel_GetDelay ] ---

    /** {@code FMOD_RESULT FMOD_Channel_GetDelay(FMOD_CHANNEL * channel, unsigned long long * dspclock_start, unsigned long long * dspclock_end, FMOD_BOOL * stopchannels)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Channel_GetDelay(@NativeType("FMOD_CHANNEL *") long channel, @Nullable @NativeType("unsigned long long *") LongBuffer dspclock_start, @Nullable @NativeType("unsigned long long *") LongBuffer dspclock_end, @Nullable @NativeType("FMOD_BOOL *") IntBuffer stopchannels) {
        if (CHECKS) {
            checkSafe(dspclock_start, 1);
            checkSafe(dspclock_end, 1);
            checkSafe(stopchannels, 1);
        }
        return $.Channel_GetDelay(channel, memAddressSafe(dspclock_start), memAddressSafe(dspclock_end), memAddressSafe(stopchannels));
    }

    // --- [ FMOD_Channel_AddFadePoint ] ---

    /** {@code FMOD_RESULT FMOD_Channel_AddFadePoint(FMOD_CHANNEL * channel, unsigned long long dspclock, float volume)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Channel_AddFadePoint(@NativeType("FMOD_CHANNEL *") long channel, @NativeType("unsigned long long") long dspclock, float volume) {
        return $.Channel_AddFadePoint(channel, dspclock, volume);
    }

    // --- [ FMOD_Channel_SetFadePointRamp ] ---

    /** {@code FMOD_RESULT FMOD_Channel_SetFadePointRamp(FMOD_CHANNEL * channel, unsigned long long dspclock, float volume)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Channel_SetFadePointRamp(@NativeType("FMOD_CHANNEL *") long channel, @NativeType("unsigned long long") long dspclock, float volume) {
        return $.Channel_SetFadePointRamp(channel, dspclock, volume);
    }

    // --- [ FMOD_Channel_RemoveFadePoints ] ---

    /** {@code FMOD_RESULT FMOD_Channel_RemoveFadePoints(FMOD_CHANNEL * channel, unsigned long long dspclock_start, unsigned long long dspclock_end)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Channel_RemoveFadePoints(@NativeType("FMOD_CHANNEL *") long channel, @NativeType("unsigned long long") long dspclock_start, @NativeType("unsigned long long") long dspclock_end) {
        return $.Channel_RemoveFadePoints(channel, dspclock_start, dspclock_end);
    }

    // --- [ FMOD_Channel_GetFadePoints ] ---

    /** {@code FMOD_RESULT FMOD_Channel_GetFadePoints(FMOD_CHANNEL * channel, unsigned int * numpoints, unsigned long long * point_dspclock, float * point_volume)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Channel_GetFadePoints(@NativeType("FMOD_CHANNEL *") long channel, @NativeType("unsigned int *") IntBuffer numpoints, @Nullable @NativeType("unsigned long long *") LongBuffer point_dspclock, @Nullable @NativeType("float *") FloatBuffer point_volume) {
        if (CHECKS) {
            check(numpoints, 1);
            checkSafe(point_dspclock, 1);
            checkSafe(point_volume, 1);
        }
        return $.Channel_GetFadePoints(channel, memAddress(numpoints), memAddressSafe(point_dspclock), memAddressSafe(point_volume));
    }

    // --- [ FMOD_Channel_GetDSP ] ---

    /** {@code FMOD_RESULT FMOD_Channel_GetDSP(FMOD_CHANNEL * channel, int index, FMOD_DSP ** dsp)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Channel_GetDSP(@NativeType("FMOD_CHANNEL *") long channel, int index, @NativeType("FMOD_DSP **") PointerBuffer dsp) {
        if (CHECKS) {
            check(dsp, 1);
        }
        return $.Channel_GetDSP(channel, index, memAddress(dsp));
    }

    // --- [ FMOD_Channel_AddDSP ] ---

    /** {@code FMOD_RESULT FMOD_Channel_AddDSP(FMOD_CHANNEL * channel, int index, FMOD_DSP * dsp)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Channel_AddDSP(@NativeType("FMOD_CHANNEL *") long channel, int index, @NativeType("FMOD_DSP *") long dsp) {
        return $.Channel_AddDSP(channel, index, dsp);
    }

    // --- [ FMOD_Channel_RemoveDSP ] ---

    /** {@code FMOD_RESULT FMOD_Channel_RemoveDSP(FMOD_CHANNEL * channel, FMOD_DSP * dsp)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Channel_RemoveDSP(@NativeType("FMOD_CHANNEL *") long channel, @NativeType("FMOD_DSP *") long dsp) {
        return $.Channel_RemoveDSP(channel, dsp);
    }

    // --- [ FMOD_Channel_GetNumDSPs ] ---

    /** {@code FMOD_RESULT FMOD_Channel_GetNumDSPs(FMOD_CHANNEL * channel, int * numdsps)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Channel_GetNumDSPs(@NativeType("FMOD_CHANNEL *") long channel, @NativeType("int *") IntBuffer numdsps) {
        if (CHECKS) {
            check(numdsps, 1);
        }
        return $.Channel_GetNumDSPs(channel, memAddress(numdsps));
    }

    // --- [ FMOD_Channel_SetDSPIndex ] ---

    /** {@code FMOD_RESULT FMOD_Channel_SetDSPIndex(FMOD_CHANNEL * channel, FMOD_DSP * dsp, int index)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Channel_SetDSPIndex(@NativeType("FMOD_CHANNEL *") long channel, @NativeType("FMOD_DSP *") long dsp, int index) {
        return $.Channel_SetDSPIndex(channel, dsp, index);
    }

    // --- [ FMOD_Channel_GetDSPIndex ] ---

    /** {@code FMOD_RESULT FMOD_Channel_GetDSPIndex(FMOD_CHANNEL * channel, FMOD_DSP * dsp, int * index)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Channel_GetDSPIndex(@NativeType("FMOD_CHANNEL *") long channel, @NativeType("FMOD_DSP *") long dsp, @NativeType("int *") IntBuffer index) {
        if (CHECKS) {
            check(index, 1);
        }
        return $.Channel_GetDSPIndex(channel, dsp, memAddress(index));
    }

    // --- [ FMOD_Channel_Set3DAttributes ] ---

    /** {@code FMOD_RESULT FMOD_Channel_Set3DAttributes(FMOD_CHANNEL * channel, FMOD_VECTOR const * pos, FMOD_VECTOR const * vel)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Channel_Set3DAttributes(@NativeType("FMOD_CHANNEL *") long channel, @Nullable @NativeType("FMOD_VECTOR const *") FMOD_VECTOR pos, @Nullable @NativeType("FMOD_VECTOR const *") FMOD_VECTOR vel) {
        return $.Channel_Set3DAttributes(channel, memAddressSafe(pos), memAddressSafe(vel));
    }

    // --- [ FMOD_Channel_Get3DAttributes ] ---

    /** {@code FMOD_RESULT FMOD_Channel_Get3DAttributes(FMOD_CHANNEL * channel, FMOD_VECTOR * pos, FMOD_VECTOR * vel)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Channel_Get3DAttributes(@NativeType("FMOD_CHANNEL *") long channel, @Nullable @NativeType("FMOD_VECTOR *") FMOD_VECTOR pos, @Nullable @NativeType("FMOD_VECTOR *") FMOD_VECTOR vel) {
        return $.Channel_Get3DAttributes(channel, memAddressSafe(pos), memAddressSafe(vel));
    }

    // --- [ FMOD_Channel_Set3DMinMaxDistance ] ---

    /** {@code FMOD_RESULT FMOD_Channel_Set3DMinMaxDistance(FMOD_CHANNEL * channel, float mindistance, float maxdistance)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Channel_Set3DMinMaxDistance(@NativeType("FMOD_CHANNEL *") long channel, float mindistance, float maxdistance) {
        return $.Channel_Set3DMinMaxDistance(channel, mindistance, maxdistance);
    }

    // --- [ FMOD_Channel_Get3DMinMaxDistance ] ---

    /** {@code FMOD_RESULT FMOD_Channel_Get3DMinMaxDistance(FMOD_CHANNEL * channel, float * mindistance, float * maxdistance)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Channel_Get3DMinMaxDistance(@NativeType("FMOD_CHANNEL *") long channel, @Nullable @NativeType("float *") FloatBuffer mindistance, @Nullable @NativeType("float *") FloatBuffer maxdistance) {
        if (CHECKS) {
            checkSafe(mindistance, 1);
            checkSafe(maxdistance, 1);
        }
        return $.Channel_Get3DMinMaxDistance(channel, memAddressSafe(mindistance), memAddressSafe(maxdistance));
    }

    // --- [ FMOD_Channel_Set3DConeSettings ] ---

    /** {@code FMOD_RESULT FMOD_Channel_Set3DConeSettings(FMOD_CHANNEL * channel, float insideconeangle, float outsideconeangle, float outsidevolume)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Channel_Set3DConeSettings(@NativeType("FMOD_CHANNEL *") long channel, float insideconeangle, float outsideconeangle, float outsidevolume) {
        return $.Channel_Set3DConeSettings(channel, insideconeangle, outsideconeangle, outsidevolume);
    }

    // --- [ FMOD_Channel_Get3DConeSettings ] ---

    /** {@code FMOD_RESULT FMOD_Channel_Get3DConeSettings(FMOD_CHANNEL * channel, float * insideconeangle, float * outsideconeangle, float * outsidevolume)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Channel_Get3DConeSettings(@NativeType("FMOD_CHANNEL *") long channel, @Nullable @NativeType("float *") FloatBuffer insideconeangle, @Nullable @NativeType("float *") FloatBuffer outsideconeangle, @Nullable @NativeType("float *") FloatBuffer outsidevolume) {
        if (CHECKS) {
            checkSafe(insideconeangle, 1);
            checkSafe(outsideconeangle, 1);
            checkSafe(outsidevolume, 1);
        }
        return $.Channel_Get3DConeSettings(channel, memAddressSafe(insideconeangle), memAddressSafe(outsideconeangle), memAddressSafe(outsidevolume));
    }

    // --- [ FMOD_Channel_Set3DConeOrientation ] ---

    /** {@code FMOD_RESULT FMOD_Channel_Set3DConeOrientation(FMOD_CHANNEL * channel, FMOD_VECTOR * orientation)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Channel_Set3DConeOrientation(@NativeType("FMOD_CHANNEL *") long channel, @NativeType("FMOD_VECTOR *") FMOD_VECTOR orientation) {
        return $.Channel_Set3DConeOrientation(channel, orientation.address());
    }

    // --- [ FMOD_Channel_Get3DConeOrientation ] ---

    /** {@code FMOD_RESULT FMOD_Channel_Get3DConeOrientation(FMOD_CHANNEL * channel, FMOD_VECTOR * orientation)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Channel_Get3DConeOrientation(@NativeType("FMOD_CHANNEL *") long channel, @NativeType("FMOD_VECTOR *") FMOD_VECTOR orientation) {
        return $.Channel_Get3DConeOrientation(channel, orientation.address());
    }

    // --- [ FMOD_Channel_Set3DCustomRolloff ] ---

    /** {@code FMOD_RESULT FMOD_Channel_Set3DCustomRolloff(FMOD_CHANNEL * channel, FMOD_VECTOR * points, int numpoints)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Channel_Set3DCustomRolloff(@NativeType("FMOD_CHANNEL *") long channel, @NativeType("FMOD_VECTOR *") FMOD_VECTOR.Buffer points) {
        return $.Channel_Set3DCustomRolloff(channel, points.address(), points.remaining());
    }

    // --- [ FMOD_Channel_Get3DCustomRolloff ] ---

    /** {@code FMOD_RESULT FMOD_Channel_Get3DCustomRolloff(FMOD_CHANNEL * channel, FMOD_VECTOR ** points, int * numpoints)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Channel_Get3DCustomRolloff(@NativeType("FMOD_CHANNEL *") long channel, @Nullable @NativeType("FMOD_VECTOR **") PointerBuffer points, @Nullable @NativeType("int *") IntBuffer numpoints) {
        if (CHECKS) {
            checkSafe(points, 1);
            checkSafe(numpoints, 1);
        }
        return $.Channel_Get3DCustomRolloff(channel, memAddressSafe(points), memAddressSafe(numpoints));
    }

    // --- [ FMOD_Channel_Set3DOcclusion ] ---

    /** {@code FMOD_RESULT FMOD_Channel_Set3DOcclusion(FMOD_CHANNEL * channel, float directocclusion, float reverbocclusion)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Channel_Set3DOcclusion(@NativeType("FMOD_CHANNEL *") long channel, float directocclusion, float reverbocclusion) {
        return $.Channel_Set3DOcclusion(channel, directocclusion, reverbocclusion);
    }

    // --- [ FMOD_Channel_Get3DOcclusion ] ---

    /** {@code FMOD_RESULT FMOD_Channel_Get3DOcclusion(FMOD_CHANNEL * channel, float * directocclusion, float * reverbocclusion)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Channel_Get3DOcclusion(@NativeType("FMOD_CHANNEL *") long channel, @Nullable @NativeType("float *") FloatBuffer directocclusion, @Nullable @NativeType("float *") FloatBuffer reverbocclusion) {
        if (CHECKS) {
            checkSafe(directocclusion, 1);
            checkSafe(reverbocclusion, 1);
        }
        return $.Channel_Get3DOcclusion(channel, memAddressSafe(directocclusion), memAddressSafe(reverbocclusion));
    }

    // --- [ FMOD_Channel_Set3DSpread ] ---

    /** {@code FMOD_RESULT FMOD_Channel_Set3DSpread(FMOD_CHANNEL * channel, float angle)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Channel_Set3DSpread(@NativeType("FMOD_CHANNEL *") long channel, float angle) {
        return $.Channel_Set3DSpread(channel, angle);
    }

    // --- [ FMOD_Channel_Get3DSpread ] ---

    /** {@code FMOD_RESULT FMOD_Channel_Get3DSpread(FMOD_CHANNEL * channel, float * angle)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Channel_Get3DSpread(@NativeType("FMOD_CHANNEL *") long channel, @NativeType("float *") FloatBuffer angle) {
        if (CHECKS) {
            check(angle, 1);
        }
        return $.Channel_Get3DSpread(channel, memAddress(angle));
    }

    // --- [ FMOD_Channel_Set3DLevel ] ---

    /** {@code FMOD_RESULT FMOD_Channel_Set3DLevel(FMOD_CHANNEL * channel, float level)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Channel_Set3DLevel(@NativeType("FMOD_CHANNEL *") long channel, float level) {
        return $.Channel_Set3DLevel(channel, level);
    }

    // --- [ FMOD_Channel_Get3DLevel ] ---

    /** {@code FMOD_RESULT FMOD_Channel_Get3DLevel(FMOD_CHANNEL * channel, float * level)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Channel_Get3DLevel(@NativeType("FMOD_CHANNEL *") long channel, @NativeType("float *") FloatBuffer level) {
        if (CHECKS) {
            check(level, 1);
        }
        return $.Channel_Get3DLevel(channel, memAddress(level));
    }

    // --- [ FMOD_Channel_Set3DDopplerLevel ] ---

    /** {@code FMOD_RESULT FMOD_Channel_Set3DDopplerLevel(FMOD_CHANNEL * channel, float level)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Channel_Set3DDopplerLevel(@NativeType("FMOD_CHANNEL *") long channel, float level) {
        return $.Channel_Set3DDopplerLevel(channel, level);
    }

    // --- [ FMOD_Channel_Get3DDopplerLevel ] ---

    /** {@code FMOD_RESULT FMOD_Channel_Get3DDopplerLevel(FMOD_CHANNEL * channel, float * level)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Channel_Get3DDopplerLevel(@NativeType("FMOD_CHANNEL *") long channel, @NativeType("float *") FloatBuffer level) {
        if (CHECKS) {
            check(level, 1);
        }
        return $.Channel_Get3DDopplerLevel(channel, memAddress(level));
    }

    // --- [ FMOD_Channel_Set3DDistanceFilter ] ---

    /** {@code FMOD_RESULT FMOD_Channel_Set3DDistanceFilter(FMOD_CHANNEL * channel, FMOD_BOOL custom, float customLevel, float centerFreq)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Channel_Set3DDistanceFilter(@NativeType("FMOD_CHANNEL *") long channel, @NativeType("FMOD_BOOL") int custom, float customLevel, float centerFreq) {
        return $.Channel_Set3DDistanceFilter(channel, custom, customLevel, centerFreq);
    }

    // --- [ FMOD_Channel_Get3DDistanceFilter ] ---

    /** {@code FMOD_RESULT FMOD_Channel_Get3DDistanceFilter(FMOD_CHANNEL * channel, FMOD_BOOL * custom, float * customLevel, float * centerFreq)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Channel_Get3DDistanceFilter(@NativeType("FMOD_CHANNEL *") long channel, @Nullable @NativeType("FMOD_BOOL *") IntBuffer custom, @Nullable @NativeType("float *") FloatBuffer customLevel, @Nullable @NativeType("float *") FloatBuffer centerFreq) {
        if (CHECKS) {
            checkSafe(custom, 1);
            checkSafe(customLevel, 1);
            checkSafe(centerFreq, 1);
        }
        return $.Channel_Get3DDistanceFilter(channel, memAddressSafe(custom), memAddressSafe(customLevel), memAddressSafe(centerFreq));
    }

    // --- [ FMOD_Channel_SetUserData ] ---

    /** {@code FMOD_RESULT FMOD_Channel_SetUserData(FMOD_CHANNEL * channel, void * userdata)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Channel_SetUserData(@NativeType("FMOD_CHANNEL *") long channel, @NativeType("void *") long userdata) {
        return $.Channel_SetUserData(channel, userdata);
    }

    // --- [ FMOD_Channel_GetUserData ] ---

    /** {@code FMOD_RESULT FMOD_Channel_GetUserData(FMOD_CHANNEL * channel, void ** userdata)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Channel_GetUserData(@NativeType("FMOD_CHANNEL *") long channel, @NativeType("void **") PointerBuffer userdata) {
        if (CHECKS) {
            check(userdata, 1);
        }
        return $.Channel_GetUserData(channel, memAddress(userdata));
    }

    // --- [ FMOD_Channel_SetFrequency ] ---

    /** {@code FMOD_RESULT FMOD_Channel_SetFrequency(FMOD_CHANNEL * channel, float frequency)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Channel_SetFrequency(@NativeType("FMOD_CHANNEL *") long channel, float frequency) {
        return $.Channel_SetFrequency(channel, frequency);
    }

    // --- [ FMOD_Channel_GetFrequency ] ---

    /** {@code FMOD_RESULT FMOD_Channel_GetFrequency(FMOD_CHANNEL * channel, float * frequency)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Channel_GetFrequency(@NativeType("FMOD_CHANNEL *") long channel, @NativeType("float *") FloatBuffer frequency) {
        if (CHECKS) {
            check(frequency, 1);
        }
        return $.Channel_GetFrequency(channel, memAddress(frequency));
    }

    // --- [ FMOD_Channel_SetPriority ] ---

    /** {@code FMOD_RESULT FMOD_Channel_SetPriority(FMOD_CHANNEL * channel, int priority)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Channel_SetPriority(@NativeType("FMOD_CHANNEL *") long channel, int priority) {
        return $.Channel_SetPriority(channel, priority);
    }

    // --- [ FMOD_Channel_GetPriority ] ---

    /** {@code FMOD_RESULT FMOD_Channel_GetPriority(FMOD_CHANNEL * channel, int * priority)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Channel_GetPriority(@NativeType("FMOD_CHANNEL *") long channel, @NativeType("int *") IntBuffer priority) {
        if (CHECKS) {
            check(priority, 1);
        }
        return $.Channel_GetPriority(channel, memAddress(priority));
    }

    // --- [ FMOD_Channel_SetPosition ] ---

    /** {@code FMOD_RESULT FMOD_Channel_SetPosition(FMOD_CHANNEL * channel, unsigned int position, FMOD_TIMEUNIT postype)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Channel_SetPosition(@NativeType("FMOD_CHANNEL *") long channel, @NativeType("unsigned int") int position, @NativeType("FMOD_TIMEUNIT") int postype) {
        return $.Channel_SetPosition(channel, position, postype);
    }

    // --- [ FMOD_Channel_GetPosition ] ---

    /** {@code FMOD_RESULT FMOD_Channel_GetPosition(FMOD_CHANNEL * channel, unsigned int * position, FMOD_TIMEUNIT postype)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Channel_GetPosition(@NativeType("FMOD_CHANNEL *") long channel, @NativeType("unsigned int *") IntBuffer position, @NativeType("FMOD_TIMEUNIT") int postype) {
        if (CHECKS) {
            check(position, 1);
        }
        return $.Channel_GetPosition(channel, memAddress(position), postype);
    }

    // --- [ FMOD_Channel_SetChannelGroup ] ---

    /** {@code FMOD_RESULT FMOD_Channel_SetChannelGroup(FMOD_CHANNEL * channel, FMOD_CHANNELGROUP * channelgroup)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Channel_SetChannelGroup(@NativeType("FMOD_CHANNEL *") long channel, @NativeType("FMOD_CHANNELGROUP *") long channelgroup) {
        return $.Channel_SetChannelGroup(channel, channelgroup);
    }

    // --- [ FMOD_Channel_GetChannelGroup ] ---

    /** {@code FMOD_RESULT FMOD_Channel_GetChannelGroup(FMOD_CHANNEL * channel, FMOD_CHANNELGROUP ** channelgroup)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Channel_GetChannelGroup(@NativeType("FMOD_CHANNEL *") long channel, @NativeType("FMOD_CHANNELGROUP **") PointerBuffer channelgroup) {
        if (CHECKS) {
            check(channelgroup, 1);
        }
        return $.Channel_GetChannelGroup(channel, memAddress(channelgroup));
    }

    // --- [ FMOD_Channel_SetLoopCount ] ---

    /** {@code FMOD_RESULT FMOD_Channel_SetLoopCount(FMOD_CHANNEL * channel, int loopcount)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Channel_SetLoopCount(@NativeType("FMOD_CHANNEL *") long channel, int loopcount) {
        return $.Channel_SetLoopCount(channel, loopcount);
    }

    // --- [ FMOD_Channel_GetLoopCount ] ---

    /** {@code FMOD_RESULT FMOD_Channel_GetLoopCount(FMOD_CHANNEL * channel, int * loopcount)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Channel_GetLoopCount(@NativeType("FMOD_CHANNEL *") long channel, @NativeType("int *") IntBuffer loopcount) {
        if (CHECKS) {
            check(loopcount, 1);
        }
        return $.Channel_GetLoopCount(channel, memAddress(loopcount));
    }

    // --- [ FMOD_Channel_SetLoopPoints ] ---

    /** {@code FMOD_RESULT FMOD_Channel_SetLoopPoints(FMOD_CHANNEL * channel, unsigned int loopstart, FMOD_TIMEUNIT loopstarttype, unsigned int loopend, FMOD_TIMEUNIT loopendtype)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Channel_SetLoopPoints(@NativeType("FMOD_CHANNEL *") long channel, @NativeType("unsigned int") int loopstart, @NativeType("FMOD_TIMEUNIT") int loopstarttype, @NativeType("unsigned int") int loopend, @NativeType("FMOD_TIMEUNIT") int loopendtype) {
        return $.Channel_SetLoopPoints(channel, loopstart, loopstarttype, loopend, loopendtype);
    }

    // --- [ FMOD_Channel_GetLoopPoints ] ---

    /** {@code FMOD_RESULT FMOD_Channel_GetLoopPoints(FMOD_CHANNEL * channel, unsigned int * loopstart, FMOD_TIMEUNIT loopstarttype, unsigned int * loopend, FMOD_TIMEUNIT loopendtype)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Channel_GetLoopPoints(@NativeType("FMOD_CHANNEL *") long channel, @Nullable @NativeType("unsigned int *") IntBuffer loopstart, @NativeType("FMOD_TIMEUNIT") int loopstarttype, @Nullable @NativeType("unsigned int *") IntBuffer loopend, @NativeType("FMOD_TIMEUNIT") int loopendtype) {
        if (CHECKS) {
            checkSafe(loopstart, 1);
            checkSafe(loopend, 1);
        }
        return $.Channel_GetLoopPoints(channel, memAddressSafe(loopstart), loopstarttype, memAddressSafe(loopend), loopendtype);
    }

    // --- [ FMOD_Channel_IsVirtual ] ---

    /** {@code FMOD_RESULT FMOD_Channel_IsVirtual(FMOD_CHANNEL * channel, FMOD_BOOL * isvirtual)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Channel_IsVirtual(@NativeType("FMOD_CHANNEL *") long channel, @NativeType("FMOD_BOOL *") IntBuffer isvirtual) {
        if (CHECKS) {
            check(isvirtual, 1);
        }
        return $.Channel_IsVirtual(channel, memAddress(isvirtual));
    }

    // --- [ FMOD_Channel_GetCurrentSound ] ---

    /** {@code FMOD_RESULT FMOD_Channel_GetCurrentSound(FMOD_CHANNEL * channel, FMOD_SOUND ** sound)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Channel_GetCurrentSound(@NativeType("FMOD_CHANNEL *") long channel, @NativeType("FMOD_SOUND **") PointerBuffer sound) {
        if (CHECKS) {
            check(sound, 1);
        }
        return $.Channel_GetCurrentSound(channel, memAddress(sound));
    }

    // --- [ FMOD_Channel_GetIndex ] ---

    /** {@code FMOD_RESULT FMOD_Channel_GetIndex(FMOD_CHANNEL * channel, int * index)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Channel_GetIndex(@NativeType("FMOD_CHANNEL *") long channel, @NativeType("int *") IntBuffer index) {
        if (CHECKS) {
            check(index, 1);
        }
        return $.Channel_GetIndex(channel, memAddress(index));
    }

    // --- [ FMOD_ChannelGroup_GetSystemObject ] ---

    /** {@code FMOD_RESULT FMOD_ChannelGroup_GetSystemObject(FMOD_CHANNELGROUP * channelgroup, FMOD_SYSTEM ** system)} */
    public static @NativeType("FMOD_RESULT") int FMOD_ChannelGroup_GetSystemObject(@NativeType("FMOD_CHANNELGROUP *") long channelgroup, @NativeType("FMOD_SYSTEM **") PointerBuffer system) {
        if (CHECKS) {
            check(system, 1);
        }
        return $.ChannelGroup_GetSystemObject(channelgroup, memAddress(system));
    }

    // --- [ FMOD_ChannelGroup_Stop ] ---

    /** {@code FMOD_RESULT FMOD_ChannelGroup_Stop(FMOD_CHANNELGROUP * channelgroup)} */
    public static @NativeType("FMOD_RESULT") int FMOD_ChannelGroup_Stop(@NativeType("FMOD_CHANNELGROUP *") long channelgroup) {
        return $.ChannelGroup_Stop(channelgroup);
    }

    // --- [ FMOD_ChannelGroup_SetPaused ] ---

    /** {@code FMOD_RESULT FMOD_ChannelGroup_SetPaused(FMOD_CHANNELGROUP * channelgroup, FMOD_BOOL paused)} */
    public static @NativeType("FMOD_RESULT") int FMOD_ChannelGroup_SetPaused(@NativeType("FMOD_CHANNELGROUP *") long channelgroup, @NativeType("FMOD_BOOL") int paused) {
        return $.ChannelGroup_SetPaused(channelgroup, paused);
    }

    // --- [ FMOD_ChannelGroup_GetPaused ] ---

    /** {@code FMOD_RESULT FMOD_ChannelGroup_GetPaused(FMOD_CHANNELGROUP * channelgroup, FMOD_BOOL * paused)} */
    public static @NativeType("FMOD_RESULT") int FMOD_ChannelGroup_GetPaused(@NativeType("FMOD_CHANNELGROUP *") long channelgroup, @NativeType("FMOD_BOOL *") IntBuffer paused) {
        if (CHECKS) {
            check(paused, 1);
        }
        return $.ChannelGroup_GetPaused(channelgroup, memAddress(paused));
    }

    // --- [ FMOD_ChannelGroup_SetVolume ] ---

    /** {@code FMOD_RESULT FMOD_ChannelGroup_SetVolume(FMOD_CHANNELGROUP * channelgroup, float volume)} */
    public static @NativeType("FMOD_RESULT") int FMOD_ChannelGroup_SetVolume(@NativeType("FMOD_CHANNELGROUP *") long channelgroup, float volume) {
        return $.ChannelGroup_SetVolume(channelgroup, volume);
    }

    // --- [ FMOD_ChannelGroup_GetVolume ] ---

    /** {@code FMOD_RESULT FMOD_ChannelGroup_GetVolume(FMOD_CHANNELGROUP * channelgroup, float * volume)} */
    public static @NativeType("FMOD_RESULT") int FMOD_ChannelGroup_GetVolume(@NativeType("FMOD_CHANNELGROUP *") long channelgroup, @NativeType("float *") FloatBuffer volume) {
        if (CHECKS) {
            check(volume, 1);
        }
        return $.ChannelGroup_GetVolume(channelgroup, memAddress(volume));
    }

    // --- [ FMOD_ChannelGroup_SetVolumeRamp ] ---

    /** {@code FMOD_RESULT FMOD_ChannelGroup_SetVolumeRamp(FMOD_CHANNELGROUP * channelgroup, FMOD_BOOL ramp)} */
    public static @NativeType("FMOD_RESULT") int FMOD_ChannelGroup_SetVolumeRamp(@NativeType("FMOD_CHANNELGROUP *") long channelgroup, @NativeType("FMOD_BOOL") int ramp) {
        return $.ChannelGroup_SetVolumeRamp(channelgroup, ramp);
    }

    // --- [ FMOD_ChannelGroup_GetVolumeRamp ] ---

    /** {@code FMOD_RESULT FMOD_ChannelGroup_GetVolumeRamp(FMOD_CHANNELGROUP * channelgroup, FMOD_BOOL * ramp)} */
    public static @NativeType("FMOD_RESULT") int FMOD_ChannelGroup_GetVolumeRamp(@NativeType("FMOD_CHANNELGROUP *") long channelgroup, @NativeType("FMOD_BOOL *") IntBuffer ramp) {
        if (CHECKS) {
            check(ramp, 1);
        }
        return $.ChannelGroup_GetVolumeRamp(channelgroup, memAddress(ramp));
    }

    // --- [ FMOD_ChannelGroup_GetAudibility ] ---

    /** {@code FMOD_RESULT FMOD_ChannelGroup_GetAudibility(FMOD_CHANNELGROUP * channelgroup, float * audibility)} */
    public static @NativeType("FMOD_RESULT") int FMOD_ChannelGroup_GetAudibility(@NativeType("FMOD_CHANNELGROUP *") long channelgroup, @NativeType("float *") FloatBuffer audibility) {
        if (CHECKS) {
            check(audibility, 1);
        }
        return $.ChannelGroup_GetAudibility(channelgroup, memAddress(audibility));
    }

    // --- [ FMOD_ChannelGroup_SetPitch ] ---

    /** {@code FMOD_RESULT FMOD_ChannelGroup_SetPitch(FMOD_CHANNELGROUP * channelgroup, float pitch)} */
    public static @NativeType("FMOD_RESULT") int FMOD_ChannelGroup_SetPitch(@NativeType("FMOD_CHANNELGROUP *") long channelgroup, float pitch) {
        return $.ChannelGroup_SetPitch(channelgroup, pitch);
    }

    // --- [ FMOD_ChannelGroup_GetPitch ] ---

    /** {@code FMOD_RESULT FMOD_ChannelGroup_GetPitch(FMOD_CHANNELGROUP * channelgroup, float * pitch)} */
    public static @NativeType("FMOD_RESULT") int FMOD_ChannelGroup_GetPitch(@NativeType("FMOD_CHANNELGROUP *") long channelgroup, @NativeType("float *") FloatBuffer pitch) {
        if (CHECKS) {
            check(pitch, 1);
        }
        return $.ChannelGroup_GetPitch(channelgroup, memAddress(pitch));
    }

    // --- [ FMOD_ChannelGroup_SetMute ] ---

    /** {@code FMOD_RESULT FMOD_ChannelGroup_SetMute(FMOD_CHANNELGROUP * channelgroup, FMOD_BOOL mute)} */
    public static @NativeType("FMOD_RESULT") int FMOD_ChannelGroup_SetMute(@NativeType("FMOD_CHANNELGROUP *") long channelgroup, @NativeType("FMOD_BOOL") int mute) {
        return $.ChannelGroup_SetMute(channelgroup, mute);
    }

    // --- [ FMOD_ChannelGroup_GetMute ] ---

    /** {@code FMOD_RESULT FMOD_ChannelGroup_GetMute(FMOD_CHANNELGROUP * channelgroup, FMOD_BOOL * mute)} */
    public static @NativeType("FMOD_RESULT") int FMOD_ChannelGroup_GetMute(@NativeType("FMOD_CHANNELGROUP *") long channelgroup, @NativeType("FMOD_BOOL *") IntBuffer mute) {
        if (CHECKS) {
            check(mute, 1);
        }
        return $.ChannelGroup_GetMute(channelgroup, memAddress(mute));
    }

    // --- [ FMOD_ChannelGroup_SetReverbProperties ] ---

    /** {@code FMOD_RESULT FMOD_ChannelGroup_SetReverbProperties(FMOD_CHANNELGROUP * channelgroup, int instance, float wet)} */
    public static @NativeType("FMOD_RESULT") int FMOD_ChannelGroup_SetReverbProperties(@NativeType("FMOD_CHANNELGROUP *") long channelgroup, int instance, float wet) {
        return $.ChannelGroup_SetReverbProperties(channelgroup, instance, wet);
    }

    // --- [ FMOD_ChannelGroup_GetReverbProperties ] ---

    /** {@code FMOD_RESULT FMOD_ChannelGroup_GetReverbProperties(FMOD_CHANNELGROUP * channelgroup, int instance, float * wet)} */
    public static @NativeType("FMOD_RESULT") int FMOD_ChannelGroup_GetReverbProperties(@NativeType("FMOD_CHANNELGROUP *") long channelgroup, int instance, @NativeType("float *") FloatBuffer wet) {
        if (CHECKS) {
            check(wet, 1);
        }
        return $.ChannelGroup_GetReverbProperties(channelgroup, instance, memAddress(wet));
    }

    // --- [ FMOD_ChannelGroup_SetLowPassGain ] ---

    /** {@code FMOD_RESULT FMOD_ChannelGroup_SetLowPassGain(FMOD_CHANNELGROUP * channelgroup, float gain)} */
    public static @NativeType("FMOD_RESULT") int FMOD_ChannelGroup_SetLowPassGain(@NativeType("FMOD_CHANNELGROUP *") long channelgroup, float gain) {
        return $.ChannelGroup_SetLowPassGain(channelgroup, gain);
    }

    // --- [ FMOD_ChannelGroup_GetLowPassGain ] ---

    /** {@code FMOD_RESULT FMOD_ChannelGroup_GetLowPassGain(FMOD_CHANNELGROUP * channelgroup, float * gain)} */
    public static @NativeType("FMOD_RESULT") int FMOD_ChannelGroup_GetLowPassGain(@NativeType("FMOD_CHANNELGROUP *") long channelgroup, @NativeType("float *") FloatBuffer gain) {
        if (CHECKS) {
            check(gain, 1);
        }
        return $.ChannelGroup_GetLowPassGain(channelgroup, memAddress(gain));
    }

    // --- [ FMOD_ChannelGroup_SetMode ] ---

    /** {@code FMOD_RESULT FMOD_ChannelGroup_SetMode(FMOD_CHANNELGROUP * channelgroup, FMOD_MODE mode)} */
    public static @NativeType("FMOD_RESULT") int FMOD_ChannelGroup_SetMode(@NativeType("FMOD_CHANNELGROUP *") long channelgroup, @NativeType("FMOD_MODE") int mode) {
        return $.ChannelGroup_SetMode(channelgroup, mode);
    }

    // --- [ FMOD_ChannelGroup_GetMode ] ---

    /** {@code FMOD_RESULT FMOD_ChannelGroup_GetMode(FMOD_CHANNELGROUP * channelgroup, FMOD_MODE * mode)} */
    public static @NativeType("FMOD_RESULT") int FMOD_ChannelGroup_GetMode(@NativeType("FMOD_CHANNELGROUP *") long channelgroup, @NativeType("FMOD_MODE *") IntBuffer mode) {
        if (CHECKS) {
            check(mode, 1);
        }
        return $.ChannelGroup_GetMode(channelgroup, memAddress(mode));
    }

    // --- [ FMOD_ChannelGroup_SetCallback ] ---

    /** {@code FMOD_RESULT FMOD_ChannelGroup_SetCallback(FMOD_CHANNELGROUP * channelgroup, FMOD_CHANNELCONTROL_CALLBACK callback)} */
    public static @NativeType("FMOD_RESULT") int FMOD_ChannelGroup_SetCallback(@NativeType("FMOD_CHANNELGROUP *") long channelgroup, @Nullable FMOD_CHANNELCONTROL_CALLBACK callback) {
        return $.ChannelGroup_SetCallback(channelgroup, memAddressSafe(callback));
    }

    // --- [ FMOD_ChannelGroup_IsPlaying ] ---

    /** {@code FMOD_RESULT FMOD_ChannelGroup_IsPlaying(FMOD_CHANNELGROUP * channelgroup, FMOD_BOOL * isplaying)} */
    public static @NativeType("FMOD_RESULT") int FMOD_ChannelGroup_IsPlaying(@NativeType("FMOD_CHANNELGROUP *") long channelgroup, @NativeType("FMOD_BOOL *") IntBuffer isplaying) {
        if (CHECKS) {
            check(isplaying, 1);
        }
        return $.ChannelGroup_IsPlaying(channelgroup, memAddress(isplaying));
    }

    // --- [ FMOD_ChannelGroup_SetPan ] ---

    /** {@code FMOD_RESULT FMOD_ChannelGroup_SetPan(FMOD_CHANNELGROUP * channelgroup, float pan)} */
    public static @NativeType("FMOD_RESULT") int FMOD_ChannelGroup_SetPan(@NativeType("FMOD_CHANNELGROUP *") long channelgroup, float pan) {
        return $.ChannelGroup_SetPan(channelgroup, pan);
    }

    // --- [ FMOD_ChannelGroup_SetMixLevelsOutput ] ---

    /** {@code FMOD_RESULT FMOD_ChannelGroup_SetMixLevelsOutput(FMOD_CHANNELGROUP * channelgroup, float frontleft, float frontright, float center, float lfe, float surroundleft, float surroundright, float backleft, float backright)} */
    public static @NativeType("FMOD_RESULT") int FMOD_ChannelGroup_SetMixLevelsOutput(@NativeType("FMOD_CHANNELGROUP *") long channelgroup, float frontleft, float frontright, float center, float lfe, float surroundleft, float surroundright, float backleft, float backright) {
        return $.ChannelGroup_SetMixLevelsOutput(channelgroup, frontleft, frontright, center, lfe, surroundleft, surroundright, backleft, backright);
    }

    // --- [ FMOD_ChannelGroup_SetMixLevelsInput ] ---

    /** {@code FMOD_RESULT FMOD_ChannelGroup_SetMixLevelsInput(FMOD_CHANNELGROUP * channelgroup, float * levels, int numlevels)} */
    public static @NativeType("FMOD_RESULT") int FMOD_ChannelGroup_SetMixLevelsInput(@NativeType("FMOD_CHANNELGROUP *") long channelgroup, @NativeType("float *") FloatBuffer levels) {
        return $.ChannelGroup_SetMixLevelsInput(channelgroup, memAddress(levels), levels.remaining());
    }

    // --- [ FMOD_ChannelGroup_SetMixMatrix ] ---

    /** {@code FMOD_RESULT FMOD_ChannelGroup_SetMixMatrix(FMOD_CHANNELGROUP * channelgroup, float * matrix, int outchannels, int inchannels, int inchannel_hop)} */
    public static @NativeType("FMOD_RESULT") int FMOD_ChannelGroup_SetMixMatrix(@NativeType("FMOD_CHANNELGROUP *") long channelgroup, @Nullable @NativeType("float *") FloatBuffer matrix, int outchannels, int inchannels, int inchannel_hop) {
        if (CHECKS) {
            checkSafe(matrix, outchannels * (inchannel_hop == 0 ? inchannels : inchannel_hop));
        }
        return $.ChannelGroup_SetMixMatrix(channelgroup, memAddressSafe(matrix), outchannels, inchannels, inchannel_hop);
    }

    // --- [ FMOD_ChannelGroup_GetMixMatrix ] ---

    /** {@code FMOD_RESULT FMOD_ChannelGroup_GetMixMatrix(FMOD_CHANNELGROUP * channelgroup, float * matrix, int * outchannels, int * inchannels, int inchannel_hop)} */
    public static @NativeType("FMOD_RESULT") int FMOD_ChannelGroup_GetMixMatrix(@NativeType("FMOD_CHANNELGROUP *") long channelgroup, @Nullable @NativeType("float *") FloatBuffer matrix, @Nullable @NativeType("int *") IntBuffer outchannels, @Nullable @NativeType("int *") IntBuffer inchannels, int inchannel_hop) {
        if (CHECKS) {
            checkSafe(outchannels, 1);
            checkSafe(inchannels, 1);
        }
        return $.ChannelGroup_GetMixMatrix(channelgroup, memAddressSafe(matrix), memAddressSafe(outchannels), memAddressSafe(inchannels), inchannel_hop);
    }

    // --- [ FMOD_ChannelGroup_GetDSPClock ] ---

    /** {@code FMOD_RESULT FMOD_ChannelGroup_GetDSPClock(FMOD_CHANNELGROUP * channelgroup, unsigned long long * dspclock, unsigned long long * parentclock)} */
    public static @NativeType("FMOD_RESULT") int FMOD_ChannelGroup_GetDSPClock(@NativeType("FMOD_CHANNELGROUP *") long channelgroup, @Nullable @NativeType("unsigned long long *") LongBuffer dspclock, @Nullable @NativeType("unsigned long long *") LongBuffer parentclock) {
        if (CHECKS) {
            checkSafe(dspclock, 1);
            checkSafe(parentclock, 1);
        }
        return $.ChannelGroup_GetDSPClock(channelgroup, memAddressSafe(dspclock), memAddressSafe(parentclock));
    }

    // --- [ FMOD_ChannelGroup_SetDelay ] ---

    /** {@code FMOD_RESULT FMOD_ChannelGroup_SetDelay(FMOD_CHANNELGROUP * channelgroup, unsigned long long dspclock_start, unsigned long long dspclock_end, FMOD_BOOL stopchannels)} */
    public static @NativeType("FMOD_RESULT") int FMOD_ChannelGroup_SetDelay(@NativeType("FMOD_CHANNELGROUP *") long channelgroup, @NativeType("unsigned long long") long dspclock_start, @NativeType("unsigned long long") long dspclock_end, @NativeType("FMOD_BOOL") int stopchannels) {
        return $.ChannelGroup_SetDelay(channelgroup, dspclock_start, dspclock_end, stopchannels);
    }

    // --- [ FMOD_ChannelGroup_GetDelay ] ---

    /** {@code FMOD_RESULT FMOD_ChannelGroup_GetDelay(FMOD_CHANNELGROUP * channelgroup, unsigned long long * dspclock_start, unsigned long long * dspclock_end, FMOD_BOOL * stopchannels)} */
    public static @NativeType("FMOD_RESULT") int FMOD_ChannelGroup_GetDelay(@NativeType("FMOD_CHANNELGROUP *") long channelgroup, @Nullable @NativeType("unsigned long long *") LongBuffer dspclock_start, @Nullable @NativeType("unsigned long long *") LongBuffer dspclock_end, @Nullable @NativeType("FMOD_BOOL *") IntBuffer stopchannels) {
        if (CHECKS) {
            checkSafe(dspclock_start, 1);
            checkSafe(dspclock_end, 1);
            checkSafe(stopchannels, 1);
        }
        return $.ChannelGroup_GetDelay(channelgroup, memAddressSafe(dspclock_start), memAddressSafe(dspclock_end), memAddressSafe(stopchannels));
    }

    // --- [ FMOD_ChannelGroup_AddFadePoint ] ---

    /** {@code FMOD_RESULT FMOD_ChannelGroup_AddFadePoint(FMOD_CHANNELGROUP * channelgroup, unsigned long long dspclock, float volume)} */
    public static @NativeType("FMOD_RESULT") int FMOD_ChannelGroup_AddFadePoint(@NativeType("FMOD_CHANNELGROUP *") long channelgroup, @NativeType("unsigned long long") long dspclock, float volume) {
        return $.ChannelGroup_AddFadePoint(channelgroup, dspclock, volume);
    }

    // --- [ FMOD_ChannelGroup_SetFadePointRamp ] ---

    /** {@code FMOD_RESULT FMOD_ChannelGroup_SetFadePointRamp(FMOD_CHANNELGROUP * channelgroup, unsigned long long dspclock, float volume)} */
    public static @NativeType("FMOD_RESULT") int FMOD_ChannelGroup_SetFadePointRamp(@NativeType("FMOD_CHANNELGROUP *") long channelgroup, @NativeType("unsigned long long") long dspclock, float volume) {
        return $.ChannelGroup_SetFadePointRamp(channelgroup, dspclock, volume);
    }

    // --- [ FMOD_ChannelGroup_RemoveFadePoints ] ---

    /** {@code FMOD_RESULT FMOD_ChannelGroup_RemoveFadePoints(FMOD_CHANNELGROUP * channelgroup, unsigned long long dspclock_start, unsigned long long dspclock_end)} */
    public static @NativeType("FMOD_RESULT") int FMOD_ChannelGroup_RemoveFadePoints(@NativeType("FMOD_CHANNELGROUP *") long channelgroup, @NativeType("unsigned long long") long dspclock_start, @NativeType("unsigned long long") long dspclock_end) {
        return $.ChannelGroup_RemoveFadePoints(channelgroup, dspclock_start, dspclock_end);
    }

    // --- [ FMOD_ChannelGroup_GetFadePoints ] ---

    /** {@code FMOD_RESULT FMOD_ChannelGroup_GetFadePoints(FMOD_CHANNELGROUP * channelgroup, unsigned int * numpoints, unsigned long long * point_dspclock, float * point_volume)} */
    public static @NativeType("FMOD_RESULT") int FMOD_ChannelGroup_GetFadePoints(@NativeType("FMOD_CHANNELGROUP *") long channelgroup, @NativeType("unsigned int *") IntBuffer numpoints, @Nullable @NativeType("unsigned long long *") LongBuffer point_dspclock, @Nullable @NativeType("float *") FloatBuffer point_volume) {
        if (CHECKS) {
            check(numpoints, 1);
            checkSafe(point_dspclock, 1);
            checkSafe(point_volume, 1);
        }
        return $.ChannelGroup_GetFadePoints(channelgroup, memAddress(numpoints), memAddressSafe(point_dspclock), memAddressSafe(point_volume));
    }

    // --- [ FMOD_ChannelGroup_GetDSP ] ---

    /** {@code FMOD_RESULT FMOD_ChannelGroup_GetDSP(FMOD_CHANNELGROUP * channelgroup, int index, FMOD_DSP ** dsp)} */
    public static @NativeType("FMOD_RESULT") int FMOD_ChannelGroup_GetDSP(@NativeType("FMOD_CHANNELGROUP *") long channelgroup, int index, @NativeType("FMOD_DSP **") PointerBuffer dsp) {
        if (CHECKS) {
            check(dsp, 1);
        }
        return $.ChannelGroup_GetDSP(channelgroup, index, memAddress(dsp));
    }

    // --- [ FMOD_ChannelGroup_AddDSP ] ---

    /** {@code FMOD_RESULT FMOD_ChannelGroup_AddDSP(FMOD_CHANNELGROUP * channelgroup, int index, FMOD_DSP * dsp)} */
    public static @NativeType("FMOD_RESULT") int FMOD_ChannelGroup_AddDSP(@NativeType("FMOD_CHANNELGROUP *") long channelgroup, int index, @NativeType("FMOD_DSP *") long dsp) {
        return $.ChannelGroup_AddDSP(channelgroup, index, dsp);
    }

    // --- [ FMOD_ChannelGroup_RemoveDSP ] ---

    /** {@code FMOD_RESULT FMOD_ChannelGroup_RemoveDSP(FMOD_CHANNELGROUP * channelgroup, FMOD_DSP * dsp)} */
    public static @NativeType("FMOD_RESULT") int FMOD_ChannelGroup_RemoveDSP(@NativeType("FMOD_CHANNELGROUP *") long channelgroup, @NativeType("FMOD_DSP *") long dsp) {
        return $.ChannelGroup_RemoveDSP(channelgroup, dsp);
    }

    // --- [ FMOD_ChannelGroup_GetNumDSPs ] ---

    /** {@code FMOD_RESULT FMOD_ChannelGroup_GetNumDSPs(FMOD_CHANNELGROUP * channelgroup, int * numdsps)} */
    public static @NativeType("FMOD_RESULT") int FMOD_ChannelGroup_GetNumDSPs(@NativeType("FMOD_CHANNELGROUP *") long channelgroup, @NativeType("int *") IntBuffer numdsps) {
        if (CHECKS) {
            check(numdsps, 1);
        }
        return $.ChannelGroup_GetNumDSPs(channelgroup, memAddress(numdsps));
    }

    // --- [ FMOD_ChannelGroup_SetDSPIndex ] ---

    /** {@code FMOD_RESULT FMOD_ChannelGroup_SetDSPIndex(FMOD_CHANNELGROUP * channelgroup, FMOD_DSP * dsp, int index)} */
    public static @NativeType("FMOD_RESULT") int FMOD_ChannelGroup_SetDSPIndex(@NativeType("FMOD_CHANNELGROUP *") long channelgroup, @NativeType("FMOD_DSP *") long dsp, int index) {
        return $.ChannelGroup_SetDSPIndex(channelgroup, dsp, index);
    }

    // --- [ FMOD_ChannelGroup_GetDSPIndex ] ---

    /** {@code FMOD_RESULT FMOD_ChannelGroup_GetDSPIndex(FMOD_CHANNELGROUP * channelgroup, FMOD_DSP * dsp, int * index)} */
    public static @NativeType("FMOD_RESULT") int FMOD_ChannelGroup_GetDSPIndex(@NativeType("FMOD_CHANNELGROUP *") long channelgroup, @NativeType("FMOD_DSP *") long dsp, @NativeType("int *") IntBuffer index) {
        if (CHECKS) {
            check(index, 1);
        }
        return $.ChannelGroup_GetDSPIndex(channelgroup, dsp, memAddress(index));
    }

    // --- [ FMOD_ChannelGroup_Set3DAttributes ] ---

    /** {@code FMOD_RESULT FMOD_ChannelGroup_Set3DAttributes(FMOD_CHANNELGROUP * channelgroup, FMOD_VECTOR const * pos, FMOD_VECTOR const * vel)} */
    public static @NativeType("FMOD_RESULT") int FMOD_ChannelGroup_Set3DAttributes(@NativeType("FMOD_CHANNELGROUP *") long channelgroup, @Nullable @NativeType("FMOD_VECTOR const *") FMOD_VECTOR pos, @Nullable @NativeType("FMOD_VECTOR const *") FMOD_VECTOR vel) {
        return $.ChannelGroup_Set3DAttributes(channelgroup, memAddressSafe(pos), memAddressSafe(vel));
    }

    // --- [ FMOD_ChannelGroup_Get3DAttributes ] ---

    /** {@code FMOD_RESULT FMOD_ChannelGroup_Get3DAttributes(FMOD_CHANNELGROUP * channelgroup, FMOD_VECTOR * pos, FMOD_VECTOR * vel)} */
    public static @NativeType("FMOD_RESULT") int FMOD_ChannelGroup_Get3DAttributes(@NativeType("FMOD_CHANNELGROUP *") long channelgroup, @Nullable @NativeType("FMOD_VECTOR *") FMOD_VECTOR pos, @Nullable @NativeType("FMOD_VECTOR *") FMOD_VECTOR vel) {
        return $.ChannelGroup_Get3DAttributes(channelgroup, memAddressSafe(pos), memAddressSafe(vel));
    }

    // --- [ FMOD_ChannelGroup_Set3DMinMaxDistance ] ---

    /** {@code FMOD_RESULT FMOD_ChannelGroup_Set3DMinMaxDistance(FMOD_CHANNELGROUP * channelgroup, float mindistance, float maxdistance)} */
    public static @NativeType("FMOD_RESULT") int FMOD_ChannelGroup_Set3DMinMaxDistance(@NativeType("FMOD_CHANNELGROUP *") long channelgroup, float mindistance, float maxdistance) {
        return $.ChannelGroup_Set3DMinMaxDistance(channelgroup, mindistance, maxdistance);
    }

    // --- [ FMOD_ChannelGroup_Get3DMinMaxDistance ] ---

    /** {@code FMOD_RESULT FMOD_ChannelGroup_Get3DMinMaxDistance(FMOD_CHANNELGROUP * channelgroup, float * mindistance, float * maxdistance)} */
    public static @NativeType("FMOD_RESULT") int FMOD_ChannelGroup_Get3DMinMaxDistance(@NativeType("FMOD_CHANNELGROUP *") long channelgroup, @Nullable @NativeType("float *") FloatBuffer mindistance, @Nullable @NativeType("float *") FloatBuffer maxdistance) {
        if (CHECKS) {
            checkSafe(mindistance, 1);
            checkSafe(maxdistance, 1);
        }
        return $.ChannelGroup_Get3DMinMaxDistance(channelgroup, memAddressSafe(mindistance), memAddressSafe(maxdistance));
    }

    // --- [ FMOD_ChannelGroup_Set3DConeSettings ] ---

    /** {@code FMOD_RESULT FMOD_ChannelGroup_Set3DConeSettings(FMOD_CHANNELGROUP * channelgroup, float insideconeangle, float outsideconeangle, float outsidevolume)} */
    public static @NativeType("FMOD_RESULT") int FMOD_ChannelGroup_Set3DConeSettings(@NativeType("FMOD_CHANNELGROUP *") long channelgroup, float insideconeangle, float outsideconeangle, float outsidevolume) {
        return $.ChannelGroup_Set3DConeSettings(channelgroup, insideconeangle, outsideconeangle, outsidevolume);
    }

    // --- [ FMOD_ChannelGroup_Get3DConeSettings ] ---

    /** {@code FMOD_RESULT FMOD_ChannelGroup_Get3DConeSettings(FMOD_CHANNELGROUP * channelgroup, float * insideconeangle, float * outsideconeangle, float * outsidevolume)} */
    public static @NativeType("FMOD_RESULT") int FMOD_ChannelGroup_Get3DConeSettings(@NativeType("FMOD_CHANNELGROUP *") long channelgroup, @Nullable @NativeType("float *") FloatBuffer insideconeangle, @Nullable @NativeType("float *") FloatBuffer outsideconeangle, @Nullable @NativeType("float *") FloatBuffer outsidevolume) {
        if (CHECKS) {
            checkSafe(insideconeangle, 1);
            checkSafe(outsideconeangle, 1);
            checkSafe(outsidevolume, 1);
        }
        return $.ChannelGroup_Get3DConeSettings(channelgroup, memAddressSafe(insideconeangle), memAddressSafe(outsideconeangle), memAddressSafe(outsidevolume));
    }

    // --- [ FMOD_ChannelGroup_Set3DConeOrientation ] ---

    /** {@code FMOD_RESULT FMOD_ChannelGroup_Set3DConeOrientation(FMOD_CHANNELGROUP * channelgroup, FMOD_VECTOR * orientation)} */
    public static @NativeType("FMOD_RESULT") int FMOD_ChannelGroup_Set3DConeOrientation(@NativeType("FMOD_CHANNELGROUP *") long channelgroup, @NativeType("FMOD_VECTOR *") FMOD_VECTOR orientation) {
        return $.ChannelGroup_Set3DConeOrientation(channelgroup, orientation.address());
    }

    // --- [ FMOD_ChannelGroup_Get3DConeOrientation ] ---

    /** {@code FMOD_RESULT FMOD_ChannelGroup_Get3DConeOrientation(FMOD_CHANNELGROUP * channelgroup, FMOD_VECTOR * orientation)} */
    public static @NativeType("FMOD_RESULT") int FMOD_ChannelGroup_Get3DConeOrientation(@NativeType("FMOD_CHANNELGROUP *") long channelgroup, @NativeType("FMOD_VECTOR *") FMOD_VECTOR orientation) {
        return $.ChannelGroup_Get3DConeOrientation(channelgroup, orientation.address());
    }

    // --- [ FMOD_ChannelGroup_Set3DCustomRolloff ] ---

    /** {@code FMOD_RESULT FMOD_ChannelGroup_Set3DCustomRolloff(FMOD_CHANNELGROUP * channelgroup, FMOD_VECTOR * points, int numpoints)} */
    public static @NativeType("FMOD_RESULT") int FMOD_ChannelGroup_Set3DCustomRolloff(@NativeType("FMOD_CHANNELGROUP *") long channelgroup, @NativeType("FMOD_VECTOR *") FMOD_VECTOR.Buffer points) {
        return $.ChannelGroup_Set3DCustomRolloff(channelgroup, points.address(), points.remaining());
    }

    // --- [ FMOD_ChannelGroup_Get3DCustomRolloff ] ---

    /** {@code FMOD_RESULT FMOD_ChannelGroup_Get3DCustomRolloff(FMOD_CHANNELGROUP * channelgroup, FMOD_VECTOR ** points, int * numpoints)} */
    public static @NativeType("FMOD_RESULT") int FMOD_ChannelGroup_Get3DCustomRolloff(@NativeType("FMOD_CHANNELGROUP *") long channelgroup, @Nullable @NativeType("FMOD_VECTOR **") PointerBuffer points, @Nullable @NativeType("int *") IntBuffer numpoints) {
        if (CHECKS) {
            checkSafe(points, 1);
            checkSafe(numpoints, 1);
        }
        return $.ChannelGroup_Get3DCustomRolloff(channelgroup, memAddressSafe(points), memAddressSafe(numpoints));
    }

    // --- [ FMOD_ChannelGroup_Set3DOcclusion ] ---

    /** {@code FMOD_RESULT FMOD_ChannelGroup_Set3DOcclusion(FMOD_CHANNELGROUP * channelgroup, float directocclusion, float reverbocclusion)} */
    public static @NativeType("FMOD_RESULT") int FMOD_ChannelGroup_Set3DOcclusion(@NativeType("FMOD_CHANNELGROUP *") long channelgroup, float directocclusion, float reverbocclusion) {
        return $.ChannelGroup_Set3DOcclusion(channelgroup, directocclusion, reverbocclusion);
    }

    // --- [ FMOD_ChannelGroup_Get3DOcclusion ] ---

    /** {@code FMOD_RESULT FMOD_ChannelGroup_Get3DOcclusion(FMOD_CHANNELGROUP * channelgroup, float * directocclusion, float * reverbocclusion)} */
    public static @NativeType("FMOD_RESULT") int FMOD_ChannelGroup_Get3DOcclusion(@NativeType("FMOD_CHANNELGROUP *") long channelgroup, @Nullable @NativeType("float *") FloatBuffer directocclusion, @Nullable @NativeType("float *") FloatBuffer reverbocclusion) {
        if (CHECKS) {
            checkSafe(directocclusion, 1);
            checkSafe(reverbocclusion, 1);
        }
        return $.ChannelGroup_Get3DOcclusion(channelgroup, memAddressSafe(directocclusion), memAddressSafe(reverbocclusion));
    }

    // --- [ FMOD_ChannelGroup_Set3DSpread ] ---

    /** {@code FMOD_RESULT FMOD_ChannelGroup_Set3DSpread(FMOD_CHANNELGROUP * channelgroup, float angle)} */
    public static @NativeType("FMOD_RESULT") int FMOD_ChannelGroup_Set3DSpread(@NativeType("FMOD_CHANNELGROUP *") long channelgroup, float angle) {
        return $.ChannelGroup_Set3DSpread(channelgroup, angle);
    }

    // --- [ FMOD_ChannelGroup_Get3DSpread ] ---

    /** {@code FMOD_RESULT FMOD_ChannelGroup_Get3DSpread(FMOD_CHANNELGROUP * channelgroup, float * angle)} */
    public static @NativeType("FMOD_RESULT") int FMOD_ChannelGroup_Get3DSpread(@NativeType("FMOD_CHANNELGROUP *") long channelgroup, @NativeType("float *") FloatBuffer angle) {
        if (CHECKS) {
            check(angle, 1);
        }
        return $.ChannelGroup_Get3DSpread(channelgroup, memAddress(angle));
    }

    // --- [ FMOD_ChannelGroup_Set3DLevel ] ---

    /** {@code FMOD_RESULT FMOD_ChannelGroup_Set3DLevel(FMOD_CHANNELGROUP * channelgroup, float level)} */
    public static @NativeType("FMOD_RESULT") int FMOD_ChannelGroup_Set3DLevel(@NativeType("FMOD_CHANNELGROUP *") long channelgroup, float level) {
        return $.ChannelGroup_Set3DLevel(channelgroup, level);
    }

    // --- [ FMOD_ChannelGroup_Get3DLevel ] ---

    /** {@code FMOD_RESULT FMOD_ChannelGroup_Get3DLevel(FMOD_CHANNELGROUP * channelgroup, float * level)} */
    public static @NativeType("FMOD_RESULT") int FMOD_ChannelGroup_Get3DLevel(@NativeType("FMOD_CHANNELGROUP *") long channelgroup, @NativeType("float *") FloatBuffer level) {
        if (CHECKS) {
            check(level, 1);
        }
        return $.ChannelGroup_Get3DLevel(channelgroup, memAddress(level));
    }

    // --- [ FMOD_ChannelGroup_Set3DDopplerLevel ] ---

    /** {@code FMOD_RESULT FMOD_ChannelGroup_Set3DDopplerLevel(FMOD_CHANNELGROUP * channelgroup, float level)} */
    public static @NativeType("FMOD_RESULT") int FMOD_ChannelGroup_Set3DDopplerLevel(@NativeType("FMOD_CHANNELGROUP *") long channelgroup, float level) {
        return $.ChannelGroup_Set3DDopplerLevel(channelgroup, level);
    }

    // --- [ FMOD_ChannelGroup_Get3DDopplerLevel ] ---

    /** {@code FMOD_RESULT FMOD_ChannelGroup_Get3DDopplerLevel(FMOD_CHANNELGROUP * channelgroup, float * level)} */
    public static @NativeType("FMOD_RESULT") int FMOD_ChannelGroup_Get3DDopplerLevel(@NativeType("FMOD_CHANNELGROUP *") long channelgroup, @NativeType("float *") FloatBuffer level) {
        if (CHECKS) {
            check(level, 1);
        }
        return $.ChannelGroup_Get3DDopplerLevel(channelgroup, memAddress(level));
    }

    // --- [ FMOD_ChannelGroup_Set3DDistanceFilter ] ---

    /** {@code FMOD_RESULT FMOD_ChannelGroup_Set3DDistanceFilter(FMOD_CHANNELGROUP * channelgroup, FMOD_BOOL custom, float customLevel, float centerFreq)} */
    public static @NativeType("FMOD_RESULT") int FMOD_ChannelGroup_Set3DDistanceFilter(@NativeType("FMOD_CHANNELGROUP *") long channelgroup, @NativeType("FMOD_BOOL") int custom, float customLevel, float centerFreq) {
        return $.ChannelGroup_Set3DDistanceFilter(channelgroup, custom, customLevel, centerFreq);
    }

    // --- [ FMOD_ChannelGroup_Get3DDistanceFilter ] ---

    /** {@code FMOD_RESULT FMOD_ChannelGroup_Get3DDistanceFilter(FMOD_CHANNELGROUP * channelgroup, FMOD_BOOL * custom, float * customLevel, float * centerFreq)} */
    public static @NativeType("FMOD_RESULT") int FMOD_ChannelGroup_Get3DDistanceFilter(@NativeType("FMOD_CHANNELGROUP *") long channelgroup, @Nullable @NativeType("FMOD_BOOL *") IntBuffer custom, @Nullable @NativeType("float *") FloatBuffer customLevel, @Nullable @NativeType("float *") FloatBuffer centerFreq) {
        if (CHECKS) {
            checkSafe(custom, 1);
            checkSafe(customLevel, 1);
            checkSafe(centerFreq, 1);
        }
        return $.ChannelGroup_Get3DDistanceFilter(channelgroup, memAddressSafe(custom), memAddressSafe(customLevel), memAddressSafe(centerFreq));
    }

    // --- [ FMOD_ChannelGroup_SetUserData ] ---

    /** {@code FMOD_RESULT FMOD_ChannelGroup_SetUserData(FMOD_CHANNELGROUP * channelgroup, void * userdata)} */
    public static @NativeType("FMOD_RESULT") int FMOD_ChannelGroup_SetUserData(@NativeType("FMOD_CHANNELGROUP *") long channelgroup, @NativeType("void *") long userdata) {
        return $.ChannelGroup_SetUserData(channelgroup, userdata);
    }

    // --- [ FMOD_ChannelGroup_GetUserData ] ---

    /** {@code FMOD_RESULT FMOD_ChannelGroup_GetUserData(FMOD_CHANNELGROUP * channelgroup, void ** userdata)} */
    public static @NativeType("FMOD_RESULT") int FMOD_ChannelGroup_GetUserData(@NativeType("FMOD_CHANNELGROUP *") long channelgroup, @NativeType("void **") PointerBuffer userdata) {
        if (CHECKS) {
            check(userdata, 1);
        }
        return $.ChannelGroup_GetUserData(channelgroup, memAddress(userdata));
    }

    // --- [ FMOD_ChannelGroup_Release ] ---

    /** {@code FMOD_RESULT FMOD_ChannelGroup_Release(FMOD_CHANNELGROUP * channelgroup)} */
    public static @NativeType("FMOD_RESULT") int FMOD_ChannelGroup_Release(@NativeType("FMOD_CHANNELGROUP *") long channelgroup) {
        return $.ChannelGroup_Release(channelgroup);
    }

    // --- [ FMOD_ChannelGroup_AddGroup ] ---

    /** {@code FMOD_RESULT FMOD_ChannelGroup_AddGroup(FMOD_CHANNELGROUP * channelgroup, FMOD_CHANNELGROUP * group, FMOD_BOOL propagatedspclock, FMOD_DSPCONNECTION ** connection)} */
    public static @NativeType("FMOD_RESULT") int FMOD_ChannelGroup_AddGroup(@NativeType("FMOD_CHANNELGROUP *") long channelgroup, @NativeType("FMOD_CHANNELGROUP *") long group, @NativeType("FMOD_BOOL") int propagatedspclock, @Nullable @NativeType("FMOD_DSPCONNECTION **") PointerBuffer connection) {
        if (CHECKS) {
            checkSafe(connection, 1);
        }
        return $.ChannelGroup_AddGroup(channelgroup, group, propagatedspclock, memAddressSafe(connection));
    }

    // --- [ FMOD_ChannelGroup_GetNumGroups ] ---

    /** {@code FMOD_RESULT FMOD_ChannelGroup_GetNumGroups(FMOD_CHANNELGROUP * channelgroup, int * numgroups)} */
    public static @NativeType("FMOD_RESULT") int FMOD_ChannelGroup_GetNumGroups(@NativeType("FMOD_CHANNELGROUP *") long channelgroup, @NativeType("int *") IntBuffer numgroups) {
        if (CHECKS) {
            check(numgroups, 1);
        }
        return $.ChannelGroup_GetNumGroups(channelgroup, memAddress(numgroups));
    }

    // --- [ FMOD_ChannelGroup_GetGroup ] ---

    /** {@code FMOD_RESULT FMOD_ChannelGroup_GetGroup(FMOD_CHANNELGROUP * channelgroup, int index, FMOD_CHANNELGROUP ** group)} */
    public static @NativeType("FMOD_RESULT") int FMOD_ChannelGroup_GetGroup(@NativeType("FMOD_CHANNELGROUP *") long channelgroup, int index, @NativeType("FMOD_CHANNELGROUP **") PointerBuffer group) {
        if (CHECKS) {
            check(group, 1);
        }
        return $.ChannelGroup_GetGroup(channelgroup, index, memAddress(group));
    }

    // --- [ FMOD_ChannelGroup_GetParentGroup ] ---

    /** {@code FMOD_RESULT FMOD_ChannelGroup_GetParentGroup(FMOD_CHANNELGROUP * channelgroup, FMOD_CHANNELGROUP ** group)} */
    public static @NativeType("FMOD_RESULT") int FMOD_ChannelGroup_GetParentGroup(@NativeType("FMOD_CHANNELGROUP *") long channelgroup, @NativeType("FMOD_CHANNELGROUP **") PointerBuffer group) {
        if (CHECKS) {
            check(group, 1);
        }
        return $.ChannelGroup_GetParentGroup(channelgroup, memAddress(group));
    }

    // --- [ FMOD_ChannelGroup_GetName ] ---

    /** {@code FMOD_RESULT FMOD_ChannelGroup_GetName(FMOD_CHANNELGROUP * channelgroup, char * name, int namelen)} */
    public static @NativeType("FMOD_RESULT") int FMOD_ChannelGroup_GetName(@NativeType("FMOD_CHANNELGROUP *") long channelgroup, @NativeType("char *") ByteBuffer name) {
        return $.ChannelGroup_GetName(channelgroup, memAddress(name), name.remaining());
    }

    // --- [ FMOD_ChannelGroup_GetNumChannels ] ---

    /** {@code FMOD_RESULT FMOD_ChannelGroup_GetNumChannels(FMOD_CHANNELGROUP * channelgroup, int * numchannels)} */
    public static @NativeType("FMOD_RESULT") int FMOD_ChannelGroup_GetNumChannels(@NativeType("FMOD_CHANNELGROUP *") long channelgroup, @NativeType("int *") IntBuffer numchannels) {
        if (CHECKS) {
            check(numchannels, 1);
        }
        return $.ChannelGroup_GetNumChannels(channelgroup, memAddress(numchannels));
    }

    // --- [ FMOD_ChannelGroup_GetChannel ] ---

    /** {@code FMOD_RESULT FMOD_ChannelGroup_GetChannel(FMOD_CHANNELGROUP * channelgroup, int index, FMOD_CHANNEL ** channel)} */
    public static @NativeType("FMOD_RESULT") int FMOD_ChannelGroup_GetChannel(@NativeType("FMOD_CHANNELGROUP *") long channelgroup, int index, @NativeType("FMOD_CHANNEL **") PointerBuffer channel) {
        if (CHECKS) {
            check(channel, 1);
        }
        return $.ChannelGroup_GetChannel(channelgroup, index, memAddress(channel));
    }

    // --- [ FMOD_SoundGroup_Release ] ---

    /** {@code FMOD_RESULT FMOD_SoundGroup_Release(FMOD_SOUNDGROUP * soundgroup)} */
    public static @NativeType("FMOD_RESULT") int FMOD_SoundGroup_Release(@NativeType("FMOD_SOUNDGROUP *") long soundgroup) {
        return $.SoundGroup_Release(soundgroup);
    }

    // --- [ FMOD_SoundGroup_GetSystemObject ] ---

    /** {@code FMOD_RESULT FMOD_SoundGroup_GetSystemObject(FMOD_SOUNDGROUP * soundgroup, FMOD_SYSTEM ** system)} */
    public static @NativeType("FMOD_RESULT") int FMOD_SoundGroup_GetSystemObject(@NativeType("FMOD_SOUNDGROUP *") long soundgroup, @NativeType("FMOD_SYSTEM **") PointerBuffer system) {
        if (CHECKS) {
            check(system, 1);
        }
        return $.SoundGroup_GetSystemObject(soundgroup, memAddress(system));
    }

    // --- [ FMOD_SoundGroup_SetMaxAudible ] ---

    /** {@code FMOD_RESULT FMOD_SoundGroup_SetMaxAudible(FMOD_SOUNDGROUP * soundgroup, int maxaudible)} */
    public static @NativeType("FMOD_RESULT") int FMOD_SoundGroup_SetMaxAudible(@NativeType("FMOD_SOUNDGROUP *") long soundgroup, int maxaudible) {
        return $.SoundGroup_SetMaxAudible(soundgroup, maxaudible);
    }

    // --- [ FMOD_SoundGroup_GetMaxAudible ] ---

    /** {@code FMOD_RESULT FMOD_SoundGroup_GetMaxAudible(FMOD_SOUNDGROUP * soundgroup, int * maxaudible)} */
    public static @NativeType("FMOD_RESULT") int FMOD_SoundGroup_GetMaxAudible(@NativeType("FMOD_SOUNDGROUP *") long soundgroup, @NativeType("int *") IntBuffer maxaudible) {
        if (CHECKS) {
            check(maxaudible, 1);
        }
        return $.SoundGroup_GetMaxAudible(soundgroup, memAddress(maxaudible));
    }

    // --- [ FMOD_SoundGroup_SetMaxAudibleBehavior ] ---

    /** {@code FMOD_RESULT FMOD_SoundGroup_SetMaxAudibleBehavior(FMOD_SOUNDGROUP * soundgroup, FMOD_SOUNDGROUP_BEHAVIOR behavior)} */
    public static @NativeType("FMOD_RESULT") int FMOD_SoundGroup_SetMaxAudibleBehavior(@NativeType("FMOD_SOUNDGROUP *") long soundgroup, @NativeType("FMOD_SOUNDGROUP_BEHAVIOR") int behavior) {
        return $.SoundGroup_SetMaxAudibleBehavior(soundgroup, behavior);
    }

    // --- [ FMOD_SoundGroup_GetMaxAudibleBehavior ] ---

    /** {@code FMOD_RESULT FMOD_SoundGroup_GetMaxAudibleBehavior(FMOD_SOUNDGROUP * soundgroup, FMOD_SOUNDGROUP_BEHAVIOR * behavior)} */
    public static @NativeType("FMOD_RESULT") int FMOD_SoundGroup_GetMaxAudibleBehavior(@NativeType("FMOD_SOUNDGROUP *") long soundgroup, @NativeType("FMOD_SOUNDGROUP_BEHAVIOR *") IntBuffer behavior) {
        if (CHECKS) {
            check(behavior, 1);
        }
        return $.SoundGroup_GetMaxAudibleBehavior(soundgroup, memAddress(behavior));
    }

    // --- [ FMOD_SoundGroup_SetMuteFadeSpeed ] ---

    /** {@code FMOD_RESULT FMOD_SoundGroup_SetMuteFadeSpeed(FMOD_SOUNDGROUP * soundgroup, float speed)} */
    public static @NativeType("FMOD_RESULT") int FMOD_SoundGroup_SetMuteFadeSpeed(@NativeType("FMOD_SOUNDGROUP *") long soundgroup, float speed) {
        return $.SoundGroup_SetMuteFadeSpeed(soundgroup, speed);
    }

    // --- [ FMOD_SoundGroup_GetMuteFadeSpeed ] ---

    /** {@code FMOD_RESULT FMOD_SoundGroup_GetMuteFadeSpeed(FMOD_SOUNDGROUP * soundgroup, float * speed)} */
    public static @NativeType("FMOD_RESULT") int FMOD_SoundGroup_GetMuteFadeSpeed(@NativeType("FMOD_SOUNDGROUP *") long soundgroup, @NativeType("float *") FloatBuffer speed) {
        if (CHECKS) {
            check(speed, 1);
        }
        return $.SoundGroup_GetMuteFadeSpeed(soundgroup, memAddress(speed));
    }

    // --- [ FMOD_SoundGroup_SetVolume ] ---

    /** {@code FMOD_RESULT FMOD_SoundGroup_SetVolume(FMOD_SOUNDGROUP * soundgroup, float volume)} */
    public static @NativeType("FMOD_RESULT") int FMOD_SoundGroup_SetVolume(@NativeType("FMOD_SOUNDGROUP *") long soundgroup, float volume) {
        return $.SoundGroup_SetVolume(soundgroup, volume);
    }

    // --- [ FMOD_SoundGroup_GetVolume ] ---

    /** {@code FMOD_RESULT FMOD_SoundGroup_GetVolume(FMOD_SOUNDGROUP * soundgroup, float * volume)} */
    public static @NativeType("FMOD_RESULT") int FMOD_SoundGroup_GetVolume(@NativeType("FMOD_SOUNDGROUP *") long soundgroup, @NativeType("float *") FloatBuffer volume) {
        if (CHECKS) {
            check(volume, 1);
        }
        return $.SoundGroup_GetVolume(soundgroup, memAddress(volume));
    }

    // --- [ FMOD_SoundGroup_Stop ] ---

    /** {@code FMOD_RESULT FMOD_SoundGroup_Stop(FMOD_SOUNDGROUP * soundgroup)} */
    public static @NativeType("FMOD_RESULT") int FMOD_SoundGroup_Stop(@NativeType("FMOD_SOUNDGROUP *") long soundgroup) {
        return $.SoundGroup_Stop(soundgroup);
    }

    // --- [ FMOD_SoundGroup_GetName ] ---

    /** {@code FMOD_RESULT FMOD_SoundGroup_GetName(FMOD_SOUNDGROUP * soundgroup, char * name, int namelen)} */
    public static @NativeType("FMOD_RESULT") int FMOD_SoundGroup_GetName(@NativeType("FMOD_SOUNDGROUP *") long soundgroup, @NativeType("char *") ByteBuffer name) {
        return $.SoundGroup_GetName(soundgroup, memAddress(name), name.remaining());
    }

    // --- [ FMOD_SoundGroup_GetNumSounds ] ---

    /** {@code FMOD_RESULT FMOD_SoundGroup_GetNumSounds(FMOD_SOUNDGROUP * soundgroup, int * numsounds)} */
    public static @NativeType("FMOD_RESULT") int FMOD_SoundGroup_GetNumSounds(@NativeType("FMOD_SOUNDGROUP *") long soundgroup, @NativeType("int *") IntBuffer numsounds) {
        if (CHECKS) {
            check(numsounds, 1);
        }
        return $.SoundGroup_GetNumSounds(soundgroup, memAddress(numsounds));
    }

    // --- [ FMOD_SoundGroup_GetSound ] ---

    /** {@code FMOD_RESULT FMOD_SoundGroup_GetSound(FMOD_SOUNDGROUP * soundgroup, int index, FMOD_SOUND ** sound)} */
    public static @NativeType("FMOD_RESULT") int FMOD_SoundGroup_GetSound(@NativeType("FMOD_SOUNDGROUP *") long soundgroup, int index, @NativeType("FMOD_SOUND **") PointerBuffer sound) {
        if (CHECKS) {
            check(sound, 1);
        }
        return $.SoundGroup_GetSound(soundgroup, index, memAddress(sound));
    }

    // --- [ FMOD_SoundGroup_GetNumPlaying ] ---

    /** {@code FMOD_RESULT FMOD_SoundGroup_GetNumPlaying(FMOD_SOUNDGROUP * soundgroup, int * numplaying)} */
    public static @NativeType("FMOD_RESULT") int FMOD_SoundGroup_GetNumPlaying(@NativeType("FMOD_SOUNDGROUP *") long soundgroup, @NativeType("int *") IntBuffer numplaying) {
        if (CHECKS) {
            check(numplaying, 1);
        }
        return $.SoundGroup_GetNumPlaying(soundgroup, memAddress(numplaying));
    }

    // --- [ FMOD_SoundGroup_SetUserData ] ---

    /** {@code FMOD_RESULT FMOD_SoundGroup_SetUserData(FMOD_SOUNDGROUP * soundgroup, void * userdata)} */
    public static @NativeType("FMOD_RESULT") int FMOD_SoundGroup_SetUserData(@NativeType("FMOD_SOUNDGROUP *") long soundgroup, @NativeType("void *") long userdata) {
        return $.SoundGroup_SetUserData(soundgroup, userdata);
    }

    // --- [ FMOD_SoundGroup_GetUserData ] ---

    /** {@code FMOD_RESULT FMOD_SoundGroup_GetUserData(FMOD_SOUNDGROUP * soundgroup, void ** userdata)} */
    public static @NativeType("FMOD_RESULT") int FMOD_SoundGroup_GetUserData(@NativeType("FMOD_SOUNDGROUP *") long soundgroup, @NativeType("void **") PointerBuffer userdata) {
        if (CHECKS) {
            check(userdata, 1);
        }
        return $.SoundGroup_GetUserData(soundgroup, memAddress(userdata));
    }

    // --- [ FMOD_DSP_Release ] ---

    /** {@code FMOD_RESULT FMOD_DSP_Release(FMOD_DSP * dsp)} */
    public static @NativeType("FMOD_RESULT") int FMOD_DSP_Release(@NativeType("FMOD_DSP *") long dsp) {
        return $.DSP_Release(dsp);
    }

    // --- [ FMOD_DSP_GetSystemObject ] ---

    /** {@code FMOD_RESULT FMOD_DSP_GetSystemObject(FMOD_DSP * dsp, FMOD_SYSTEM ** system)} */
    public static @NativeType("FMOD_RESULT") int FMOD_DSP_GetSystemObject(@NativeType("FMOD_DSP *") long dsp, @NativeType("FMOD_SYSTEM **") PointerBuffer system) {
        if (CHECKS) {
            check(system, 1);
        }
        return $.DSP_GetSystemObject(dsp, memAddress(system));
    }

    // --- [ FMOD_DSP_AddInput ] ---

    /** {@code FMOD_RESULT FMOD_DSP_AddInput(FMOD_DSP * dsp, FMOD_DSP * input, FMOD_DSPCONNECTION ** connection, FMOD_DSPCONNECTION_TYPE type)} */
    public static @NativeType("FMOD_RESULT") int FMOD_DSP_AddInput(@NativeType("FMOD_DSP *") long dsp, @NativeType("FMOD_DSP *") long input, @Nullable @NativeType("FMOD_DSPCONNECTION **") PointerBuffer connection, @NativeType("FMOD_DSPCONNECTION_TYPE") int type) {
        if (CHECKS) {
            checkSafe(connection, 1);
        }
        return $.DSP_AddInput(dsp, input, memAddressSafe(connection), type);
    }

    // --- [ FMOD_DSP_AddInputPreallocated ] ---

    /** {@code FMOD_RESULT FMOD_DSP_AddInputPreallocated(FMOD_DSP * dsp, FMOD_DSP * input, FMOD_DSPCONNECTION ** connection)} */
    public static @NativeType("FMOD_RESULT") int FMOD_DSP_AddInputPreallocated(@NativeType("FMOD_DSP *") long dsp, @NativeType("FMOD_DSP *") long input, @Nullable @NativeType("FMOD_DSPCONNECTION **") PointerBuffer connection) {
        if (CHECKS) {
            checkSafe(connection, 1);
        }
        return $.DSP_AddInputPreallocated(dsp, input, memAddressSafe(connection));
    }

    // --- [ FMOD_DSP_DisconnectFrom ] ---

    /** {@code FMOD_RESULT FMOD_DSP_DisconnectFrom(FMOD_DSP * dsp, FMOD_DSP * target, FMOD_DSPCONNECTION * connection)} */
    public static @NativeType("FMOD_RESULT") int FMOD_DSP_DisconnectFrom(@NativeType("FMOD_DSP *") long dsp, @NativeType("FMOD_DSP *") long target, @NativeType("FMOD_DSPCONNECTION *") long connection) {
        return $.DSP_DisconnectFrom(dsp, target, connection);
    }

    // --- [ FMOD_DSP_DisconnectAll ] ---

    /** {@code FMOD_RESULT FMOD_DSP_DisconnectAll(FMOD_DSP * dsp, FMOD_BOOL inputs, FMOD_BOOL outputs)} */
    public static @NativeType("FMOD_RESULT") int FMOD_DSP_DisconnectAll(@NativeType("FMOD_DSP *") long dsp, @NativeType("FMOD_BOOL") int inputs, @NativeType("FMOD_BOOL") int outputs) {
        return $.DSP_DisconnectAll(dsp, inputs, outputs);
    }

    // --- [ FMOD_DSP_GetNumInputs ] ---

    /** {@code FMOD_RESULT FMOD_DSP_GetNumInputs(FMOD_DSP * dsp, int * numinputs)} */
    public static @NativeType("FMOD_RESULT") int FMOD_DSP_GetNumInputs(@NativeType("FMOD_DSP *") long dsp, @NativeType("int *") IntBuffer numinputs) {
        if (CHECKS) {
            check(numinputs, 1);
        }
        return $.DSP_GetNumInputs(dsp, memAddress(numinputs));
    }

    // --- [ FMOD_DSP_GetNumOutputs ] ---

    /** {@code FMOD_RESULT FMOD_DSP_GetNumOutputs(FMOD_DSP * dsp, int * numoutputs)} */
    public static @NativeType("FMOD_RESULT") int FMOD_DSP_GetNumOutputs(@NativeType("FMOD_DSP *") long dsp, @NativeType("int *") IntBuffer numoutputs) {
        if (CHECKS) {
            check(numoutputs, 1);
        }
        return $.DSP_GetNumOutputs(dsp, memAddress(numoutputs));
    }

    // --- [ FMOD_DSP_GetInput ] ---

    /** {@code FMOD_RESULT FMOD_DSP_GetInput(FMOD_DSP * dsp, int index, FMOD_DSP ** input, FMOD_DSPCONNECTION ** inputconnection)} */
    public static @NativeType("FMOD_RESULT") int FMOD_DSP_GetInput(@NativeType("FMOD_DSP *") long dsp, int index, @Nullable @NativeType("FMOD_DSP **") PointerBuffer input, @Nullable @NativeType("FMOD_DSPCONNECTION **") PointerBuffer inputconnection) {
        if (CHECKS) {
            checkSafe(input, 1);
            checkSafe(inputconnection, 1);
        }
        return $.DSP_GetInput(dsp, index, memAddressSafe(input), memAddressSafe(inputconnection));
    }

    // --- [ FMOD_DSP_GetOutput ] ---

    /** {@code FMOD_RESULT FMOD_DSP_GetOutput(FMOD_DSP * dsp, int index, FMOD_DSP ** output, FMOD_DSPCONNECTION ** outputconnection)} */
    public static @NativeType("FMOD_RESULT") int FMOD_DSP_GetOutput(@NativeType("FMOD_DSP *") long dsp, int index, @Nullable @NativeType("FMOD_DSP **") PointerBuffer output, @Nullable @NativeType("FMOD_DSPCONNECTION **") PointerBuffer outputconnection) {
        if (CHECKS) {
            checkSafe(output, 1);
            checkSafe(outputconnection, 1);
        }
        return $.DSP_GetOutput(dsp, index, memAddressSafe(output), memAddressSafe(outputconnection));
    }

    // --- [ FMOD_DSP_SetActive ] ---

    /** {@code FMOD_RESULT FMOD_DSP_SetActive(FMOD_DSP * dsp, FMOD_BOOL active)} */
    public static @NativeType("FMOD_RESULT") int FMOD_DSP_SetActive(@NativeType("FMOD_DSP *") long dsp, @NativeType("FMOD_BOOL") int active) {
        return $.DSP_SetActive(dsp, active);
    }

    // --- [ FMOD_DSP_GetActive ] ---

    /** {@code FMOD_RESULT FMOD_DSP_GetActive(FMOD_DSP * dsp, FMOD_BOOL * active)} */
    public static @NativeType("FMOD_RESULT") int FMOD_DSP_GetActive(@NativeType("FMOD_DSP *") long dsp, @NativeType("FMOD_BOOL *") IntBuffer active) {
        if (CHECKS) {
            check(active, 1);
        }
        return $.DSP_GetActive(dsp, memAddress(active));
    }

    // --- [ FMOD_DSP_SetBypass ] ---

    /** {@code FMOD_RESULT FMOD_DSP_SetBypass(FMOD_DSP * dsp, FMOD_BOOL bypass)} */
    public static @NativeType("FMOD_RESULT") int FMOD_DSP_SetBypass(@NativeType("FMOD_DSP *") long dsp, @NativeType("FMOD_BOOL") int bypass) {
        return $.DSP_SetBypass(dsp, bypass);
    }

    // --- [ FMOD_DSP_GetBypass ] ---

    /** {@code FMOD_RESULT FMOD_DSP_GetBypass(FMOD_DSP * dsp, FMOD_BOOL * bypass)} */
    public static @NativeType("FMOD_RESULT") int FMOD_DSP_GetBypass(@NativeType("FMOD_DSP *") long dsp, @NativeType("FMOD_BOOL *") IntBuffer bypass) {
        if (CHECKS) {
            check(bypass, 1);
        }
        return $.DSP_GetBypass(dsp, memAddress(bypass));
    }

    // --- [ FMOD_DSP_SetWetDryMix ] ---

    /** {@code FMOD_RESULT FMOD_DSP_SetWetDryMix(FMOD_DSP * dsp, float prewet, float postwet, float dry)} */
    public static @NativeType("FMOD_RESULT") int FMOD_DSP_SetWetDryMix(@NativeType("FMOD_DSP *") long dsp, float prewet, float postwet, float dry) {
        return $.DSP_SetWetDryMix(dsp, prewet, postwet, dry);
    }

    // --- [ FMOD_DSP_GetWetDryMix ] ---

    /** {@code FMOD_RESULT FMOD_DSP_GetWetDryMix(FMOD_DSP * dsp, float * prewet, float * postwet, float * dry)} */
    public static @NativeType("FMOD_RESULT") int FMOD_DSP_GetWetDryMix(@NativeType("FMOD_DSP *") long dsp, @Nullable @NativeType("float *") FloatBuffer prewet, @Nullable @NativeType("float *") FloatBuffer postwet, @Nullable @NativeType("float *") FloatBuffer dry) {
        if (CHECKS) {
            checkSafe(prewet, 1);
            checkSafe(postwet, 1);
            checkSafe(dry, 1);
        }
        return $.DSP_GetWetDryMix(dsp, memAddressSafe(prewet), memAddressSafe(postwet), memAddressSafe(dry));
    }

    // --- [ FMOD_DSP_SetChannelFormat ] ---

    /** {@code FMOD_RESULT FMOD_DSP_SetChannelFormat(FMOD_DSP * dsp, FMOD_CHANNELMASK channelmask, int numchannels, FMOD_SPEAKERMODE source_speakermode)} */
    public static @NativeType("FMOD_RESULT") int FMOD_DSP_SetChannelFormat(@NativeType("FMOD_DSP *") long dsp, @NativeType("FMOD_CHANNELMASK") int channelmask, int numchannels, @NativeType("FMOD_SPEAKERMODE") int source_speakermode) {
        return $.DSP_SetChannelFormat(dsp, channelmask, numchannels, source_speakermode);
    }

    // --- [ FMOD_DSP_GetChannelFormat ] ---

    /** {@code FMOD_RESULT FMOD_DSP_GetChannelFormat(FMOD_DSP * dsp, FMOD_CHANNELMASK * channelmask, int * numchannels, FMOD_SPEAKERMODE * source_speakermode)} */
    public static @NativeType("FMOD_RESULT") int FMOD_DSP_GetChannelFormat(@NativeType("FMOD_DSP *") long dsp, @Nullable @NativeType("FMOD_CHANNELMASK *") IntBuffer channelmask, @Nullable @NativeType("int *") IntBuffer numchannels, @Nullable @NativeType("FMOD_SPEAKERMODE *") IntBuffer source_speakermode) {
        if (CHECKS) {
            checkSafe(channelmask, 1);
            checkSafe(numchannels, 1);
            checkSafe(source_speakermode, 1);
        }
        return $.DSP_GetChannelFormat(dsp, memAddressSafe(channelmask), memAddressSafe(numchannels), memAddressSafe(source_speakermode));
    }

    // --- [ FMOD_DSP_GetOutputChannelFormat ] ---

    /** {@code FMOD_RESULT FMOD_DSP_GetOutputChannelFormat(FMOD_DSP * dsp, FMOD_CHANNELMASK inmask, int inchannels, FMOD_SPEAKERMODE inspeakermode, FMOD_CHANNELMASK * outmask, int * outchannels, FMOD_SPEAKERMODE * outspeakermode)} */
    public static @NativeType("FMOD_RESULT") int FMOD_DSP_GetOutputChannelFormat(@NativeType("FMOD_DSP *") long dsp, @NativeType("FMOD_CHANNELMASK") int inmask, int inchannels, @NativeType("FMOD_SPEAKERMODE") int inspeakermode, @Nullable @NativeType("FMOD_CHANNELMASK *") IntBuffer outmask, @Nullable @NativeType("int *") IntBuffer outchannels, @Nullable @NativeType("FMOD_SPEAKERMODE *") IntBuffer outspeakermode) {
        if (CHECKS) {
            checkSafe(outmask, 1);
            checkSafe(outchannels, 1);
            checkSafe(outspeakermode, 1);
        }
        return $.DSP_GetOutputChannelFormat(dsp, inmask, inchannels, inspeakermode, memAddressSafe(outmask), memAddressSafe(outchannels), memAddressSafe(outspeakermode));
    }

    // --- [ FMOD_DSP_Reset ] ---

    /** {@code FMOD_RESULT FMOD_DSP_Reset(FMOD_DSP * dsp)} */
    public static @NativeType("FMOD_RESULT") int FMOD_DSP_Reset(@NativeType("FMOD_DSP *") long dsp) {
        return $.DSP_Reset(dsp);
    }

    // --- [ FMOD_DSP_SetCallback ] ---

    /** {@code FMOD_RESULT FMOD_DSP_SetCallback(FMOD_DSP * dsp, FMOD_DSP_CALLBACK callback)} */
    public static @NativeType("FMOD_RESULT") int FMOD_DSP_SetCallback(@NativeType("FMOD_DSP *") long dsp, FMOD_DSP_CALLBACK callback) {
        return $.DSP_SetCallback(dsp, callback.address());
    }

    // --- [ FMOD_DSP_SetParameterFloat ] ---

    /** {@code FMOD_RESULT FMOD_DSP_SetParameterFloat(FMOD_DSP * dsp, int index, float value)} */
    public static @NativeType("FMOD_RESULT") int FMOD_DSP_SetParameterFloat(@NativeType("FMOD_DSP *") long dsp, int index, float value) {
        return $.DSP_SetParameterFloat(dsp, index, value);
    }

    // --- [ FMOD_DSP_SetParameterInt ] ---

    /** {@code FMOD_RESULT FMOD_DSP_SetParameterInt(FMOD_DSP * dsp, int index, int value)} */
    public static @NativeType("FMOD_RESULT") int FMOD_DSP_SetParameterInt(@NativeType("FMOD_DSP *") long dsp, int index, int value) {
        return $.DSP_SetParameterInt(dsp, index, value);
    }

    // --- [ FMOD_DSP_SetParameterBool ] ---

    /** {@code FMOD_RESULT FMOD_DSP_SetParameterBool(FMOD_DSP * dsp, int index, FMOD_BOOL value)} */
    public static @NativeType("FMOD_RESULT") int FMOD_DSP_SetParameterBool(@NativeType("FMOD_DSP *") long dsp, int index, @NativeType("FMOD_BOOL") int value) {
        return $.DSP_SetParameterBool(dsp, index, value);
    }

    // --- [ FMOD_DSP_SetParameterData ] ---

    /** {@code FMOD_RESULT FMOD_DSP_SetParameterData(FMOD_DSP * dsp, int index, void * data, unsigned int length)} */
    public static @NativeType("FMOD_RESULT") int FMOD_DSP_SetParameterData(@NativeType("FMOD_DSP *") long dsp, int index, @NativeType("void *") ByteBuffer data) {
        return $.DSP_SetParameterData(dsp, index, memAddress(data), data.remaining());
    }

    // --- [ FMOD_DSP_GetParameterFloat ] ---

    /** {@code FMOD_RESULT FMOD_DSP_GetParameterFloat(FMOD_DSP * dsp, int index, float * value, char * valuestr, int valuestrlen)} */
    public static @NativeType("FMOD_RESULT") int FMOD_DSP_GetParameterFloat(@NativeType("FMOD_DSP *") long dsp, int index, @Nullable @NativeType("float *") FloatBuffer value, @Nullable @NativeType("char *") ByteBuffer valuestr) {
        if (CHECKS) {
            checkSafe(value, 1);
        }
        return $.DSP_GetParameterFloat(dsp, index, memAddressSafe(value), memAddressSafe(valuestr), remainingSafe(valuestr));
    }

    // --- [ FMOD_DSP_GetParameterInt ] ---

    /** {@code FMOD_RESULT FMOD_DSP_GetParameterInt(FMOD_DSP * dsp, int index, int * value, char * valuestr, int valuestrlen)} */
    public static @NativeType("FMOD_RESULT") int FMOD_DSP_GetParameterInt(@NativeType("FMOD_DSP *") long dsp, int index, @Nullable @NativeType("int *") IntBuffer value, @Nullable @NativeType("char *") ByteBuffer valuestr) {
        if (CHECKS) {
            checkSafe(value, 1);
        }
        return $.DSP_GetParameterInt(dsp, index, memAddressSafe(value), memAddressSafe(valuestr), remainingSafe(valuestr));
    }

    // --- [ FMOD_DSP_GetParameterBool ] ---

    /** {@code FMOD_RESULT FMOD_DSP_GetParameterBool(FMOD_DSP * dsp, int index, FMOD_BOOL * value, char * valuestr, int valuestrlen)} */
    public static @NativeType("FMOD_RESULT") int FMOD_DSP_GetParameterBool(@NativeType("FMOD_DSP *") long dsp, int index, @Nullable @NativeType("FMOD_BOOL *") IntBuffer value, @Nullable @NativeType("char *") ByteBuffer valuestr) {
        if (CHECKS) {
            checkSafe(value, 1);
        }
        return $.DSP_GetParameterBool(dsp, index, memAddressSafe(value), memAddressSafe(valuestr), remainingSafe(valuestr));
    }

    // --- [ FMOD_DSP_GetParameterData ] ---

    /** {@code FMOD_RESULT FMOD_DSP_GetParameterData(FMOD_DSP * dsp, int index, void ** data, unsigned int * length, char * valuestr, int valuestrlen)} */
    public static @NativeType("FMOD_RESULT") int FMOD_DSP_GetParameterData(@NativeType("FMOD_DSP *") long dsp, int index, @Nullable @NativeType("void **") PointerBuffer data, @Nullable @NativeType("unsigned int *") IntBuffer length, @Nullable @NativeType("char *") ByteBuffer valuestr) {
        if (CHECKS) {
            checkSafe(data, 1);
            checkSafe(length, 1);
        }
        return $.DSP_GetParameterData(dsp, index, memAddressSafe(data), memAddressSafe(length), memAddressSafe(valuestr), remainingSafe(valuestr));
    }

    // --- [ FMOD_DSP_GetNumParameters ] ---

    /** {@code FMOD_RESULT FMOD_DSP_GetNumParameters(FMOD_DSP * dsp, int * numparams)} */
    public static @NativeType("FMOD_RESULT") int FMOD_DSP_GetNumParameters(@NativeType("FMOD_DSP *") long dsp, @NativeType("int *") IntBuffer numparams) {
        if (CHECKS) {
            check(numparams, 1);
        }
        return $.DSP_GetNumParameters(dsp, memAddress(numparams));
    }

    // --- [ FMOD_DSP_GetParameterInfo ] ---

    /** {@code FMOD_RESULT FMOD_DSP_GetParameterInfo(FMOD_DSP * dsp, int index, FMOD_DSP_PARAMETER_DESC ** desc)} */
    public static @NativeType("FMOD_RESULT") int FMOD_DSP_GetParameterInfo(@NativeType("FMOD_DSP *") long dsp, int index, @NativeType("FMOD_DSP_PARAMETER_DESC **") PointerBuffer desc) {
        if (CHECKS) {
            check(desc, 1);
        }
        return $.DSP_GetParameterInfo(dsp, index, memAddress(desc));
    }

    // --- [ FMOD_DSP_GetDataParameterIndex ] ---

    /** {@code FMOD_RESULT FMOD_DSP_GetDataParameterIndex(FMOD_DSP * dsp, int datatype, int * index)} */
    public static @NativeType("FMOD_RESULT") int FMOD_DSP_GetDataParameterIndex(@NativeType("FMOD_DSP *") long dsp, int datatype, @NativeType("int *") IntBuffer index) {
        if (CHECKS) {
            check(index, 1);
        }
        return $.DSP_GetDataParameterIndex(dsp, datatype, memAddress(index));
    }

    // --- [ FMOD_DSP_ShowConfigDialog ] ---

    /** {@code FMOD_RESULT FMOD_DSP_ShowConfigDialog(FMOD_DSP * dsp, void * hwnd, FMOD_BOOL show)} */
    public static @NativeType("FMOD_RESULT") int FMOD_DSP_ShowConfigDialog(@NativeType("FMOD_DSP *") long dsp, @NativeType("void *") long hwnd, @NativeType("FMOD_BOOL") int show) {
        return $.DSP_ShowConfigDialog(dsp, hwnd, show);
    }

    // --- [ FMOD_DSP_GetInfo ] ---

    /** {@code FMOD_RESULT FMOD_DSP_GetInfo(FMOD_DSP * dsp, char * name, unsigned int * version, int * channels, int * configwidth, int * configheight)} */
    public static @NativeType("FMOD_RESULT") int FMOD_DSP_GetInfo(@NativeType("FMOD_DSP *") long dsp, @Nullable @NativeType("char *") ByteBuffer name, @Nullable @NativeType("unsigned int *") IntBuffer version, @Nullable @NativeType("int *") IntBuffer channels, @Nullable @NativeType("int *") IntBuffer configwidth, @Nullable @NativeType("int *") IntBuffer configheight) {
        if (CHECKS) {
            checkSafe(name, 32);
            checkSafe(version, 1);
            checkSafe(channels, 1);
            checkSafe(configwidth, 1);
            checkSafe(configheight, 1);
        }
        return $.DSP_GetInfo(dsp, memAddressSafe(name), memAddressSafe(version), memAddressSafe(channels), memAddressSafe(configwidth), memAddressSafe(configheight));
    }

    // --- [ FMOD_DSP_GetType ] ---

    /** {@code FMOD_RESULT FMOD_DSP_GetType(FMOD_DSP * dsp, FMOD_DSP_TYPE * type)} */
    public static @NativeType("FMOD_RESULT") int FMOD_DSP_GetType(@NativeType("FMOD_DSP *") long dsp, @NativeType("FMOD_DSP_TYPE *") IntBuffer type) {
        if (CHECKS) {
            check(type, 1);
        }
        return $.DSP_GetType(dsp, memAddress(type));
    }

    // --- [ FMOD_DSP_GetIdle ] ---

    /** {@code FMOD_RESULT FMOD_DSP_GetIdle(FMOD_DSP * dsp, FMOD_BOOL * idle)} */
    public static @NativeType("FMOD_RESULT") int FMOD_DSP_GetIdle(@NativeType("FMOD_DSP *") long dsp, @NativeType("FMOD_BOOL *") IntBuffer idle) {
        if (CHECKS) {
            check(idle, 1);
        }
        return $.DSP_GetIdle(dsp, memAddress(idle));
    }

    // --- [ FMOD_DSP_SetUserData ] ---

    /** {@code FMOD_RESULT FMOD_DSP_SetUserData(FMOD_DSP * dsp, void * userdata)} */
    public static @NativeType("FMOD_RESULT") int FMOD_DSP_SetUserData(@NativeType("FMOD_DSP *") long dsp, @NativeType("void *") long userdata) {
        return $.DSP_SetUserData(dsp, userdata);
    }

    // --- [ FMOD_DSP_GetUserData ] ---

    /** {@code FMOD_RESULT FMOD_DSP_GetUserData(FMOD_DSP * dsp, void ** userdata)} */
    public static @NativeType("FMOD_RESULT") int FMOD_DSP_GetUserData(@NativeType("FMOD_DSP *") long dsp, @NativeType("void **") PointerBuffer userdata) {
        if (CHECKS) {
            check(userdata, 1);
        }
        return $.DSP_GetUserData(dsp, memAddress(userdata));
    }

    // --- [ FMOD_DSP_SetMeteringEnabled ] ---

    /** {@code FMOD_RESULT FMOD_DSP_SetMeteringEnabled(FMOD_DSP * dsp, FMOD_BOOL inputEnabled, FMOD_BOOL outputEnabled)} */
    public static @NativeType("FMOD_RESULT") int FMOD_DSP_SetMeteringEnabled(@NativeType("FMOD_DSP *") long dsp, @NativeType("FMOD_BOOL") int inputEnabled, @NativeType("FMOD_BOOL") int outputEnabled) {
        return $.DSP_SetMeteringEnabled(dsp, inputEnabled, outputEnabled);
    }

    // --- [ FMOD_DSP_GetMeteringEnabled ] ---

    /** {@code FMOD_RESULT FMOD_DSP_GetMeteringEnabled(FMOD_DSP * dsp, FMOD_BOOL * inputEnabled, FMOD_BOOL * outputEnabled)} */
    public static @NativeType("FMOD_RESULT") int FMOD_DSP_GetMeteringEnabled(@NativeType("FMOD_DSP *") long dsp, @Nullable @NativeType("FMOD_BOOL *") IntBuffer inputEnabled, @Nullable @NativeType("FMOD_BOOL *") IntBuffer outputEnabled) {
        if (CHECKS) {
            checkSafe(inputEnabled, 1);
            checkSafe(outputEnabled, 1);
        }
        return $.DSP_GetMeteringEnabled(dsp, memAddressSafe(inputEnabled), memAddressSafe(outputEnabled));
    }

    // --- [ FMOD_DSP_GetMeteringInfo ] ---

    /** {@code FMOD_RESULT FMOD_DSP_GetMeteringInfo(FMOD_DSP * dsp, FMOD_DSP_METERING_INFO * inputInfo, FMOD_DSP_METERING_INFO * outputInfo)} */
    public static @NativeType("FMOD_RESULT") int FMOD_DSP_GetMeteringInfo(@NativeType("FMOD_DSP *") long dsp, @Nullable @NativeType("FMOD_DSP_METERING_INFO *") FMOD_DSP_METERING_INFO inputInfo, @Nullable @NativeType("FMOD_DSP_METERING_INFO *") FMOD_DSP_METERING_INFO outputInfo) {
        return $.DSP_GetMeteringInfo(dsp, memAddressSafe(inputInfo), memAddressSafe(outputInfo));
    }

    // --- [ FMOD_DSP_GetCPUUsage ] ---

    /** {@code FMOD_RESULT FMOD_DSP_GetCPUUsage(FMOD_DSP * dsp, unsigned int * exclusive, unsigned int * inclusive)} */
    public static @NativeType("FMOD_RESULT") int FMOD_DSP_GetCPUUsage(@NativeType("FMOD_DSP *") long dsp, @Nullable @NativeType("unsigned int *") IntBuffer exclusive, @Nullable @NativeType("unsigned int *") IntBuffer inclusive) {
        if (CHECKS) {
            checkSafe(exclusive, 1);
            checkSafe(inclusive, 1);
        }
        return $.DSP_GetCPUUsage(dsp, memAddressSafe(exclusive), memAddressSafe(inclusive));
    }

    // --- [ FMOD_DSPConnection_GetInput ] ---

    /** {@code FMOD_RESULT FMOD_DSPConnection_GetInput(FMOD_DSPCONNECTION * dspconnection, FMOD_DSP ** input)} */
    public static @NativeType("FMOD_RESULT") int FMOD_DSPConnection_GetInput(@NativeType("FMOD_DSPCONNECTION *") long dspconnection, @NativeType("FMOD_DSP **") PointerBuffer input) {
        if (CHECKS) {
            check(input, 1);
        }
        return $.DSPConnection_GetInput(dspconnection, memAddress(input));
    }

    // --- [ FMOD_DSPConnection_GetOutput ] ---

    /** {@code FMOD_RESULT FMOD_DSPConnection_GetOutput(FMOD_DSPCONNECTION * dspconnection, FMOD_DSP ** output)} */
    public static @NativeType("FMOD_RESULT") int FMOD_DSPConnection_GetOutput(@NativeType("FMOD_DSPCONNECTION *") long dspconnection, @NativeType("FMOD_DSP **") PointerBuffer output) {
        if (CHECKS) {
            check(output, 1);
        }
        return $.DSPConnection_GetOutput(dspconnection, memAddress(output));
    }

    // --- [ FMOD_DSPConnection_SetMix ] ---

    /** {@code FMOD_RESULT FMOD_DSPConnection_SetMix(FMOD_DSPCONNECTION * dspconnection, float volume)} */
    public static @NativeType("FMOD_RESULT") int FMOD_DSPConnection_SetMix(@NativeType("FMOD_DSPCONNECTION *") long dspconnection, float volume) {
        return $.DSPConnection_SetMix(dspconnection, volume);
    }

    // --- [ FMOD_DSPConnection_GetMix ] ---

    /** {@code FMOD_RESULT FMOD_DSPConnection_GetMix(FMOD_DSPCONNECTION * dspconnection, float * volume)} */
    public static @NativeType("FMOD_RESULT") int FMOD_DSPConnection_GetMix(@NativeType("FMOD_DSPCONNECTION *") long dspconnection, @NativeType("float *") FloatBuffer volume) {
        if (CHECKS) {
            check(volume, 1);
        }
        return $.DSPConnection_GetMix(dspconnection, memAddress(volume));
    }

    // --- [ FMOD_DSPConnection_SetMixMatrix ] ---

    /** {@code FMOD_RESULT FMOD_DSPConnection_SetMixMatrix(FMOD_DSPCONNECTION * dspconnection, float * matrix, int outchannels, int inchannels, int inchannel_hop)} */
    public static @NativeType("FMOD_RESULT") int FMOD_DSPConnection_SetMixMatrix(@NativeType("FMOD_DSPCONNECTION *") long dspconnection, @Nullable @NativeType("float *") FloatBuffer matrix, int outchannels, int inchannels, int inchannel_hop) {
        if (CHECKS) {
            checkSafe(matrix, outchannels * (inchannel_hop == 0 ? inchannels : inchannel_hop));
        }
        return $.DSPConnection_SetMixMatrix(dspconnection, memAddressSafe(matrix), outchannels, inchannels, inchannel_hop);
    }

    // --- [ FMOD_DSPConnection_GetMixMatrix ] ---

    /** {@code FMOD_RESULT FMOD_DSPConnection_GetMixMatrix(FMOD_DSPCONNECTION * dspconnection, float * matrix, int * outchannels, int * inchannels, int inchannel_hop)} */
    public static @NativeType("FMOD_RESULT") int FMOD_DSPConnection_GetMixMatrix(@NativeType("FMOD_DSPCONNECTION *") long dspconnection, @Nullable @NativeType("float *") FloatBuffer matrix, @Nullable @NativeType("int *") IntBuffer outchannels, @Nullable @NativeType("int *") IntBuffer inchannels, int inchannel_hop) {
        if (CHECKS) {
            checkSafe(outchannels, 1);
            checkSafe(inchannels, 1);
        }
        return $.DSPConnection_GetMixMatrix(dspconnection, memAddressSafe(matrix), memAddressSafe(outchannels), memAddressSafe(inchannels), inchannel_hop);
    }

    // --- [ FMOD_DSPConnection_GetType ] ---

    /** {@code FMOD_RESULT FMOD_DSPConnection_GetType(FMOD_DSPCONNECTION * dspconnection, FMOD_DSPCONNECTION_TYPE * type)} */
    public static @NativeType("FMOD_RESULT") int FMOD_DSPConnection_GetType(@NativeType("FMOD_DSPCONNECTION *") long dspconnection, @NativeType("FMOD_DSPCONNECTION_TYPE *") IntBuffer type) {
        if (CHECKS) {
            check(type, 1);
        }
        return $.DSPConnection_GetType(dspconnection, memAddress(type));
    }

    // --- [ FMOD_DSPConnection_SetUserData ] ---

    /** {@code FMOD_RESULT FMOD_DSPConnection_SetUserData(FMOD_DSPCONNECTION * dspconnection, void * userdata)} */
    public static @NativeType("FMOD_RESULT") int FMOD_DSPConnection_SetUserData(@NativeType("FMOD_DSPCONNECTION *") long dspconnection, @NativeType("void *") long userdata) {
        return $.DSPConnection_SetUserData(dspconnection, userdata);
    }

    // --- [ FMOD_DSPConnection_GetUserData ] ---

    /** {@code FMOD_RESULT FMOD_DSPConnection_GetUserData(FMOD_DSPCONNECTION * dspconnection, void ** userdata)} */
    public static @NativeType("FMOD_RESULT") int FMOD_DSPConnection_GetUserData(@NativeType("FMOD_DSPCONNECTION *") long dspconnection, @NativeType("void **") PointerBuffer userdata) {
        if (CHECKS) {
            check(userdata, 1);
        }
        return $.DSPConnection_GetUserData(dspconnection, memAddress(userdata));
    }

    // --- [ FMOD_Geometry_Release ] ---

    /** {@code FMOD_RESULT FMOD_Geometry_Release(FMOD_GEOMETRY * geometry)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Geometry_Release(@NativeType("FMOD_GEOMETRY *") long geometry) {
        return $.Geometry_Release(geometry);
    }

    // --- [ FMOD_Geometry_AddPolygon ] ---

    /** {@code FMOD_RESULT FMOD_Geometry_AddPolygon(FMOD_GEOMETRY * geometry, float directocclusion, float reverbocclusion, FMOD_BOOL doublesided, int numvertices, FMOD_VECTOR const * vertices, int * polygonindex)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Geometry_AddPolygon(@NativeType("FMOD_GEOMETRY *") long geometry, float directocclusion, float reverbocclusion, @NativeType("FMOD_BOOL") int doublesided, @NativeType("FMOD_VECTOR const *") FMOD_VECTOR.Buffer vertices, @Nullable @NativeType("int *") IntBuffer polygonindex) {
        if (CHECKS) {
            checkSafe(polygonindex, 1);
        }
        return $.Geometry_AddPolygon(geometry, directocclusion, reverbocclusion, doublesided, vertices.remaining(), vertices.address(), memAddressSafe(polygonindex));
    }

    // --- [ FMOD_Geometry_GetNumPolygons ] ---

    /** {@code FMOD_RESULT FMOD_Geometry_GetNumPolygons(FMOD_GEOMETRY * geometry, int * numpolygons)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Geometry_GetNumPolygons(@NativeType("FMOD_GEOMETRY *") long geometry, @NativeType("int *") IntBuffer numpolygons) {
        if (CHECKS) {
            check(numpolygons, 1);
        }
        return $.Geometry_GetNumPolygons(geometry, memAddress(numpolygons));
    }

    // --- [ FMOD_Geometry_GetMaxPolygons ] ---

    /** {@code FMOD_RESULT FMOD_Geometry_GetMaxPolygons(FMOD_GEOMETRY * geometry, int * maxpolygons, int * maxvertices)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Geometry_GetMaxPolygons(@NativeType("FMOD_GEOMETRY *") long geometry, @Nullable @NativeType("int *") IntBuffer maxpolygons, @Nullable @NativeType("int *") IntBuffer maxvertices) {
        if (CHECKS) {
            checkSafe(maxpolygons, 1);
            checkSafe(maxvertices, 1);
        }
        return $.Geometry_GetMaxPolygons(geometry, memAddressSafe(maxpolygons), memAddressSafe(maxvertices));
    }

    // --- [ FMOD_Geometry_GetPolygonNumVertices ] ---

    /** {@code FMOD_RESULT FMOD_Geometry_GetPolygonNumVertices(FMOD_GEOMETRY * geometry, int index, int * numvertices)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Geometry_GetPolygonNumVertices(@NativeType("FMOD_GEOMETRY *") long geometry, int index, @NativeType("int *") IntBuffer numvertices) {
        if (CHECKS) {
            check(numvertices, 1);
        }
        return $.Geometry_GetPolygonNumVertices(geometry, index, memAddress(numvertices));
    }

    // --- [ FMOD_Geometry_SetPolygonVertex ] ---

    /** {@code FMOD_RESULT FMOD_Geometry_SetPolygonVertex(FMOD_GEOMETRY * geometry, int index, int vertexindex, FMOD_VECTOR const * vertex)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Geometry_SetPolygonVertex(@NativeType("FMOD_GEOMETRY *") long geometry, int index, int vertexindex, @NativeType("FMOD_VECTOR const *") FMOD_VECTOR vertex) {
        return $.Geometry_SetPolygonVertex(geometry, index, vertexindex, vertex.address());
    }

    // --- [ FMOD_Geometry_GetPolygonVertex ] ---

    /** {@code FMOD_RESULT FMOD_Geometry_GetPolygonVertex(FMOD_GEOMETRY * geometry, int index, int vertexindex, FMOD_VECTOR * vertex)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Geometry_GetPolygonVertex(@NativeType("FMOD_GEOMETRY *") long geometry, int index, int vertexindex, @NativeType("FMOD_VECTOR *") FMOD_VECTOR vertex) {
        return $.Geometry_GetPolygonVertex(geometry, index, vertexindex, vertex.address());
    }

    // --- [ FMOD_Geometry_SetPolygonAttributes ] ---

    /** {@code FMOD_RESULT FMOD_Geometry_SetPolygonAttributes(FMOD_GEOMETRY * geometry, int index, float directocclusion, float reverbocclusion, FMOD_BOOL doublesided)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Geometry_SetPolygonAttributes(@NativeType("FMOD_GEOMETRY *") long geometry, int index, float directocclusion, float reverbocclusion, @NativeType("FMOD_BOOL") int doublesided) {
        return $.Geometry_SetPolygonAttributes(geometry, index, directocclusion, reverbocclusion, doublesided);
    }

    // --- [ FMOD_Geometry_GetPolygonAttributes ] ---

    /** {@code FMOD_RESULT FMOD_Geometry_GetPolygonAttributes(FMOD_GEOMETRY * geometry, int index, float * directocclusion, float * reverbocclusion, FMOD_BOOL * doublesided)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Geometry_GetPolygonAttributes(@NativeType("FMOD_GEOMETRY *") long geometry, int index, @Nullable @NativeType("float *") FloatBuffer directocclusion, @Nullable @NativeType("float *") FloatBuffer reverbocclusion, @Nullable @NativeType("FMOD_BOOL *") IntBuffer doublesided) {
        if (CHECKS) {
            checkSafe(directocclusion, 1);
            checkSafe(reverbocclusion, 1);
            checkSafe(doublesided, 1);
        }
        return $.Geometry_GetPolygonAttributes(geometry, index, memAddressSafe(directocclusion), memAddressSafe(reverbocclusion), memAddressSafe(doublesided));
    }

    // --- [ FMOD_Geometry_SetActive ] ---

    /** {@code FMOD_RESULT FMOD_Geometry_SetActive(FMOD_GEOMETRY * geometry, FMOD_BOOL active)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Geometry_SetActive(@NativeType("FMOD_GEOMETRY *") long geometry, @NativeType("FMOD_BOOL") int active) {
        return $.Geometry_SetActive(geometry, active);
    }

    // --- [ FMOD_Geometry_GetActive ] ---

    /** {@code FMOD_RESULT FMOD_Geometry_GetActive(FMOD_GEOMETRY * geometry, FMOD_BOOL * active)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Geometry_GetActive(@NativeType("FMOD_GEOMETRY *") long geometry, @NativeType("FMOD_BOOL *") IntBuffer active) {
        if (CHECKS) {
            check(active, 1);
        }
        return $.Geometry_GetActive(geometry, memAddress(active));
    }

    // --- [ FMOD_Geometry_SetRotation ] ---

    /** {@code FMOD_RESULT FMOD_Geometry_SetRotation(FMOD_GEOMETRY * geometry, FMOD_VECTOR const * forward, FMOD_VECTOR const * up)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Geometry_SetRotation(@NativeType("FMOD_GEOMETRY *") long geometry, @Nullable @NativeType("FMOD_VECTOR const *") FMOD_VECTOR forward, @Nullable @NativeType("FMOD_VECTOR const *") FMOD_VECTOR up) {
        return $.Geometry_SetRotation(geometry, memAddressSafe(forward), memAddressSafe(up));
    }

    // --- [ FMOD_Geometry_GetRotation ] ---

    /** {@code FMOD_RESULT FMOD_Geometry_GetRotation(FMOD_GEOMETRY * geometry, FMOD_VECTOR * forward, FMOD_VECTOR * up)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Geometry_GetRotation(@NativeType("FMOD_GEOMETRY *") long geometry, @Nullable @NativeType("FMOD_VECTOR *") FMOD_VECTOR forward, @Nullable @NativeType("FMOD_VECTOR *") FMOD_VECTOR up) {
        return $.Geometry_GetRotation(geometry, memAddressSafe(forward), memAddressSafe(up));
    }

    // --- [ FMOD_Geometry_SetPosition ] ---

    /** {@code FMOD_RESULT FMOD_Geometry_SetPosition(FMOD_GEOMETRY * geometry, FMOD_VECTOR const * position)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Geometry_SetPosition(@NativeType("FMOD_GEOMETRY *") long geometry, @NativeType("FMOD_VECTOR const *") FMOD_VECTOR position) {
        return $.Geometry_SetPosition(geometry, position.address());
    }

    // --- [ FMOD_Geometry_GetPosition ] ---

    /** {@code FMOD_RESULT FMOD_Geometry_GetPosition(FMOD_GEOMETRY * geometry, FMOD_VECTOR * position)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Geometry_GetPosition(@NativeType("FMOD_GEOMETRY *") long geometry, @NativeType("FMOD_VECTOR *") FMOD_VECTOR position) {
        return $.Geometry_GetPosition(geometry, position.address());
    }

    // --- [ FMOD_Geometry_SetScale ] ---

    /** {@code FMOD_RESULT FMOD_Geometry_SetScale(FMOD_GEOMETRY * geometry, FMOD_VECTOR const * scale)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Geometry_SetScale(@NativeType("FMOD_GEOMETRY *") long geometry, @NativeType("FMOD_VECTOR const *") FMOD_VECTOR scale) {
        return $.Geometry_SetScale(geometry, scale.address());
    }

    // --- [ FMOD_Geometry_GetScale ] ---

    /** {@code FMOD_RESULT FMOD_Geometry_GetScale(FMOD_GEOMETRY * geometry, FMOD_VECTOR * scale)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Geometry_GetScale(@NativeType("FMOD_GEOMETRY *") long geometry, @NativeType("FMOD_VECTOR *") FMOD_VECTOR scale) {
        return $.Geometry_GetScale(geometry, scale.address());
    }

    // --- [ FMOD_Geometry_Save ] ---

    /** {@code FMOD_RESULT FMOD_Geometry_Save(FMOD_GEOMETRY * geometry, void * data, int * datasize)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Geometry_Save(@NativeType("FMOD_GEOMETRY *") long geometry, @Nullable @NativeType("void *") ByteBuffer data, @NativeType("int *") IntBuffer datasize) {
        if (CHECKS) {
            check(datasize, 1);
        }
        return $.Geometry_Save(geometry, memAddressSafe(data), memAddress(datasize));
    }

    // --- [ FMOD_Geometry_SetUserData ] ---

    /** {@code FMOD_RESULT FMOD_Geometry_SetUserData(FMOD_GEOMETRY * geometry, void * userdata)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Geometry_SetUserData(@NativeType("FMOD_GEOMETRY *") long geometry, @NativeType("void *") long userdata) {
        return $.Geometry_SetUserData(geometry, userdata);
    }

    // --- [ FMOD_Geometry_GetUserData ] ---

    /** {@code FMOD_RESULT FMOD_Geometry_GetUserData(FMOD_GEOMETRY * geometry, void ** userdata)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Geometry_GetUserData(@NativeType("FMOD_GEOMETRY *") long geometry, @NativeType("void **") PointerBuffer userdata) {
        if (CHECKS) {
            check(userdata, 1);
        }
        return $.Geometry_GetUserData(geometry, memAddress(userdata));
    }

    // --- [ FMOD_Reverb3D_Release ] ---

    /** {@code FMOD_RESULT FMOD_Reverb3D_Release(FMOD_REVERB3D * reverb3d)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Reverb3D_Release(@NativeType("FMOD_REVERB3D *") long reverb3d) {
        return $.Reverb3D_Release(reverb3d);
    }

    // --- [ FMOD_Reverb3D_Set3DAttributes ] ---

    /** {@code FMOD_RESULT FMOD_Reverb3D_Set3DAttributes(FMOD_REVERB3D * reverb3d, FMOD_VECTOR const * position, float mindistance, float maxdistance)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Reverb3D_Set3DAttributes(@NativeType("FMOD_REVERB3D *") long reverb3d, @Nullable @NativeType("FMOD_VECTOR const *") FMOD_VECTOR position, float mindistance, float maxdistance) {
        return $.Reverb3D_Set3DAttributes(reverb3d, memAddressSafe(position), mindistance, maxdistance);
    }

    // --- [ FMOD_Reverb3D_Get3DAttributes ] ---

    /** {@code FMOD_RESULT FMOD_Reverb3D_Get3DAttributes(FMOD_REVERB3D * reverb3d, FMOD_VECTOR * position, float * mindistance, float * maxdistance)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Reverb3D_Get3DAttributes(@NativeType("FMOD_REVERB3D *") long reverb3d, @Nullable @NativeType("FMOD_VECTOR *") FMOD_VECTOR position, @Nullable @NativeType("float *") FloatBuffer mindistance, @Nullable @NativeType("float *") FloatBuffer maxdistance) {
        if (CHECKS) {
            checkSafe(mindistance, 1);
            checkSafe(maxdistance, 1);
        }
        return $.Reverb3D_Get3DAttributes(reverb3d, memAddressSafe(position), memAddressSafe(mindistance), memAddressSafe(maxdistance));
    }

    // --- [ FMOD_Reverb3D_SetProperties ] ---

    /** {@code FMOD_RESULT FMOD_Reverb3D_SetProperties(FMOD_REVERB3D * reverb3d, FMOD_REVERB_PROPERTIES const * properties)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Reverb3D_SetProperties(@NativeType("FMOD_REVERB3D *") long reverb3d, @NativeType("FMOD_REVERB_PROPERTIES const *") FMOD_REVERB_PROPERTIES properties) {
        return $.Reverb3D_SetProperties(reverb3d, properties.address());
    }

    // --- [ FMOD_Reverb3D_GetProperties ] ---

    /** {@code FMOD_RESULT FMOD_Reverb3D_GetProperties(FMOD_REVERB3D * reverb3d, FMOD_REVERB_PROPERTIES * properties)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Reverb3D_GetProperties(@NativeType("FMOD_REVERB3D *") long reverb3d, @NativeType("FMOD_REVERB_PROPERTIES *") FMOD_REVERB_PROPERTIES properties) {
        return $.Reverb3D_GetProperties(reverb3d, properties.address());
    }

    // --- [ FMOD_Reverb3D_SetActive ] ---

    /** {@code FMOD_RESULT FMOD_Reverb3D_SetActive(FMOD_REVERB3D * reverb3d, FMOD_BOOL active)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Reverb3D_SetActive(@NativeType("FMOD_REVERB3D *") long reverb3d, @NativeType("FMOD_BOOL") int active) {
        return $.Reverb3D_SetActive(reverb3d, active);
    }

    // --- [ FMOD_Reverb3D_GetActive ] ---

    /** {@code FMOD_RESULT FMOD_Reverb3D_GetActive(FMOD_REVERB3D * reverb3d, FMOD_BOOL * active)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Reverb3D_GetActive(@NativeType("FMOD_REVERB3D *") long reverb3d, @NativeType("FMOD_BOOL *") IntBuffer active) {
        if (CHECKS) {
            check(active, 1);
        }
        return $.Reverb3D_GetActive(reverb3d, memAddress(active));
    }

    // --- [ FMOD_Reverb3D_SetUserData ] ---

    /** {@code FMOD_RESULT FMOD_Reverb3D_SetUserData(FMOD_REVERB3D * reverb3d, void * userdata)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Reverb3D_SetUserData(@NativeType("FMOD_REVERB3D *") long reverb3d, @NativeType("void *") long userdata) {
        return $.Reverb3D_SetUserData(reverb3d, userdata);
    }

    // --- [ FMOD_Reverb3D_GetUserData ] ---

    /** {@code FMOD_RESULT FMOD_Reverb3D_GetUserData(FMOD_REVERB3D * reverb3d, void ** userdata)} */
    public static @NativeType("FMOD_RESULT") int FMOD_Reverb3D_GetUserData(@NativeType("FMOD_REVERB3D *") long reverb3d, @NativeType("void **") PointerBuffer userdata) {
        if (CHECKS) {
            check(userdata, 1);
        }
        return $.Reverb3D_GetUserData(reverb3d, memAddress(userdata));
    }

    public static String FMOD_ErrorString(@NativeType("FMOD_RESULT") int errcode) {
        return switch (errcode) {
            case FMOD_OK                             -> "No errors.";
            case FMOD_ERR_BADCOMMAND                 -> "Tried to call a function on a data type that does not allow this type of functionality (ie calling Sound::lock on a streaming sound).";
            case FMOD_ERR_CHANNEL_ALLOC              -> "Error trying to allocate a channel.";
            case FMOD_ERR_CHANNEL_STOLEN             -> "The specified channel has been reused to play another sound.";
            case FMOD_ERR_DMA                        -> "DMA Failure.  See debug output for more information.";
            case FMOD_ERR_DSP_CONNECTION             -> "DSP connection error.  Connection possibly caused a cyclic dependency or connected dsps with incompatible buffer counts.";
            case FMOD_ERR_DSP_DONTPROCESS            -> "DSP return code from a DSP process query callback.  Tells mixer not to call the process callback and therefore not consume CPU.  Use this to optimize the DSP graph.";
            case FMOD_ERR_DSP_FORMAT                 -> "DSP Format error.  A DSP unit may have attempted to connect to this network with the wrong format, or a matrix may have been set with the wrong size if the target unit has a specified channel map.";
            case FMOD_ERR_DSP_INUSE                  -> "DSP is already in the mixer's DSP network. It must be removed before being reinserted or released.";
            case FMOD_ERR_DSP_NOTFOUND               -> "DSP connection error.  Couldn't find the DSP unit specified.";
            case FMOD_ERR_DSP_RESERVED               -> "DSP operation error.  Cannot perform operation on this DSP as it is reserved by the system.";
            case FMOD_ERR_DSP_SILENCE                -> "DSP return code from a DSP process query callback.  Tells mixer silence would be produced from read, so go idle and not consume CPU.  Use this to optimize the DSP graph.";
            case FMOD_ERR_DSP_TYPE                   -> "DSP operation cannot be performed on a DSP of this type.";
            case FMOD_ERR_FILE_BAD                   -> "Error loading file.";
            case FMOD_ERR_FILE_COULDNOTSEEK          -> "Couldn't perform seek operation.  This is a limitation of the medium (ie netstreams) or the file format.";
            case FMOD_ERR_FILE_DISKEJECTED           -> "Media was ejected while reading.";
            case FMOD_ERR_FILE_EOF                   -> "End of file unexpectedly reached while trying to read essential data (truncated?).";
            case FMOD_ERR_FILE_ENDOFDATA             -> "End of current chunk reached while trying to read data.";
            case FMOD_ERR_FILE_NOTFOUND              -> "File not found.";
            case FMOD_ERR_FORMAT                     -> "Unsupported file or audio format.";
            case FMOD_ERR_HEADER_MISMATCH            -> "There is a version mismatch between the FMOD header and either the FMOD Studio library or the FMOD Low Level library.";
            case FMOD_ERR_HTTP                       -> "A HTTP error occurred. This is a catch-all for HTTP errors not listed elsewhere.";
            case FMOD_ERR_HTTP_ACCESS                -> "The specified resource requires authentication or is forbidden.";
            case FMOD_ERR_HTTP_PROXY_AUTH            -> "Proxy authentication is required to access the specified resource.";
            case FMOD_ERR_HTTP_SERVER_ERROR          -> "A HTTP server error occurred.";
            case FMOD_ERR_HTTP_TIMEOUT               -> "The HTTP request timed out.";
            case FMOD_ERR_INITIALIZATION             -> "FMOD was not initialized correctly to support this function.";
            case FMOD_ERR_INITIALIZED                -> "Cannot call this command after System::init.";
            case FMOD_ERR_INTERNAL                   -> "An error occured in the FMOD system. Use the logging version of FMOD for more information.";
            case FMOD_ERR_INVALID_FLOAT              -> "Value passed in was a NaN, Inf or denormalized float.";
            case FMOD_ERR_INVALID_HANDLE             -> "An invalid object handle was used.";
            case FMOD_ERR_INVALID_PARAM              -> "An invalid parameter was passed to this function.";
            case FMOD_ERR_INVALID_POSITION           -> "An invalid seek position was passed to this function.";
            case FMOD_ERR_INVALID_SPEAKER            -> "An invalid speaker was passed to this function based on the current speaker mode.";
            case FMOD_ERR_INVALID_SYNCPOINT          -> "The syncpoint did not come from this sound handle.";
            case FMOD_ERR_INVALID_THREAD             -> "Tried to call a function on a thread that is not supported.";
            case FMOD_ERR_INVALID_VECTOR             -> "The vectors passed in are not unit length, or perpendicular.";
            case FMOD_ERR_MAXAUDIBLE                 -> "Reached maximum audible playback count for this sound's soundgroup.";
            case FMOD_ERR_MEMORY                     -> "Not enough memory or resources.";
            case FMOD_ERR_MEMORY_CANTPOINT           -> "Can't use FMOD_OPENMEMORY_POINT on non PCM source data, or non mp3/xma/adpcm data if FMOD_CREATECOMPRESSEDSAMPLE was used.";
            case FMOD_ERR_NEEDS3D                    -> "Tried to call a command on a 2d sound when the command was meant for 3d sound.";
            case FMOD_ERR_NEEDSHARDWARE              -> "Tried to use a feature that requires hardware support.";
            case FMOD_ERR_NET_CONNECT                -> "Couldn't connect to the specified host.";
            case FMOD_ERR_NET_SOCKET_ERROR           -> "A socket error occurred.  This is a catch-all for socket-related errors not listed elsewhere.";
            case FMOD_ERR_NET_URL                    -> "The specified URL couldn't be resolved.";
            case FMOD_ERR_NET_WOULD_BLOCK            -> "Operation on a non-blocking socket could not complete immediately.";
            case FMOD_ERR_NOTREADY                   -> "Operation could not be performed because specified sound/DSP connection is not ready.";
            case FMOD_ERR_OUTPUT_ALLOCATED           -> "Error initializing output device, but more specifically, the output device is already in use and cannot be reused.";
            case FMOD_ERR_OUTPUT_CREATEBUFFER        -> "Error creating hardware sound buffer.";
            case FMOD_ERR_OUTPUT_DRIVERCALL          -> "A call to a standard soundcard driver failed, which could possibly mean a bug in the driver or resources were missing or exhausted.";
            case FMOD_ERR_OUTPUT_FORMAT              -> "Soundcard does not support the specified format.";
            case FMOD_ERR_OUTPUT_INIT                -> "Error initializing output device.";
            case FMOD_ERR_OUTPUT_NODRIVERS           -> "The output device has no drivers installed.  If pre-init, FMOD_OUTPUT_NOSOUND is selected as the output mode.  If post-init, the function just fails.";
            case FMOD_ERR_PLUGIN                     -> "An unspecified error has been returned from a plugin.";
            case FMOD_ERR_PLUGIN_MISSING             -> "A requested output, dsp unit type or codec was not available.";
            case FMOD_ERR_PLUGIN_RESOURCE            -> "A resource that the plugin requires cannot be allocated or found. (ie the DLS file for MIDI playback)";
            case FMOD_ERR_PLUGIN_VERSION             -> "A plugin was built with an unsupported SDK version.";
            case FMOD_ERR_RECORD                     -> "An error occurred trying to initialize the recording device.";
            case FMOD_ERR_REVERB_CHANNELGROUP        -> "Reverb properties cannot be set on this channel because a parent channelgroup owns the reverb connection.";
            case FMOD_ERR_REVERB_INSTANCE            -> "Specified instance in FMOD_REVERB_PROPERTIES couldn't be set. Most likely because it is an invalid instance number or the reverb doesn't exist.";
            case FMOD_ERR_SUBSOUNDS                  -> "The error occurred because the sound referenced contains subsounds when it shouldn't have, or it doesn't contain subsounds when it should have.  The operation may also not be able to be performed on a parent sound.";
            case FMOD_ERR_SUBSOUND_ALLOCATED         -> "This subsound is already being used by another sound, you cannot have more than one parent to a sound.  Null out the other parent's entry first.";
            case FMOD_ERR_SUBSOUND_CANTMOVE          -> "Shared subsounds cannot be replaced or moved from their parent stream, such as when the parent stream is an FSB file.";
            case FMOD_ERR_TAGNOTFOUND                -> "The specified tag could not be found or there are no tags.";
            case FMOD_ERR_TOOMANYCHANNELS            -> "The sound created exceeds the allowable input channel count.  This can be increased using the 'maxinputchannels' parameter in System::setSoftwareFormat.";
            case FMOD_ERR_TRUNCATED                  -> "The retrieved string is too long to fit in the supplied buffer and has been truncated.";
            case FMOD_ERR_UNIMPLEMENTED              -> "Something in FMOD hasn't been implemented when it should be. Contact support.";
            case FMOD_ERR_UNINITIALIZED              -> "This command failed because System::init or System::setDriver was not called.";
            case FMOD_ERR_UNSUPPORTED                -> "A command issued was not supported by this object.  Possibly a plugin without certain callbacks specified.";
            case FMOD_ERR_VERSION                    -> "The version number of this file format is not supported.";
            case FMOD_ERR_EVENT_ALREADY_LOADED       -> "The specified bank has already been loaded.";
            case FMOD_ERR_EVENT_LIVEUPDATE_BUSY      -> "The live update connection failed due to the game already being connected.";
            case FMOD_ERR_EVENT_LIVEUPDATE_MISMATCH  -> "The live update connection failed due to the game data being out of sync with the tool.";
            case FMOD_ERR_EVENT_LIVEUPDATE_TIMEOUT   -> "The live update connection timed out.";
            case FMOD_ERR_EVENT_NOTFOUND             -> "The requested event, parameter, bus or vca could not be found.";
            case FMOD_ERR_STUDIO_UNINITIALIZED       -> "The Studio::System object is not yet initialized.";
            case FMOD_ERR_STUDIO_NOT_LOADED          -> "The specified resource is not loaded, so it can't be unloaded.";
            case FMOD_ERR_INVALID_STRING             -> "An invalid string was passed to this function.";
            case FMOD_ERR_ALREADY_LOCKED             -> "The specified resource is already locked.";
            case FMOD_ERR_NOT_LOCKED                 -> "The specified resource is not locked, so it can't be unlocked.";
            case FMOD_ERR_RECORD_DISCONNECTED        -> "The specified recording driver has been disconnected.";
            case FMOD_ERR_TOOMANYSAMPLES             -> "The length provided exceeds the allowable limit.";
            default                                  -> "Unknown error.";
        };
    }

}