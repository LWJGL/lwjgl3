/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 */

package renderdoc.templates

import org.lwjgl.generator.*
import renderdoc.*

val renderdoc = "RenderDoc".nativeClass(Module.RENDERDOC, prefixConstant = "eRENDERDOC_", prefixMethod = "RENDERDOC_", binding = RENDERDOC_BINDING) {
    longs(
        "RENDERDOC_ShaderDebugMagicValue_truncated".."0x48656670EAB25520L",
        "RENDERDOC_APIObjectAnnotationHelper".."0xFBB3B337B664D0ADL"
    ).noPrefix()

    RENDERDOC_Version.values(
        "API_Version_1_0_0".."10000",
        "API_Version_1_0_1".."10001",
        "API_Version_1_0_2".."10002",
        "API_Version_1_1_0".."10100",
        "API_Version_1_1_1".."10101",
        "API_Version_1_1_2".."10102",
        "API_Version_1_2_0".."10200",
        "API_Version_1_3_0".."10300",
        "API_Version_1_4_0".."10400",
        "API_Version_1_4_1".."10401",
        "API_Version_1_4_2".."10402",
        "API_Version_1_5_0".."10500",
        "API_Version_1_6_0".."10600",
        "API_Version_1_7_0".."10700",
    )

    RENDERDOC_CaptureOption.values(
        "Option_AllowVSync".."0",
        "Option_AllowFullscreen",
        "Option_APIValidation",
        "Option_DebugDeviceMode".."2",
        "Option_CaptureCallstacks",
        "Option_CaptureCallstacksOnlyDraws",
        "Option_CaptureCallstacksOnlyActions".."4",
        "Option_DelayForDebugger",
        "Option_VerifyBufferAccess",
        "Option_VerifyMapWrites".."eRENDERDOC_Option_VerifyBufferAccess",
        "Option_HookIntoChildren",
        "Option_RefAllResources",
        "Option_SaveAllInitials",
        "Option_CaptureAllCmdLists",
        "Option_DebugOutputMute",
        "Option_AllowUnsupportedVendorExtensions",
        "Option_SoftMemoryLimit",
    )

    RENDERDOC_InputButton.values(
        // '0' - '9' matches ASCII values
        "Key_0"..0x30,
        "Key_1",
        "Key_2",
        "Key_3",
        "Key_4",
        "Key_5",
        "Key_6",
        "Key_7",
        "Key_8",
        "Key_9",

        // 'A' - 'Z' matches ASCII values
        "Key_A"..0x41,
        "Key_B",
        "Key_C",
        "Key_D",
        "Key_E",
        "Key_F",
        "Key_G",
        "Key_H",
        "Key_I",
        "Key_J",
        "Key_K",
        "Key_L",
        "Key_M",
        "Key_N",
        "Key_O",
        "Key_P",
        "Key_Q",
        "Key_R",
        "Key_S",
        "Key_T",
        "Key_U",
        "Key_V",
        "Key_W",
        "Key_X",
        "Key_Y",
        "Key_Z",

        // leave the rest of the ASCII range free
        // in case we want to use it later
        "Key_NonPrintable"..0x100,

        "Key_Divide",
        "Key_Multiply",
        "Key_Subtract",
        "Key_Plus",

        "Key_F1",
        "Key_F2",
        "Key_F3",
        "Key_F4",
        "Key_F5",
        "Key_F6",
        "Key_F7",
        "Key_F8",
        "Key_F9",
        "Key_F10",
        "Key_F11",
        "Key_F12",

        "Key_Home",
        "Key_End",
        "Key_Insert",
        "Key_Delete",
        "Key_PageUp",
        "Key_PageDn",

        "Key_Backspace",
        "Key_Tab",
        "Key_PrtScrn",
        "Key_Pause",

        "Key_Max",
    )

    "RENDERDOC_OverlayBits".enum(
        "Overlay_Enabled".."0x1",
        "Overlay_FrameRate".."0x2",
        "Overlay_FrameNumber".."0x4",
        "Overlay_CaptureList".."0x8",
        "Overlay_Default".."eRENDERDOC_Overlay_Enabled | eRENDERDOC_Overlay_FrameRate | eRENDERDOC_Overlay_FrameNumber | eRENDERDOC_Overlay_CaptureList",
        "Overlay_All".."0x7FFFFFF",
        "Overlay_None".."0"
    )

    RENDERDOC_AnnotationType.values(
        "Empty".."0",
        "Bool",
        "Int32",
        "UInt32",
        "Int64",
        "UInt64",
        "Float",
        "Double",
        "String",
        "APIObject",
        "AnnotationMax".."0x7FFFFFFF"
    )

    customMethod("""
    private static final RENDERDOC_API_1_7_0 RENDERDOC = RENDERDOC_API_1_7_0.create();

    public static RENDERDOC_API_1_7_0 getAPI() {
        return RENDERDOC;
    }

    /**
     * Loads the RenderDoc API pointers into the {@link RENDERDOC_API_1_7_0} struct returned by {@link #getAPI() getAPI}.
     *
     * <p>This method does not allocate resources that must be freed and may be called multiple times if necessary.</p>
     *
     * @throws IllegalStateException if the RenderDoc debugger is not attached to the process.
     */
    public static void create() {
        var libraryName = Configuration.RENDERDOC_LIBRARY_NAME.get(System.mapLibraryName("renderdoc"));

        var module = switch (Platform.get()) {
            case FREEBSD -> org.lwjgl.system.freebsd.DynamicLinkLoader.dlopen(
                libraryName,
                org.lwjgl.system.freebsd.DynamicLinkLoader.RTLD_NOW |
                org.lwjgl.system.freebsd.DynamicLinkLoader.RTLD_NOLOAD
            );
            case LINUX -> org.lwjgl.system.linux.DynamicLinkLoader.dlopen(
                libraryName,
                org.lwjgl.system.linux.DynamicLinkLoader.RTLD_NOW |
                org.lwjgl.system.linux.DynamicLinkLoader.RTLD_NOLOAD
            );
            case MACOSX -> org.lwjgl.system.macosx.DynamicLinkLoader.dlopen(
                libraryName,
                org.lwjgl.system.macosx.DynamicLinkLoader.RTLD_NOW |
                org.lwjgl.system.macosx.DynamicLinkLoader.RTLD_NOLOAD
            );
            case WINDOWS -> org.lwjgl.system.windows.Kernel32.GetModuleHandle(null, libraryName);
        };

        if (module == NULL) {
            throw new IllegalStateException("Failed to load " + libraryName + ". Please make sure that RenderDoc is attached to the process.");
        }

        var GetAPI = switch (Platform.get()) {
            case FREEBSD -> org.lwjgl.system.freebsd.DynamicLinkLoader.dlsym(module, "RENDERDOC_GetAPI");
            case LINUX   -> org.lwjgl.system.linux.DynamicLinkLoader.dlsym(module, "RENDERDOC_GetAPI");
            case MACOSX  -> org.lwjgl.system.macosx.DynamicLinkLoader.dlsym(module, "RENDERDOC_GetAPI");
            case WINDOWS -> org.lwjgl.system.windows.Kernel32.GetProcAddress(null, module, "RENDERDOC_GetAPI");
        };

        if (GetAPI == NULL) {
            throw new IllegalStateException("Failed to retrieve the RENDERDOC_GetAPI function from " + libraryName + ".");
        }

        try (var stack = MemoryStack.stackPush()) {
            var pp = stack.callocPointer(1);

            if (!RENDERDOC_GetAPI(eRENDERDOC_API_Version_1_7_0, pp, GetAPI)) {
                throw new IllegalStateException("The RENDERDOC_GetAPI function failed.");
            }

            memCopy(pp.get(0), RENDERDOC.address(), RENDERDOC_API_1_7_0.SIZEOF);
        }
    }""")

    private..intb(
        "GetAPI",

        RENDERDOC_Version("version"),
        Unsafe..opaque_p.p("outPointers"),
        EXPLICIT_FUNCTION_ADDRESS
    )

    intb(
        "SetCaptureOptionU32",

        RENDERDOC_CaptureOption("option"),
        uint32_t("value")
    )

    intb(
        "SetCaptureOptionF32",

        RENDERDOC_CaptureOption("option"),
        float("value")
    )

    uint32_t(
        "GetCaptureOptionU32",

        RENDERDOC_CaptureOption("option")
    )

    float(
        "GetCaptureOptionF32",

        RENDERDOC_CaptureOption("option")
    )

    void(
        "SetFocusToggleKeys",

        nullable..RENDERDOC_InputButton.p("keys"),
        AutoSize("keys")..int("num")
    )

    void(
        "SetCaptureKeys",

        nullable..RENDERDOC_InputButton.p("keys"),
        AutoSize("keys")..int("num")
    )

    uint32_t(
        "GetOverlayBits",

        void()
    )

    void(
        "MaskOverlayBits",

        uint32_t("and"),
        uint32_t("or")
    )

    void(
        "RemoveHooks",

        void()
    )

    void(
        "UnloadCrashHandler",

        void()
    )

    void(
        "SetCaptureFilePathTemplate",

        charUTF8.const.p("filetemplate")
    )

    charUTF8.const.p(
        "GetCaptureFilePathTemplate",

        void()
    )

    uint32_t(
        "GetNumCaptures",

        void()
    )

    uint32_tb(
        "GetCapture",

        uint32_t("index"),
        Unsafe..nullable..char.p("filename"),
        Check(1)..nullable..uint32_t.p("pathlength"),
        Check(1)..nullable..uint64_t.p("timestamp")
    )

    void(
        "SetCaptureFileComments",

        nullable..charUTF8.const.p("file"),
        charUTF8.const.p("comments")
    )

    uint32_tb(
        "IsTargetControlConnected",
        void()
    )

    uint32_t(
        "LaunchReplayUI",

        uint32_t("connectTargetControl"),
        nullable..charUTF8.const.p("cmdline")
    )

    void(
        "GetAPIVersion",

        Check(1)..nullable..int.p("major"),
        Check(1)..nullable..int.p("minor"),
        Check(1)..nullable..int.p("patch")
    )

    uint32_tb(
        "ShowReplayUI",

        void()
    )

    void(
        "SetActiveWindow",

        RENDERDOC_DevicePointer("device"),
        RENDERDOC_WindowHandle("wndHandle"),
    )

    void(
        "TriggerCapture",

        void()
    )

    void(
        "TriggerMultiFrameCapture",

        uint32_t("numFrames")
    )

    void(
        "StartFrameCapture",

        nullable..RENDERDOC_DevicePointer("device"),
        nullable..RENDERDOC_WindowHandle("wndHandle"),
    )

    uint32_tb(
        "IsFrameCapturing",

        void()
    )

    uint32_tb(
        "EndFrameCapture",

        nullable..RENDERDOC_DevicePointer("device"),
        nullable..RENDERDOC_WindowHandle("wndHandle"),
    )

    uint32_tb(
        "DiscardFrameCapture",

        nullable..RENDERDOC_DevicePointer("device"),
        nullable..RENDERDOC_WindowHandle("wndHandle"),
    )

    void(
        "SetCaptureTitle",

        charUTF8.const.p("title")
    )

    uint32_t(
        "SetObjectAnnotation",

        nullable..RENDERDOC_DevicePointer("device"),
        opaque_p("object"),
        charUTF8.const.p("key"),
        RENDERDOC_AnnotationType("valueType"),
        uint32_t("valueVectorWidth"),
        nullable..RENDERDOC_AnnotationValue.const.p("value")
    )

    uint32_t(
        "SetCommandAnnotation",

        nullable..RENDERDOC_DevicePointer("device"),
        nullable..opaque_p("queueOrCommandBuffer"),
        charUTF8.const.p("key"),
        RENDERDOC_AnnotationType("valueType"),
        uint32_t("valueVectorWidth"),
        nullable..RENDERDOC_AnnotationValue.const.p("value")
    )
}
