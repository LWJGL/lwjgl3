/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.util.remotery;

import org.jspecify.annotations.*;

import java.lang.foreign.*;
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

public class Remotery {

    static final class LazyInit {
        static final FFMConfig BINDER_CONFIG = ffmConfigBuilder(MethodHandles.lookup()).build();
    }

    private static final SharedLibrary REMOTERY = Library.loadNative(Remotery.class, "org.lwjgl.remotery", Configuration.REMOTERY_LIBRARY_NAME.get(Platform.mapLibraryNameBundled("lwjgl_remotery")), true);

    static final FFMConfig LIBRARY_CONFIG = apiGetFFMConfig(REMOTERY, LazyInit.BINDER_CONFIG);

    public static final Binding $ = ffmGenerate(Binding.class, LIBRARY_CONFIG);

    @FFMPrefix("rmt_")
    public interface Binding {
        @FFMPointer long GetLastErrorMessage();
        @FFMName("_rmt_Settings")
        @FFMPointer long Settings();
        @FFMName("_rmt_CreateGlobalInstance")
        int CreateGlobalInstance(@FFMPointer long remotery);
        @FFMName("_rmt_DestroyGlobalInstance")
        void DestroyGlobalInstance(@FFMPointer long remotery);
        @FFMName("_rmt_SetGlobalInstance")
        void SetGlobalInstance(@FFMPointer long remotery);
        @FFMName("_rmt_GetGlobalInstance")
        @FFMPointer long GetGlobalInstance();
        @FFMName("_rmt_SetCurrentThreadName")
        void SetCurrentThreadName(@FFMPointer long thread_name);
        @FFMName("_rmt_LogText")
        void LogText(@FFMPointer long text);
        @FFMName("_rmt_BeginCPUSample")
        void BeginCPUSample(@FFMPointer long name, @FFMUnsigned int flags, @FFMNullable @FFMPointer long hash_cache);
        @FFMName("_rmt_EndCPUSample")
        void EndCPUSample();
        @FFMName("_rmt_MarkFrame")
        int MarkFrame();
        @FFMName("_rmt_PropertySnapshotAll")
        int PropertySnapshotAll();
        @FFMName("_rmt_PropertyFrameResetAll")
        void PropertyFrameResetAll();
        @FFMName("_rmt_IterateChildren")
        void IterateChildren(@FFMPointer long iter, @FFMNullable @FFMPointer long sample);
        @FFMName("_rmt_IterateNext")
        @FFMBooleanInt boolean IterateNext(@FFMPointer long iter);
        @FFMName("_rmt_SampleTreeGetThreadName")
        @FFMPointer long SampleTreeGetThreadName(@FFMPointer long sample_tree);
        @FFMName("_rmt_SampleTreeGetRootSample")
        @FFMPointer long SampleTreeGetRootSample(@FFMPointer long sample_tree);
        @FFMName("_rmt_SampleGetName")
        @FFMPointer long SampleGetName(@FFMPointer long sample);
        @FFMName("_rmt_SampleGetNameHash")
        int SampleGetNameHash(@FFMPointer long sample);
        @FFMName("_rmt_SampleGetCallCount")
        int SampleGetCallCount(@FFMPointer long sample);
        @FFMName("_rmt_SampleGetStart")
        long SampleGetStart(@FFMPointer long sample);
        @FFMName("_rmt_SampleGetTime")
        long SampleGetTime(@FFMPointer long sample);
        @FFMName("_rmt_SampleGetSelfTime")
        long SampleGetSelfTime(@FFMPointer long sample);
        @FFMName("_rmt_SampleGetColour")
        void SampleGetColour(@FFMPointer long sample, @FFMPointer long r, @FFMPointer long g, @FFMPointer long b);
        @FFMName("_rmt_SampleGetType")
        int SampleGetType(@FFMPointer long sample);
        @FFMName("_rmt_PropertyIterateChildren")
        void PropertyIterateChildren(@FFMPointer long iter, @FFMNullable @FFMPointer long sample);
        @FFMName("_rmt_PropertyIterateNext")
        @FFMBooleanInt boolean PropertyIterateNext(@FFMPointer long iter);
        @FFMName("_rmt_PropertyGetType")
        int PropertyGetType(@FFMPointer long property);
        @FFMName("_rmt_PropertyGetNameHash")
        int PropertyGetNameHash(@FFMPointer long property);
        @FFMName("_rmt_PropertyGetName")
        @FFMPointer long PropertyGetName(@FFMPointer long property);
        @FFMName("_rmt_PropertyGetDescription")
        @FFMPointer long PropertyGetDescription(@FFMPointer long property);
        @FFMName("_rmt_PropertyGetValue")
        @FFMByValue RMTPropertyValue.FFM PropertyGetValue(SegmentAllocator __allocator, @FFMPointer long property);
        @FFMName("_rmt_PropertySetValue")
        void PropertySetValue(@FFMPointer long property);
        @FFMName("_rmt_PropertyAddValue")
        void PropertyAddValue(@FFMPointer long property, @FFMByValue RMTPropertyValue.FFM add_value);
        @FFMName("_rmt_HashString32")
        int HashString32(@FFMPointer long s, int len, @FFMUnsigned int seed);
    }

    /** Returns the remotery {@link SharedLibrary}. */
    public static SharedLibrary getLibrary() {
        return REMOTERY;
    }

    public static final int RMT_TRUE = 1;

    public static final int RMT_FALSE = 0;

    public static final int
        RMT_SampleType_CPU    = 0,
        RMT_SampleType_CUDA   = 1,
        RMT_SampleType_D3D11  = 2,
        RMT_SampleType_D3D12  = 3,
        RMT_SampleType_OpenGL = 4,
        RMT_SampleType_Metal  = 5,
        RMT_SampleType_Vulkan = 6,
        RMT_SampleType_Count  = 7;

    public static final int
        RMT_ERROR_NONE                            = 0,
        RMT_ERROR_RECURSIVE_SAMPLE                = 1,
        RMT_ERROR_UNKNOWN                         = 2,
        RMT_ERROR_INVALID_INPUT                   = 3,
        RMT_ERROR_RESOURCE_CREATE_FAIL            = 4,
        RMT_ERROR_RESOURCE_ACCESS_FAIL            = 5,
        RMT_ERROR_TIMEOUT                         = 6,
        RMT_ERROR_MALLOC_FAIL                     = 7,
        RMT_ERROR_TLS_ALLOC_FAIL                  = 8,
        RMT_ERROR_VIRTUAL_MEMORY_BUFFER_FAIL      = 9,
        RMT_ERROR_CREATE_THREAD_FAIL              = 10,
        RMT_ERROR_OPEN_THREAD_HANDLE_FAIL         = 11,
        RMT_ERROR_SOCKET_INVALID_POLL             = 12,
        RMT_ERROR_SOCKET_SELECT_FAIL              = 13,
        RMT_ERROR_SOCKET_POLL_ERRORS              = 14,
        RMT_ERROR_SOCKET_SEND_FAIL                = 15,
        RMT_ERROR_SOCKET_RECV_NO_DATA             = 16,
        RMT_ERROR_SOCKET_RECV_TIMEOUT             = 17,
        RMT_ERROR_SOCKET_RECV_FAILED              = 18,
        RMT_ERROR_WEBSOCKET_HANDSHAKE_NOT_GET     = 19,
        RMT_ERROR_WEBSOCKET_HANDSHAKE_NO_VERSION  = 20,
        RMT_ERROR_WEBSOCKET_HANDSHAKE_BAD_VERSION = 21,
        RMT_ERROR_WEBSOCKET_HANDSHAKE_NO_HOST     = 22,
        RMT_ERROR_WEBSOCKET_HANDSHAKE_BAD_HOST    = 23,
        RMT_ERROR_WEBSOCKET_HANDSHAKE_NO_KEY      = 24,
        RMT_ERROR_WEBSOCKET_HANDSHAKE_BAD_KEY     = 25,
        RMT_ERROR_WEBSOCKET_HANDSHAKE_STRING_FAIL = 26,
        RMT_ERROR_WEBSOCKET_DISCONNECTED          = 27,
        RMT_ERROR_WEBSOCKET_BAD_FRAME_HEADER      = 28,
        RMT_ERROR_WEBSOCKET_BAD_FRAME_HEADER_SIZE = 29,
        RMT_ERROR_WEBSOCKET_BAD_FRAME_HEADER_MASK = 30,
        RMT_ERROR_WEBSOCKET_RECEIVE_TIMEOUT       = 31,
        RMT_ERROR_REMOTERY_NOT_CREATED            = 32,
        RMT_ERROR_SEND_ON_INCOMPLETE_PROFILE      = 33,
        RMT_ERROR_CUDA_DEINITIALIZED              = 34,
        RMT_ERROR_CUDA_NOT_INITIALIZED            = 35,
        RMT_ERROR_CUDA_INVALID_CONTEXT            = 36,
        RMT_ERROR_CUDA_INVALID_VALUE              = 37,
        RMT_ERROR_CUDA_INVALID_HANDLE             = 38,
        RMT_ERROR_CUDA_OUT_OF_MEMORY              = 39,
        RMT_ERROR_ERROR_NOT_READY                 = 40,
        RMT_ERROR_D3D11_FAILED_TO_CREATE_QUERY    = 41,
        RMT_ERROR_OPENGL_ERROR                    = 42,
        RMT_ERROR_CUDA_UNKNOWN                    = 43;

    public static final int
        RMT_PropertyFlags_NoFlags    = 0,
        RMT_PropertyFlags_FrameReset = 1;

    public static final int
        RMT_PropertyType_rmtGroup = 0,
        RMT_PropertyType_rmtBool  = 1,
        RMT_PropertyType_rmtS32   = 2,
        RMT_PropertyType_rmtU32   = 3,
        RMT_PropertyType_rmtF32   = 4,
        RMT_PropertyType_rmtS64   = 5,
        RMT_PropertyType_rmtU64   = 6,
        RMT_PropertyType_rmtF64   = 7;

    public static final int
        RMTSF_None        = 0,
        RMTSF_Aggregate   = 1,
        RMTSF_Recursive   = 2,
        RMTSF_Root        = 4,
        RMTSF_SendOnClose = 8;

    protected Remotery() {
        throw new UnsupportedOperationException();
    }

    // --- [ rmt_GetLastErrorMessage ] ---

    /** {@code rmtPStr rmt_GetLastErrorMessage(void)} */
    public static @Nullable @NativeType("rmtPStr") String rmt_GetLastErrorMessage() {
        var __result = $.GetLastErrorMessage();
        return memUTF8Safe(__result);
    }

    // --- [ rmt_Settings ] ---

    /** {@code rmtSettings * rmt_Settings(void)} */
    public static @Nullable @NativeType("rmtSettings *") RMTSettings rmt_Settings() {
        var __result = $.Settings();
        return RMTSettings.createSafe(__result);
    }

    // --- [ rmt_CreateGlobalInstance ] ---

    /** {@code rmtError rmt_CreateGlobalInstance(Remotery ** remotery)} */
    public static @NativeType("rmtError") int rmt_CreateGlobalInstance(@NativeType("Remotery **") PointerBuffer remotery) {
        if (CHECKS) {
            check(remotery, 1);
        }
        return $.CreateGlobalInstance(memAddress(remotery));
    }

    // --- [ rmt_DestroyGlobalInstance ] ---

    /** {@code void rmt_DestroyGlobalInstance(Remotery * remotery)} */
    public static void rmt_DestroyGlobalInstance(@NativeType("Remotery *") long remotery) {
        $.DestroyGlobalInstance(remotery);
    }

    // --- [ rmt_SetGlobalInstance ] ---

    /** {@code void rmt_SetGlobalInstance(Remotery * remotery)} */
    public static void rmt_SetGlobalInstance(@NativeType("Remotery *") long remotery) {
        $.SetGlobalInstance(remotery);
    }

    // --- [ rmt_GetGlobalInstance ] ---

    /** {@code Remotery * rmt_GetGlobalInstance(void)} */
    public static @NativeType("Remotery *") long rmt_GetGlobalInstance() {
        return $.GetGlobalInstance();
    }

    // --- [ rmt_SetCurrentThreadName ] ---

    /** {@code void rmt_SetCurrentThreadName(rmtPStr thread_name)} */
    public static void rmt_SetCurrentThreadName(@NativeType("rmtPStr") ByteBuffer thread_name) {
        if (CHECKS) {
            checkNT1(thread_name);
        }
        $.SetCurrentThreadName(memAddress(thread_name));
    }

    /** {@code void rmt_SetCurrentThreadName(rmtPStr thread_name)} */
    public static void rmt_SetCurrentThreadName(@NativeType("rmtPStr") CharSequence thread_name) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(thread_name, true);
            var thread_nameEncoded = stack.getPointerAddress();
            $.SetCurrentThreadName(thread_nameEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ rmt_LogText ] ---

    /** {@code void rmt_LogText(rmtPStr text)} */
    public static void rmt_LogText(@NativeType("rmtPStr") ByteBuffer text) {
        if (CHECKS) {
            checkNT1(text);
        }
        $.LogText(memAddress(text));
    }

    /** {@code void rmt_LogText(rmtPStr text)} */
    public static void rmt_LogText(@NativeType("rmtPStr") CharSequence text) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(text, true);
            var textEncoded = stack.getPointerAddress();
            $.LogText(textEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ rmt_BeginCPUSample ] ---

    /** {@code void rmt_BeginCPUSample(rmtPStr name, rmtU32 flags, rmtU32 * hash_cache)} */
    public static void rmt_BeginCPUSample(@NativeType("rmtPStr") ByteBuffer name, @NativeType("rmtU32") int flags, @Nullable @NativeType("rmtU32 *") IntBuffer hash_cache) {
        if (CHECKS) {
            checkNT1(name);
            checkSafe(hash_cache, 1);
        }
        $.BeginCPUSample(memAddress(name), flags, memAddressSafe(hash_cache));
    }

    /** {@code void rmt_BeginCPUSample(rmtPStr name, rmtU32 flags, rmtU32 * hash_cache)} */
    public static void rmt_BeginCPUSample(@NativeType("rmtPStr") CharSequence name, @NativeType("rmtU32") int flags, @Nullable @NativeType("rmtU32 *") IntBuffer hash_cache) {
        if (CHECKS) {
            checkSafe(hash_cache, 1);
        }
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(name, true);
            var nameEncoded = stack.getPointerAddress();
            $.BeginCPUSample(nameEncoded, flags, memAddressSafe(hash_cache));
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ rmt_EndCPUSample ] ---

    /** {@code void rmt_EndCPUSample(void)} */
    public static void rmt_EndCPUSample() {
        $.EndCPUSample();
    }

    // --- [ rmt_MarkFrame ] ---

    /** {@code rmtError rmt_MarkFrame(void)} */
    public static @NativeType("rmtError") int rmt_MarkFrame() {
        return $.MarkFrame();
    }

    // --- [ rmt_PropertySnapshotAll ] ---

    /** {@code rmtError rmt_PropertySnapshotAll(void)} */
    public static @NativeType("rmtError") int rmt_PropertySnapshotAll() {
        return $.PropertySnapshotAll();
    }

    // --- [ rmt_PropertyFrameResetAll ] ---

    /** {@code void rmt_PropertyFrameResetAll(void)} */
    public static void rmt_PropertyFrameResetAll() {
        $.PropertyFrameResetAll();
    }

    // --- [ rmt_IterateChildren ] ---

    /** {@code void rmt_IterateChildren(rmtSampleIterator * iter, rmtSample * sample)} */
    public static void rmt_IterateChildren(@NativeType("rmtSampleIterator *") RMTSampleIterator iter, @NativeType("rmtSample *") long sample) {
        $.IterateChildren(iter.address(), sample);
    }

    // --- [ rmt_IterateNext ] ---

    /** {@code rmtBool rmt_IterateNext(rmtSampleIterator * iter)} */
    public static @NativeType("rmtBool") boolean rmt_IterateNext(@NativeType("rmtSampleIterator *") RMTSampleIterator iter) {
        return $.IterateNext(iter.address());
    }

    // --- [ rmt_SampleTreeGetThreadName ] ---

    /** {@code char const * rmt_SampleTreeGetThreadName(rmtSampleTree * sample_tree)} */
    public static @Nullable @NativeType("char const *") String rmt_SampleTreeGetThreadName(@NativeType("rmtSampleTree *") long sample_tree) {
        var __result = $.SampleTreeGetThreadName(sample_tree);
        return memUTF8Safe(__result);
    }

    // --- [ rmt_SampleTreeGetRootSample ] ---

    /** {@code rmtSample * rmt_SampleTreeGetRootSample(rmtSampleTree * sample_tree)} */
    public static @NativeType("rmtSample *") long rmt_SampleTreeGetRootSample(@NativeType("rmtSampleTree *") long sample_tree) {
        return $.SampleTreeGetRootSample(sample_tree);
    }

    // --- [ rmt_SampleGetName ] ---

    /** {@code char const * rmt_SampleGetName(rmtSample * sample)} */
    public static @Nullable @NativeType("char const *") String rmt_SampleGetName(@NativeType("rmtSample *") long sample) {
        var __result = $.SampleGetName(sample);
        return memUTF8Safe(__result);
    }

    // --- [ rmt_SampleGetNameHash ] ---

    /** {@code rmtU32 rmt_SampleGetNameHash(rmtSample * sample)} */
    public static @NativeType("rmtU32") int rmt_SampleGetNameHash(@NativeType("rmtSample *") long sample) {
        return $.SampleGetNameHash(sample);
    }

    // --- [ rmt_SampleGetCallCount ] ---

    /** {@code rmtU32 rmt_SampleGetCallCount(rmtSample * sample)} */
    public static @NativeType("rmtU32") int rmt_SampleGetCallCount(@NativeType("rmtSample *") long sample) {
        return $.SampleGetCallCount(sample);
    }

    // --- [ rmt_SampleGetStart ] ---

    /** {@code rmtU64 rmt_SampleGetStart(rmtSample * sample)} */
    public static @NativeType("rmtU64") long rmt_SampleGetStart(@NativeType("rmtSample *") long sample) {
        return $.SampleGetStart(sample);
    }

    // --- [ rmt_SampleGetTime ] ---

    /** {@code rmtU64 rmt_SampleGetTime(rmtSample * sample)} */
    public static @NativeType("rmtU64") long rmt_SampleGetTime(@NativeType("rmtSample *") long sample) {
        return $.SampleGetTime(sample);
    }

    // --- [ rmt_SampleGetSelfTime ] ---

    /** {@code rmtU64 rmt_SampleGetSelfTime(rmtSample * sample)} */
    public static @NativeType("rmtU64") long rmt_SampleGetSelfTime(@NativeType("rmtSample *") long sample) {
        return $.SampleGetSelfTime(sample);
    }

    // --- [ rmt_SampleGetColour ] ---

    /** {@code void rmt_SampleGetColour(rmtSample * sample, rmtU8 * r, rmtU8 * g, rmtU8 * b)} */
    public static void rmt_SampleGetColour(@NativeType("rmtSample *") long sample, @NativeType("rmtU8 *") ByteBuffer r, @NativeType("rmtU8 *") ByteBuffer g, @NativeType("rmtU8 *") ByteBuffer b) {
        if (CHECKS) {
            check(r, 1);
            check(g, 1);
            check(b, 1);
        }
        $.SampleGetColour(sample, memAddress(r), memAddress(g), memAddress(b));
    }

    // --- [ rmt_SampleGetType ] ---

    /** {@code rmtSampleType rmt_SampleGetType(rmtSample * sample)} */
    public static @NativeType("rmtSampleType") int rmt_SampleGetType(@NativeType("rmtSample *") long sample) {
        return $.SampleGetType(sample);
    }

    // --- [ rmt_PropertyIterateChildren ] ---

    /** {@code void rmt_PropertyIterateChildren(rmtPropertyIterator * iter, rmtProperty * sample)} */
    public static void rmt_PropertyIterateChildren(@NativeType("rmtPropertyIterator *") RMTPropertyIterator iter, @Nullable @NativeType("rmtProperty *") RMTProperty sample) {
        $.PropertyIterateChildren(iter.address(), memAddressSafe(sample));
    }

    // --- [ rmt_PropertyIterateNext ] ---

    /** {@code rmtBool rmt_PropertyIterateNext(rmtPropertyIterator * iter)} */
    public static @NativeType("rmtBool") boolean rmt_PropertyIterateNext(@NativeType("rmtPropertyIterator *") RMTPropertyIterator iter) {
        return $.PropertyIterateNext(iter.address());
    }

    // --- [ rmt_PropertyGetType ] ---

    /** {@code rmtPropertyType rmt_PropertyGetType(rmtProperty * property)} */
    public static @NativeType("rmtPropertyType") int rmt_PropertyGetType(@NativeType("rmtProperty *") RMTProperty property) {
        return $.PropertyGetType(property.address());
    }

    // --- [ rmt_PropertyGetNameHash ] ---

    /** {@code rmtU32 rmt_PropertyGetNameHash(rmtProperty * property)} */
    public static @NativeType("rmtU32") int rmt_PropertyGetNameHash(@NativeType("rmtProperty *") RMTProperty property) {
        return $.PropertyGetNameHash(property.address());
    }

    // --- [ rmt_PropertyGetName ] ---

    /** {@code char const * rmt_PropertyGetName(rmtProperty * property)} */
    public static @Nullable @NativeType("char const *") String rmt_PropertyGetName(@NativeType("rmtProperty *") RMTProperty property) {
        var __result = $.PropertyGetName(property.address());
        return memUTF8Safe(__result);
    }

    // --- [ rmt_PropertyGetDescription ] ---

    /** {@code char const * rmt_PropertyGetDescription(rmtProperty * property)} */
    public static @Nullable @NativeType("char const *") String rmt_PropertyGetDescription(@NativeType("rmtProperty *") RMTProperty property) {
        var __result = $.PropertyGetDescription(property.address());
        return memUTF8Safe(__result);
    }

    // --- [ rmt_PropertyGetValue ] ---

    /** {@code rmtPropertyValue rmt_PropertyGetValue(rmtProperty * property)} */
    public static void nrmt_PropertyGetValue(long property, long __result) {
        $.PropertyGetValue((__size, _) -> MemorySegment.ofAddress(__result).reinterpret(__size), property);
    }

    /** {@code rmtPropertyValue rmt_PropertyGetValue(rmtProperty * property)} */
    public static @NativeType("rmtPropertyValue") RMTPropertyValue rmt_PropertyGetValue(@NativeType("rmtProperty *") RMTProperty property, @NativeType("rmtPropertyValue") RMTPropertyValue __result) {
        nrmt_PropertyGetValue(property.address(), __result.address());
        return __result;
    }

    // --- [ rmt_PropertySetValue ] ---

    /** {@code void rmt_PropertySetValue(rmtProperty * property)} */
    public static void rmt_PropertySetValue(@NativeType("rmtProperty *") RMTProperty property) {
        $.PropertySetValue(property.address());
    }

    // --- [ rmt_PropertyAddValue ] ---

    /** {@code void rmt_PropertyAddValue(rmtProperty * property, rmtPropertyValue add_value)} */
    public static void nrmt_PropertyAddValue(long property, long add_value) {
        $.PropertyAddValue(property, RMTPropertyValue.$.ofAddress(add_value));
    }

    /** {@code void rmt_PropertyAddValue(rmtProperty * property, rmtPropertyValue add_value)} */
    public static void rmt_PropertyAddValue(@NativeType("rmtProperty *") RMTProperty property, @NativeType("rmtPropertyValue") RMTPropertyValue add_value) {
        nrmt_PropertyAddValue(property.address(), add_value.address());
    }

    // --- [ rmt_HashString32 ] ---

    /** {@code rmtU32 rmt_HashString32(char const * s, int len, rmtU32 seed)} */
    public static @NativeType("rmtU32") int rmt_HashString32(@NativeType("char const *") ByteBuffer s, int len, @NativeType("rmtU32") int seed) {
        if (CHECKS) {
            checkNT1(s);
        }
        return $.HashString32(memAddress(s), len, seed);
    }

    /** {@code rmtU32 rmt_HashString32(char const * s, int len, rmtU32 seed)} */
    public static @NativeType("rmtU32") int rmt_HashString32(@NativeType("char const *") CharSequence s, int len, @NativeType("rmtU32") int seed) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(s, true);
            var sEncoded = stack.getPointerAddress();
            return $.HashString32(sEncoded, len, seed);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    /**
     * Initializes the {@code __result} {@code RMTProperty} with the specified values.
     *
     * <p>This method does not allocate any memory.</p>
     *
     * @return the initialized property
     */
    public static RMTProperty rmt_PropertyDefine(int type, int flags, RMTPropertyValue default_value, ByteBuffer name, ByteBuffer desc, @Nullable RMTProperty parent, RMTProperty __result) {
        return __result
            .initialised(false)
            .type(type)
            .flags(flags)
            .value(default_value)
            .lastFrameValue(default_value)
            .prevValue(default_value)
            .prevValueFrame(0)
            .name(name)
            .description(desc)
            .defaultValue(default_value)
            .parent(parent)
            .firstChild(null)
            .lastChild(null)
            .nextSibling(null)
            .nameHash(0)
            .uniqueID(0);
    }

    /**
     * Uses the specified {@code MemoryStack} frame to encode the {@code name} and {@code desc} strings and allocate memory for a new {@code RMTProperty}, then
     * initializes the property with the specified values.
     *
     * @return the new property
     */
    public static RMTProperty rmt_PropertyDefine(int type, int flags, RMTPropertyValue default_value, String name, String desc, @Nullable RMTProperty parent, MemoryStack frame) {
        return RMTProperty.malloc(frame)
            .initialised(false)
            .type(type)
            .flags(flags)
            .value(default_value)
            .lastFrameValue(default_value)
            .prevValue(default_value)
            .prevValueFrame(0)
            .name(frame.UTF8(name))
            .description(frame.UTF8(desc))
            .defaultValue(default_value)
            .parent(parent)
            .firstChild(null)
            .lastChild(null)
            .nextSibling(null)
            .nameHash(0)
            .uniqueID(0);
    }

    private static final RMTPropertyValue NULL_VALUE = RMTPropertyValue.create();

    /**
     * Allocates a new group property on the specified {@code MemoryStack} frame and initializes it.
     *
     * @return the new group property
     *
     * @see #rmt_PropertyDefine(int, int, RMTPropertyValue, String, String, RMTProperty, MemoryStack) rmt_PropertyDefine
     */
    public static RMTProperty rmt_PropertyDefine_Group(String name, String desc, @Nullable RMTProperty parent, MemoryStack frame) {
        return rmt_PropertyDefine(RMT_PropertyType_rmtGroup, RMT_PropertyFlags_NoFlags, NULL_VALUE, name, desc, parent, frame);
    }

    private static final RMTPropertyValue FALSE = RMTPropertyValue.create().Bool(false);
    private static final RMTPropertyValue TRUE  = RMTPropertyValue.create().Bool(true);

    /**
     * Allocates a new boolean property on the specified {@code MemoryStack} frame and initializes it.
     *
     * @return the new boolean property
     *
     * @see #rmt_PropertyDefine(int, int, RMTPropertyValue, String, String, RMTProperty, MemoryStack) rmt_PropertyDefine
     */
    public static RMTProperty rmt_PropertyDefine_Bool(String name, boolean default_value, int flags, String desc, @Nullable RMTProperty parent, MemoryStack frame) {
        return rmt_PropertyDefine(RMT_PropertyType_rmtBool, flags, default_value ? TRUE : FALSE, name, desc, parent, frame);
    }

    /**
     * Allocates a new S32 property on the specified {@code MemoryStack} frame and initializes it.
     *
     * @return the new S32 property
     *
     * @see #rmt_PropertyDefine(int, int, RMTPropertyValue, String, String, RMTProperty, MemoryStack) rmt_PropertyDefine
     */
    public static RMTProperty rmt_PropertyDefine_S32(String name, int default_value, int flags, String desc, @Nullable RMTProperty parent, MemoryStack frame) {
        var __result = RMTProperty.malloc(frame);
        var nameBuffer = frame.UTF8(name);
        var descBuffer = frame.UTF8(desc);
        try (var tmp = frame.push()) {
            return rmt_PropertyDefine(
                RMT_PropertyType_rmtS32,
                flags,
                RMTPropertyValue.malloc(tmp)
                    .S32(default_value),
                nameBuffer,
                descBuffer,
                parent,
                __result
            );
        }
    }

    /**
     * Allocates a new U32 property on the specified {@code MemoryStack} frame and initializes it.
     *
     * @return the new U32 property
     *
     * @see #rmt_PropertyDefine(int, int, RMTPropertyValue, String, String, RMTProperty, MemoryStack) rmt_PropertyDefine
     */
    public static RMTProperty rmt_PropertyDefine_U32(String name, int default_value, int flags, String desc, @Nullable RMTProperty parent, MemoryStack frame) {
        var __result = RMTProperty.malloc(frame);
        var nameBuffer = frame.UTF8(name);
        var descBuffer = frame.UTF8(desc);
        try (var tmp = frame.push()) {
            return rmt_PropertyDefine(
                RMT_PropertyType_rmtU32,
                flags,
                RMTPropertyValue.malloc(tmp)
                    .U32(default_value),
                nameBuffer,
                descBuffer,
                parent,
                __result
            );
        }
    }

    /**
     * Allocates a new F32 property on the specified {@code MemoryStack} frame and initializes it.
     *
     * @return the new F32 property
     *
     * @see #rmt_PropertyDefine(int, int, RMTPropertyValue, String, String, RMTProperty, MemoryStack) rmt_PropertyDefine
     */
    public static RMTProperty rmt_PropertyDefine_F32(String name, float default_value, int flags, String desc, @Nullable RMTProperty parent, MemoryStack frame) {
        var __result = RMTProperty.malloc(frame);
        var nameBuffer = frame.UTF8(name);
        var descBuffer = frame.UTF8(desc);
        try (var tmp = frame.push()) {
            return rmt_PropertyDefine(
                RMT_PropertyType_rmtF32,
                flags,
                RMTPropertyValue.malloc(tmp)
                    .F32(default_value),
                nameBuffer,
                descBuffer,
                parent,
                __result
            );
        }
    }

    /**
     * Allocates a new S64 property on the specified {@code MemoryStack} frame and initializes it.
     *
     * @return the new S64 property
     *
     * @see #rmt_PropertyDefine(int, int, RMTPropertyValue, String, String, RMTProperty, MemoryStack) rmt_PropertyDefine
     */
    public static RMTProperty rmt_PropertyDefine_S64(String name, long default_value, int flags, String desc, @Nullable RMTProperty parent, MemoryStack frame) {
        var __result = RMTProperty.malloc(frame);
        var nameBuffer = frame.UTF8(name);
        var descBuffer = frame.UTF8(desc);
        try (var tmp = frame.push()) {
            return rmt_PropertyDefine(
                RMT_PropertyType_rmtS64,
                flags,
                RMTPropertyValue.malloc(tmp)
                    .S64(default_value),
                nameBuffer,
                descBuffer,
                parent,
                __result
            );
        }
    }

    /**
     * Allocates a new U64 property on the specified {@code MemoryStack} frame and initializes it.
     *
     * @return the new U64 property
     *
     * @see #rmt_PropertyDefine(int, int, RMTPropertyValue, String, String, RMTProperty, MemoryStack) rmt_PropertyDefine
     */
    public static RMTProperty rmt_PropertyDefine_U64(String name, long default_value, int flags, String desc, @Nullable RMTProperty parent, MemoryStack frame) {
        var __result = RMTProperty.malloc(frame);
        var nameBuffer = frame.UTF8(name);
        var descBuffer = frame.UTF8(desc);
        try (var tmp = frame.push()) {
            return rmt_PropertyDefine(
                RMT_PropertyType_rmtU64,
                flags,
                RMTPropertyValue.malloc(tmp)
                    .U64(default_value),
                nameBuffer,
                descBuffer,
                parent,
                __result
            );
        }
    }

    /**
     * Allocates a new F64 property on the specified {@code MemoryStack} frame and initializes it.
     *
     * @return the new F64 property
     *
     * @see #rmt_PropertyDefine(int, int, RMTPropertyValue, String, String, RMTProperty, MemoryStack) rmt_PropertyDefine
     */
    public static RMTProperty rmt_PropertyDefine_F64(String name, double default_value, int flags, String desc, @Nullable RMTProperty parent, MemoryStack frame) {
        var __result = RMTProperty.malloc(frame);
        var nameBuffer = frame.UTF8(name);
        var descBuffer = frame.UTF8(desc);
        try (var tmp = frame.push()) {
            return rmt_PropertyDefine(
                RMT_PropertyType_rmtF64,
                flags,
                RMTPropertyValue.malloc(tmp)
                    .F64(default_value),
                nameBuffer,
                descBuffer,
                parent,
                __result
            );
        }
    }

    public static void rmt_PropertySet_Bool(RMTProperty property, boolean value) {
        property.value().Bool(value);
        rmt_PropertySetValue(property);
    }

    public static void rmt_PropertySet_S32(RMTProperty property, int value) {
        property.value().S32(value);
        rmt_PropertySetValue(property);
    }

    public static void rmt_PropertySet_U32(RMTProperty property, int value) {
        property.value().U32(value);
        rmt_PropertySetValue(property);
    }

    public static void rmt_PropertySet_F32(RMTProperty property, float value) {
        property.value().F32(value);
        rmt_PropertySetValue(property);
    }

    public static void rmt_PropertySet_S64(RMTProperty property, long value) {
        property.value().S64(value);
        rmt_PropertySetValue(property);
    }

    public static void rmt_PropertySet_U64(RMTProperty property, long value) {
        property.value().U64(value);
        rmt_PropertySetValue(property);
    }

    public static void rmt_PropertySet_F64(RMTProperty property, double value) {
        property.value().F64(value);
        rmt_PropertySetValue(property);
    }

    public static void rmt_PropertyAdd_S32(RMTProperty property, int add_value, MemoryStack frame) {
        rmt_PropertyAdd_S32(property, RMTPropertyValue.malloc(frame).S32(add_value));
    }
    public static void rmt_PropertyAdd_S32(RMTProperty property, RMTPropertyValue add_value) {
        property.value().S32(property.value().S32() + add_value.S32());
        rmt_PropertyAddValue(property, add_value);
    }

    public static void rmt_PropertyAdd_U32(RMTProperty property, int add_value, MemoryStack frame) {
        rmt_PropertyAdd_U32(property, RMTPropertyValue.malloc(frame).U32(add_value));
    }
    public static void rmt_PropertyAdd_U32(RMTProperty property, RMTPropertyValue add_value) {
        property.value().U32(property.value().U32() + add_value.U32());
        rmt_PropertyAddValue(property, add_value);
    }

    public static void rmt_PropertyAdd_F32(RMTProperty property, float add_value, MemoryStack frame) {
        rmt_PropertyAdd_F32(property, RMTPropertyValue.malloc(frame).F32(add_value));
    }
    public static void rmt_PropertyAdd_F32(RMTProperty property, RMTPropertyValue add_value) {
        property.value().F32(property.value().F32() + add_value.F32());
        rmt_PropertyAddValue(property, add_value);
    }

    public static void rmt_PropertyAdd_S64(RMTProperty property, long add_value, MemoryStack frame) {
        rmt_PropertyAdd_S64(property, RMTPropertyValue.malloc(frame).S64(add_value));
    }
    public static void rmt_PropertyAdd_S64(RMTProperty property, RMTPropertyValue add_value) {
        property.value().S64(property.value().S64() + add_value.S64());
        rmt_PropertyAddValue(property, add_value);
    }

    public static void rmt_PropertyAdd_U64(RMTProperty property, long add_value, MemoryStack frame) {
        rmt_PropertyAdd_U64(property, RMTPropertyValue.malloc(frame).U64(add_value));
    }
    public static void rmt_PropertyAdd_U64(RMTProperty property, RMTPropertyValue add_value) {
        property.value().U64(property.value().U64() + add_value.U64());
        rmt_PropertyAddValue(property, add_value);
    }

    public static void rmt_PropertyAdd_F64(RMTProperty property, double add_value, MemoryStack frame) {
        rmt_PropertyAdd_F64(property, RMTPropertyValue.malloc(frame).F64(add_value));
    }
    public static void rmt_PropertyAdd_F64(RMTProperty property, RMTPropertyValue add_value) {
        property.value().F64(property.value().F64() + add_value.F64());
        rmt_PropertyAddValue(property, add_value);
    }

    public static void rmt_PropertyReset(RMTProperty property) {
        property.value(property.defaultValue());
        rmt_PropertySetValue(property);
    }

}