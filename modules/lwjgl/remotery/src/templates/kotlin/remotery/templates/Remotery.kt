/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 */
package remotery.templates

import org.lwjgl.generator.*
import remotery.*

// Prefixed with an underscore to avoid a nameclash with the Remotery type
val _Remotery = "Remotery".nativeClass(Module.REMOTERY, prefix = "RMT_", binding = REMOTERY_BINDING) {

    ints("TRUE".."1")
    ints("FALSE".."0")

    rmtSampleType.values(
        "SampleType_CPU",
        "SampleType_CUDA",
        "SampleType_D3D11",
        "SampleType_D3D12",
        "SampleType_OpenGL",
        "SampleType_Metal",
        "SampleType_Vulkan",
        "SampleType_Count",
    )

    rmtError.values(
        "ERROR_NONE",
        "ERROR_RECURSIVE_SAMPLE",
        "ERROR_UNKNOWN",
        "ERROR_INVALID_INPUT",
        "ERROR_RESOURCE_CREATE_FAIL",
        "ERROR_RESOURCE_ACCESS_FAIL",
        "ERROR_TIMEOUT",

        // System errors
        "ERROR_MALLOC_FAIL",
        "ERROR_TLS_ALLOC_FAIL",
        "ERROR_VIRTUAL_MEMORY_BUFFER_FAIL",
        "ERROR_CREATE_THREAD_FAIL",
        "ERROR_OPEN_THREAD_HANDLE_FAIL",

        // Network TCP/IP socket errors
        "ERROR_SOCKET_INVALID_POLL",
        "ERROR_SOCKET_SELECT_FAIL",
        "ERROR_SOCKET_POLL_ERRORS",
        "ERROR_SOCKET_SEND_FAIL",
        "ERROR_SOCKET_RECV_NO_DATA",
        "ERROR_SOCKET_RECV_TIMEOUT",
        "ERROR_SOCKET_RECV_FAILED",

        // WebSocket errors
        "ERROR_WEBSOCKET_HANDSHAKE_NOT_GET",
        "ERROR_WEBSOCKET_HANDSHAKE_NO_VERSION",
        "ERROR_WEBSOCKET_HANDSHAKE_BAD_VERSION",
        "ERROR_WEBSOCKET_HANDSHAKE_NO_HOST",
        "ERROR_WEBSOCKET_HANDSHAKE_BAD_HOST",
        "ERROR_WEBSOCKET_HANDSHAKE_NO_KEY",
        "ERROR_WEBSOCKET_HANDSHAKE_BAD_KEY",
        "ERROR_WEBSOCKET_HANDSHAKE_STRING_FAIL",
        "ERROR_WEBSOCKET_DISCONNECTED",
        "ERROR_WEBSOCKET_BAD_FRAME_HEADER",
        "ERROR_WEBSOCKET_BAD_FRAME_HEADER_SIZE",
        "ERROR_WEBSOCKET_BAD_FRAME_HEADER_MASK",
        "ERROR_WEBSOCKET_RECEIVE_TIMEOUT",

        "ERROR_REMOTERY_NOT_CREATED",
        "ERROR_SEND_ON_INCOMPLETE_PROFILE",

        // CUDA error messages
        "ERROR_CUDA_DEINITIALIZED",
        "ERROR_CUDA_NOT_INITIALIZED",
        "ERROR_CUDA_INVALID_CONTEXT",
        "ERROR_CUDA_INVALID_VALUE",
        "ERROR_CUDA_INVALID_HANDLE",
        "ERROR_CUDA_OUT_OF_MEMORY",
        "ERROR_ERROR_NOT_READY",

        // Direct3D 11 error messages
        "ERROR_D3D11_FAILED_TO_CREATE_QUERY",

        // OpenGL error messages
        "ERROR_OPENGL_ERROR",

        "ERROR_CUDA_UNKNOWN"
    )

    rmtPropertyFlags.values(
        "PropertyFlags_NoFlags".."0",
        "PropertyFlags_FrameReset"
    )

    rmtPropertyType.values(
        "PropertyType_rmtGroup".."0",
        "PropertyType_rmtBool",
        "PropertyType_rmtS32",
        "PropertyType_rmtU32",
        "PropertyType_rmtF32",
        "PropertyType_rmtS64",
        "PropertyType_rmtU64",
        "PropertyType_rmtF64"
    )

    "rmtSampleFlags".enum(
        "RMTSF_None".."0",
        "RMTSF_Aggregate".."1",
        "RMTSF_Recursive".."2",
        "RMTSF_Root".."4",
        "RMTSF_SendOnClose".."8"
    ).noPrefix()

    rmtPStr(
        "GetLastErrorMessage",

        void()
    )

    NativeName("_rmt_Settings")..rmtSettings.p(
        "Settings",

        void()
    )

    NativeName("_rmt_CreateGlobalInstance")..rmtError(
        "CreateGlobalInstance",

        Check(1)..Remotery.p.p("remotery")
    )

    NativeName("_rmt_DestroyGlobalInstance")..void(
        "DestroyGlobalInstance",

        Remotery.p("remotery")
    )

    NativeName("_rmt_SetGlobalInstance")..void(
        "SetGlobalInstance",

        Remotery.p("remotery")
    )

    NativeName("_rmt_GetGlobalInstance")..Remotery.p(
        "GetGlobalInstance",

        void()
    )

    NativeName("_rmt_SetCurrentThreadName")..void(
        "SetCurrentThreadName",

        rmtPStr("thread_name")
    )

    NativeName("_rmt_LogText")..void(
        "LogText",

        rmtPStr("text")
    )

    NativeName("_rmt_BeginCPUSample")..void(
        "BeginCPUSample",

        rmtPStr("name"),
        rmtU32("flags"),
        Check(1)..nullable..rmtU32.p("hash_cache")
    )

    NativeName("_rmt_EndCPUSample")..void("EndCPUSample")

    NativeName("_rmt_MarkFrame")..rmtError(
        "MarkFrame",

        void()
    )

    NativeName("_rmt_PropertySnapshotAll")..rmtError(
        "PropertySnapshotAll",

        void()
    )

    NativeName("_rmt_PropertyFrameResetAll")..void(
        "PropertyFrameResetAll",

        void()
    )

    NativeName("_rmt_IterateChildren")..void(
        "IterateChildren",

        rmtSampleIterator.p("iter"),
        nullable..rmtSample.p("sample")
    )

    NativeName("_rmt_IterateNext")..rmtBool(
        "IterateNext",

        rmtSampleIterator.p("iter")
    )

    NativeName("_rmt_SampleTreeGetThreadName")..charUTF8.const.p(
        "SampleTreeGetThreadName",

        rmtSampleTree.p("sample_tree")
    )

    NativeName("_rmt_SampleTreeGetRootSample")..rmtSample.p(
        "SampleTreeGetRootSample",

        rmtSampleTree.p("sample_tree")
    )

    NativeName("_rmt_SampleGetName")..charUTF8.const.p(
        "SampleGetName",

        rmtSample.p("sample")
    )

    NativeName("_rmt_SampleGetNameHash")..rmtU32(
        "SampleGetNameHash",

        rmtSample.p("sample")
    )

    NativeName("_rmt_SampleGetCallCount")..rmtU32(
        "SampleGetCallCount",

        rmtSample.p("sample")
    )

    NativeName("_rmt_SampleGetStart")..rmtU64(
        "SampleGetStart",

        rmtSample.p("sample")
    )

    NativeName("_rmt_SampleGetTime")..rmtU64(
        "SampleGetTime",

        rmtSample.p("sample")
    )

    NativeName("_rmt_SampleGetSelfTime")..rmtU64(
        "SampleGetSelfTime",

        rmtSample.p("sample")
    )

    NativeName("_rmt_SampleGetColour")..void(
        "SampleGetColour",

        rmtSample.p("sample"),
        Check(1)..rmtU8.p("r"),
        Check(1)..rmtU8.p("g"),
        Check(1)..rmtU8.p("b")
    )

    NativeName("_rmt_SampleGetType")..rmtSampleType(
        "SampleGetType",

        rmtSample.p("sample")
    )

    NativeName("_rmt_PropertyIterateChildren")..void(
        "PropertyIterateChildren",

        rmtPropertyIterator.p("iter"),
        nullable..rmtProperty.p("sample")
    )

    NativeName("_rmt_PropertyIterateNext")..rmtBool(
        "PropertyIterateNext",

        rmtPropertyIterator.p("iter")
    )

    NativeName("_rmt_PropertyGetType")..rmtPropertyType(
        "PropertyGetType",

        rmtProperty.p("property")
    )

    NativeName("_rmt_PropertyGetNameHash")..rmtU32(
        "PropertyGetNameHash",

        rmtProperty.p("property")
    )

    NativeName("_rmt_PropertyGetName")..charUTF8.const.p(
        "PropertyGetName",

        rmtProperty.p("property")
    )

    NativeName("_rmt_PropertyGetDescription")..charUTF8.const.p(
        "PropertyGetDescription",

        rmtProperty.p("property")
    )

    NativeName("_rmt_PropertyGetValue")..rmtPropertyValue(
        "PropertyGetValue",

        rmtProperty.p("property")
    )

    NativeName("_rmt_PropertySetValue")..void(
        "PropertySetValue",

        rmtProperty.p("property")
    )

    NativeName("_rmt_PropertyAddValue")..void(
        "PropertyAddValue",

        rmtProperty.p("property"),
        rmtPropertyValue("add_value")
    )

    NativeName("_rmt_HashString32")..rmtU32(
        "HashString32",

        charUTF8.const.p("s"),
        int("len"),
        rmtU32("seed")
    )

    customMethod("""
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
    }""")

}