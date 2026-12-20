/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.glfw;

import org.jspecify.annotations.*;

import java.lang.invoke.*;
import java.nio.*;

import org.lwjgl.*;
import org.lwjgl.system.*;
import org.lwjgl.system.Struct;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.APIUtil.*;
import static org.lwjgl.system.Checks.*;
import static org.lwjgl.system.MemoryStack.*;
import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

public class GLFW {

    static final class LazyInit {
        static final FFMConfig BINDER_CONFIG = ffmConfigBuilder(MethodHandles.lookup()).build();
    }

    private static final SharedLibrary GLFW = Library.loadNative(GLFW.class, "org.lwjgl.glfw", Configuration.GLFW_LIBRARY_NAME.get(Platform.mapLibraryNameBundled("glfw")), true);

    static final FFMConfig LIBRARY_CONFIG = apiGetFFMConfig(GLFW, LazyInit.BINDER_CONFIG);

    public static final Binding $ = ffmGenerate(Binding.class, LIBRARY_CONFIG);

    @FFMPrefix("glfw")
    public interface Binding {
        @FFMBooleanInt boolean Init();
        void Terminate();
        void InitHint(int hint, int value);
        void InitAllocator(@FFMNullable @FFMPointer long allocator);
        void GetVersion(@FFMNullable @FFMPointer long major, @FFMNullable @FFMPointer long minor, @FFMNullable @FFMPointer long rev);
        @FFMPointer long GetVersionString();
        int GetError(@FFMNullable @FFMPointer long description);
        @FFMPointer long SetErrorCallback(@FFMNullable @FFMPointer long cbfun);
        int GetPlatform();
        @FFMBooleanInt boolean PlatformSupported(int platform);
        @FFMPointer long GetMonitors(@FFMPointer long count);
        @FFMPointer long GetPrimaryMonitor();
        void GetMonitorPos(@FFMPointer long monitor, @FFMNullable @FFMPointer long xpos, @FFMNullable @FFMPointer long ypos);
        void GetMonitorWorkarea(@FFMPointer long monitor, @FFMNullable @FFMPointer long xpos, @FFMNullable @FFMPointer long ypos, @FFMNullable @FFMPointer long width, @FFMNullable @FFMPointer long height);
        void GetMonitorPhysicalSize(@FFMPointer long monitor, @FFMNullable @FFMPointer long widthMM, @FFMNullable @FFMPointer long heightMM);
        void GetMonitorContentScale(@FFMPointer long monitor, @FFMNullable @FFMPointer long xscale, @FFMNullable @FFMPointer long yscale);
        @FFMPointer long GetMonitorName(@FFMPointer long monitor);
        void SetMonitorUserPointer(@FFMPointer long monitor, @FFMPointer long pointer);
        @FFMPointer long GetMonitorUserPointer(@FFMPointer long monitor);
        @FFMPointer long SetMonitorCallback(@FFMNullable @FFMPointer long cbfun);
        @FFMPointer long GetVideoModes(@FFMPointer long monitor, @FFMPointer long count);
        @FFMPointer long GetVideoMode(@FFMPointer long monitor);
        void SetGamma(@FFMPointer long monitor, float gamma);
        @FFMPointer long GetGammaRamp(@FFMPointer long monitor);
        void SetGammaRamp(@FFMPointer long monitor, @FFMPointer long ramp);
        void DefaultWindowHints();
        void WindowHint(int hint, int value);
        void WindowHintString(int hint, @FFMPointer long value);
        @FFMPointer long CreateWindow(int width, int height, @FFMPointer long title, @FFMNullable @FFMPointer long monitor, @FFMNullable @FFMPointer long share);
        void DestroyWindow(@FFMNullable @FFMPointer long window);
        @FFMBooleanInt boolean WindowShouldClose(@FFMPointer long window);
        void SetWindowShouldClose(@FFMPointer long window, @FFMBooleanInt boolean value);
        @FFMPointer long GetWindowTitle(@FFMPointer long window);
        void SetWindowTitle(@FFMPointer long window, @FFMPointer long title);
        void SetWindowIcon(@FFMPointer long window, int count, @FFMNullable @FFMPointer long images);
        void GetWindowPos(@FFMPointer long window, @FFMNullable @FFMPointer long xpos, @FFMNullable @FFMPointer long ypos);
        void SetWindowPos(@FFMPointer long window, int xpos, int ypos);
        void GetWindowSize(@FFMPointer long window, @FFMNullable @FFMPointer long width, @FFMNullable @FFMPointer long height);
        void SetWindowSizeLimits(@FFMPointer long window, int minwidth, int minheight, int maxwidth, int maxheight);
        void SetWindowAspectRatio(@FFMPointer long window, int numer, int denom);
        void SetWindowSize(@FFMPointer long window, int width, int height);
        void GetFramebufferSize(@FFMPointer long window, @FFMNullable @FFMPointer long width, @FFMNullable @FFMPointer long height);
        void GetWindowFrameSize(@FFMPointer long window, @FFMNullable @FFMPointer long left, @FFMNullable @FFMPointer long top, @FFMNullable @FFMPointer long right, @FFMNullable @FFMPointer long bottom);
        void GetWindowContentScale(@FFMPointer long window, @FFMNullable @FFMPointer long xscale, @FFMNullable @FFMPointer long yscale);
        float GetWindowOpacity(@FFMPointer long window);
        void SetWindowOpacity(@FFMPointer long window, float opacity);
        void IconifyWindow(@FFMPointer long window);
        void RestoreWindow(@FFMPointer long window);
        void MaximizeWindow(@FFMPointer long window);
        void ShowWindow(@FFMPointer long window);
        void HideWindow(@FFMPointer long window);
        void FocusWindow(@FFMPointer long window);
        void RequestWindowAttention(@FFMPointer long window);
        @FFMPointer long GetWindowMonitor(@FFMPointer long window);
        void SetWindowMonitor(@FFMPointer long window, @FFMNullable @FFMPointer long monitor, int xpos, int ypos, int width, int height, int refreshRate);
        int GetWindowAttrib(@FFMPointer long window, int attrib);
        void SetWindowAttrib(@FFMPointer long window, int attrib, int value);
        void SetWindowUserPointer(@FFMPointer long window, @FFMNullable @FFMPointer long pointer);
        @FFMPointer long GetWindowUserPointer(@FFMPointer long window);
        @FFMPointer long SetWindowPosCallback(@FFMPointer long window, @FFMNullable @FFMPointer long cbfun);
        @FFMPointer long SetWindowSizeCallback(@FFMPointer long window, @FFMNullable @FFMPointer long cbfun);
        @FFMPointer long SetWindowCloseCallback(@FFMPointer long window, @FFMNullable @FFMPointer long cbfun);
        @FFMPointer long SetWindowRefreshCallback(@FFMPointer long window, @FFMNullable @FFMPointer long cbfun);
        @FFMPointer long SetWindowFocusCallback(@FFMPointer long window, @FFMNullable @FFMPointer long cbfun);
        @FFMPointer long SetWindowIconifyCallback(@FFMPointer long window, @FFMNullable @FFMPointer long cbfun);
        @FFMPointer long SetWindowMaximizeCallback(@FFMPointer long window, @FFMNullable @FFMPointer long cbfun);
        @FFMPointer long SetFramebufferSizeCallback(@FFMPointer long window, @FFMNullable @FFMPointer long cbfun);
        @FFMPointer long SetWindowContentScaleCallback(@FFMPointer long window, @FFMNullable @FFMPointer long cbfun);
        void PollEvents();
        void WaitEvents();
        void WaitEventsTimeout(double timeout);
        void PostEmptyEvent();
        int GetInputMode(@FFMPointer long window, int mode);
        void SetInputMode(@FFMPointer long window, int mode, int value);
        @FFMBooleanInt boolean RawMouseMotionSupported();
        @FFMPointer long GetKeyName(int key, int scancode);
        int GetKeyScancode(int key);
        int GetKey(@FFMPointer long window, int key);
        int GetMouseButton(@FFMPointer long window, int button);
        void GetCursorPos(@FFMPointer long window, @FFMNullable @FFMPointer long xpos, @FFMNullable @FFMPointer long ypos);
        void SetCursorPos(@FFMPointer long window, double xpos, double ypos);
        @FFMPointer long CreateCursor(@FFMPointer long image, int xhot, int yhot);
        @FFMPointer long CreateStandardCursor(int shape);
        void DestroyCursor(@FFMPointer long cursor);
        void SetCursor(@FFMPointer long window, @FFMNullable @FFMPointer long cursor);
        void GetPreeditCursorRectangle(@FFMPointer long window, @FFMNullable @FFMPointer long x, @FFMNullable @FFMPointer long y, @FFMNullable @FFMPointer long w, @FFMNullable @FFMPointer long h);
        void SetPreeditCursorRectangle(@FFMPointer long window, int x, int y, int w, int h);
        void ResetPreeditText(@FFMPointer long window);
        void SetTextInputFocus(@FFMPointer long window, @FFMBooleanInt boolean focused);
        @FFMPointer long GetPreeditCandidate(@FFMPointer long window, int index, @FFMPointer long textCount);
        @FFMPointer long SetKeyCallback(@FFMPointer long window, @FFMNullable @FFMPointer long cbfun);
        @FFMPointer long SetCharCallback(@FFMPointer long window, @FFMNullable @FFMPointer long cbfun);
        @FFMPointer long SetCharModsCallback(@FFMPointer long window, @FFMNullable @FFMPointer long cbfun);
        @FFMPointer long SetPreeditCallback(@FFMPointer long window, @FFMNullable @FFMPointer long cbfun);
        @FFMPointer long SetIMEStatusCallback(@FFMPointer long window, @FFMNullable @FFMPointer long cbfun);
        @FFMPointer long SetPreeditCandidateCallback(@FFMPointer long window, @FFMNullable @FFMPointer long cbfun);
        @FFMPointer long SetMouseButtonCallback(@FFMPointer long window, @FFMNullable @FFMPointer long cbfun);
        @FFMPointer long SetCursorPosCallback(@FFMPointer long window, @FFMNullable @FFMPointer long cbfun);
        @FFMPointer long SetCursorEnterCallback(@FFMPointer long window, @FFMNullable @FFMPointer long cbfun);
        @FFMPointer long SetScrollCallback(@FFMPointer long window, @FFMNullable @FFMPointer long cbfun);
        @FFMPointer long SetDropCallback(@FFMPointer long window, @FFMNullable @FFMPointer long cbfun);
        @FFMBooleanInt boolean JoystickPresent(int jid);
        @FFMPointer long GetJoystickAxes(int jid, @FFMPointer long count);
        @FFMPointer long GetJoystickButtons(int jid, @FFMPointer long count);
        @FFMPointer long GetJoystickHats(int jid, @FFMPointer long count);
        @FFMPointer long GetJoystickName(int jid);
        @FFMPointer long GetJoystickGUID(int jid);
        void SetJoystickUserPointer(int jid, @FFMPointer long pointer);
        @FFMPointer long GetJoystickUserPointer(int jid);
        @FFMBooleanInt boolean JoystickIsGamepad(int jid);
        @FFMPointer long SetJoystickCallback(@FFMNullable @FFMPointer long cbfun);
        @FFMBooleanInt boolean UpdateGamepadMappings(@FFMPointer long string);
        @FFMPointer long GetGamepadName(int jid);
        @FFMBooleanInt boolean GetGamepadState(int jid, @FFMPointer long state);
        void SetClipboardString(@FFMNullable @FFMPointer long window, @FFMPointer long string);
        @FFMPointer long GetClipboardString(@FFMNullable @FFMPointer long window);
        double GetTime();
        void SetTime(double time);
        long GetTimerValue();
        long GetTimerFrequency();
        void MakeContextCurrent(@FFMNullable @FFMPointer long window);
        @FFMPointer long GetCurrentContext();
        void SwapBuffers(@FFMPointer long window);
        void SwapInterval(int interval);
        @FFMBooleanInt boolean ExtensionSupported(@FFMPointer long extension);
        @FFMPointer long GetProcAddress(@FFMPointer long procname);
    }

    /** Returns the glfw {@link SharedLibrary}. */
    public static SharedLibrary getLibrary() {
        return GLFW;
    }

    public static final int
        GLFW_VERSION_MAJOR    = 3,
        GLFW_VERSION_MINOR    = 5,
        GLFW_VERSION_REVISION = 1;

    public static final int
        GLFW_TRUE  = 1,
        GLFW_FALSE = 0;

    public static final int
        GLFW_RELEASE = 0,
        GLFW_PRESS   = 1,
        GLFW_REPEAT  = 2;

    public static final int
        GLFW_HAT_CENTERED   = 0,
        GLFW_HAT_UP         = 1,
        GLFW_HAT_RIGHT      = 2,
        GLFW_HAT_DOWN       = 4,
        GLFW_HAT_LEFT       = 8,
        GLFW_HAT_RIGHT_UP   = (GLFW_HAT_RIGHT | GLFW_HAT_UP),
        GLFW_HAT_RIGHT_DOWN = (GLFW_HAT_RIGHT | GLFW_HAT_DOWN),
        GLFW_HAT_LEFT_UP    = (GLFW_HAT_LEFT  | GLFW_HAT_UP),
        GLFW_HAT_LEFT_DOWN  = (GLFW_HAT_LEFT  | GLFW_HAT_DOWN);

    public static final int GLFW_KEY_UNKNOWN = -1;

    public static final int
        GLFW_KEY_SPACE         = 32,
        GLFW_KEY_APOSTROPHE    = 39,
        GLFW_KEY_COMMA         = 44,
        GLFW_KEY_MINUS         = 45,
        GLFW_KEY_PERIOD        = 46,
        GLFW_KEY_SLASH         = 47,
        GLFW_KEY_0             = 48,
        GLFW_KEY_1             = 49,
        GLFW_KEY_2             = 50,
        GLFW_KEY_3             = 51,
        GLFW_KEY_4             = 52,
        GLFW_KEY_5             = 53,
        GLFW_KEY_6             = 54,
        GLFW_KEY_7             = 55,
        GLFW_KEY_8             = 56,
        GLFW_KEY_9             = 57,
        GLFW_KEY_SEMICOLON     = 59,
        GLFW_KEY_EQUAL         = 61,
        GLFW_KEY_A             = 65,
        GLFW_KEY_B             = 66,
        GLFW_KEY_C             = 67,
        GLFW_KEY_D             = 68,
        GLFW_KEY_E             = 69,
        GLFW_KEY_F             = 70,
        GLFW_KEY_G             = 71,
        GLFW_KEY_H             = 72,
        GLFW_KEY_I             = 73,
        GLFW_KEY_J             = 74,
        GLFW_KEY_K             = 75,
        GLFW_KEY_L             = 76,
        GLFW_KEY_M             = 77,
        GLFW_KEY_N             = 78,
        GLFW_KEY_O             = 79,
        GLFW_KEY_P             = 80,
        GLFW_KEY_Q             = 81,
        GLFW_KEY_R             = 82,
        GLFW_KEY_S             = 83,
        GLFW_KEY_T             = 84,
        GLFW_KEY_U             = 85,
        GLFW_KEY_V             = 86,
        GLFW_KEY_W             = 87,
        GLFW_KEY_X             = 88,
        GLFW_KEY_Y             = 89,
        GLFW_KEY_Z             = 90,
        GLFW_KEY_LEFT_BRACKET  = 91,
        GLFW_KEY_BACKSLASH     = 92,
        GLFW_KEY_RIGHT_BRACKET = 93,
        GLFW_KEY_GRAVE_ACCENT  = 96,
        GLFW_KEY_WORLD_1       = 161,
        GLFW_KEY_WORLD_2       = 162;

    public static final int
        GLFW_KEY_ESCAPE        = 256,
        GLFW_KEY_ENTER         = 257,
        GLFW_KEY_TAB           = 258,
        GLFW_KEY_BACKSPACE     = 259,
        GLFW_KEY_INSERT        = 260,
        GLFW_KEY_DELETE        = 261,
        GLFW_KEY_RIGHT         = 262,
        GLFW_KEY_LEFT          = 263,
        GLFW_KEY_DOWN          = 264,
        GLFW_KEY_UP            = 265,
        GLFW_KEY_PAGE_UP       = 266,
        GLFW_KEY_PAGE_DOWN     = 267,
        GLFW_KEY_HOME          = 268,
        GLFW_KEY_END           = 269,
        GLFW_KEY_CAPS_LOCK     = 280,
        GLFW_KEY_SCROLL_LOCK   = 281,
        GLFW_KEY_NUM_LOCK      = 282,
        GLFW_KEY_PRINT_SCREEN  = 283,
        GLFW_KEY_PAUSE         = 284,
        GLFW_KEY_F1            = 290,
        GLFW_KEY_F2            = 291,
        GLFW_KEY_F3            = 292,
        GLFW_KEY_F4            = 293,
        GLFW_KEY_F5            = 294,
        GLFW_KEY_F6            = 295,
        GLFW_KEY_F7            = 296,
        GLFW_KEY_F8            = 297,
        GLFW_KEY_F9            = 298,
        GLFW_KEY_F10           = 299,
        GLFW_KEY_F11           = 300,
        GLFW_KEY_F12           = 301,
        GLFW_KEY_F13           = 302,
        GLFW_KEY_F14           = 303,
        GLFW_KEY_F15           = 304,
        GLFW_KEY_F16           = 305,
        GLFW_KEY_F17           = 306,
        GLFW_KEY_F18           = 307,
        GLFW_KEY_F19           = 308,
        GLFW_KEY_F20           = 309,
        GLFW_KEY_F21           = 310,
        GLFW_KEY_F22           = 311,
        GLFW_KEY_F23           = 312,
        GLFW_KEY_F24           = 313,
        GLFW_KEY_F25           = 314,
        GLFW_KEY_KP_0          = 320,
        GLFW_KEY_KP_1          = 321,
        GLFW_KEY_KP_2          = 322,
        GLFW_KEY_KP_3          = 323,
        GLFW_KEY_KP_4          = 324,
        GLFW_KEY_KP_5          = 325,
        GLFW_KEY_KP_6          = 326,
        GLFW_KEY_KP_7          = 327,
        GLFW_KEY_KP_8          = 328,
        GLFW_KEY_KP_9          = 329,
        GLFW_KEY_KP_DECIMAL    = 330,
        GLFW_KEY_KP_DIVIDE     = 331,
        GLFW_KEY_KP_MULTIPLY   = 332,
        GLFW_KEY_KP_SUBTRACT   = 333,
        GLFW_KEY_KP_ADD        = 334,
        GLFW_KEY_KP_ENTER      = 335,
        GLFW_KEY_KP_EQUAL      = 336,
        GLFW_KEY_LEFT_SHIFT    = 340,
        GLFW_KEY_LEFT_CONTROL  = 341,
        GLFW_KEY_LEFT_ALT      = 342,
        GLFW_KEY_LEFT_SUPER    = 343,
        GLFW_KEY_RIGHT_SHIFT   = 344,
        GLFW_KEY_RIGHT_CONTROL = 345,
        GLFW_KEY_RIGHT_ALT     = 346,
        GLFW_KEY_RIGHT_SUPER   = 347,
        GLFW_KEY_MENU          = 348,
        GLFW_KEY_LAST          = GLFW_KEY_MENU;

    public static final int
        GLFW_MOD_SHIFT     = 0x1,
        GLFW_MOD_CONTROL   = 0x2,
        GLFW_MOD_ALT       = 0x4,
        GLFW_MOD_SUPER     = 0x8,
        GLFW_MOD_CAPS_LOCK = 0x10,
        GLFW_MOD_NUM_LOCK  = 0x20;

    public static final int
        GLFW_MOUSE_BUTTON_1      = 0,
        GLFW_MOUSE_BUTTON_2      = 1,
        GLFW_MOUSE_BUTTON_3      = 2,
        GLFW_MOUSE_BUTTON_4      = 3,
        GLFW_MOUSE_BUTTON_5      = 4,
        GLFW_MOUSE_BUTTON_6      = 5,
        GLFW_MOUSE_BUTTON_7      = 6,
        GLFW_MOUSE_BUTTON_8      = 7,
        GLFW_MOUSE_BUTTON_LAST   = GLFW_MOUSE_BUTTON_8,
        GLFW_MOUSE_BUTTON_LEFT   = GLFW_MOUSE_BUTTON_1,
        GLFW_MOUSE_BUTTON_RIGHT  = GLFW_MOUSE_BUTTON_2,
        GLFW_MOUSE_BUTTON_MIDDLE = GLFW_MOUSE_BUTTON_3;

    public static final int
        GLFW_JOYSTICK_1    = 0,
        GLFW_JOYSTICK_2    = 1,
        GLFW_JOYSTICK_3    = 2,
        GLFW_JOYSTICK_4    = 3,
        GLFW_JOYSTICK_5    = 4,
        GLFW_JOYSTICK_6    = 5,
        GLFW_JOYSTICK_7    = 6,
        GLFW_JOYSTICK_8    = 7,
        GLFW_JOYSTICK_9    = 8,
        GLFW_JOYSTICK_10   = 9,
        GLFW_JOYSTICK_11   = 10,
        GLFW_JOYSTICK_12   = 11,
        GLFW_JOYSTICK_13   = 12,
        GLFW_JOYSTICK_14   = 13,
        GLFW_JOYSTICK_15   = 14,
        GLFW_JOYSTICK_16   = 15,
        GLFW_JOYSTICK_LAST = GLFW_JOYSTICK_16;

    public static final int
        GLFW_GAMEPAD_BUTTON_A            = 0,
        GLFW_GAMEPAD_BUTTON_B            = 1,
        GLFW_GAMEPAD_BUTTON_X            = 2,
        GLFW_GAMEPAD_BUTTON_Y            = 3,
        GLFW_GAMEPAD_BUTTON_LEFT_BUMPER  = 4,
        GLFW_GAMEPAD_BUTTON_RIGHT_BUMPER = 5,
        GLFW_GAMEPAD_BUTTON_BACK         = 6,
        GLFW_GAMEPAD_BUTTON_START        = 7,
        GLFW_GAMEPAD_BUTTON_GUIDE        = 8,
        GLFW_GAMEPAD_BUTTON_LEFT_THUMB   = 9,
        GLFW_GAMEPAD_BUTTON_RIGHT_THUMB  = 10,
        GLFW_GAMEPAD_BUTTON_DPAD_UP      = 11,
        GLFW_GAMEPAD_BUTTON_DPAD_RIGHT   = 12,
        GLFW_GAMEPAD_BUTTON_DPAD_DOWN    = 13,
        GLFW_GAMEPAD_BUTTON_DPAD_LEFT    = 14,
        GLFW_GAMEPAD_BUTTON_LAST         = GLFW_GAMEPAD_BUTTON_DPAD_LEFT,
        GLFW_GAMEPAD_BUTTON_CROSS        = GLFW_GAMEPAD_BUTTON_A,
        GLFW_GAMEPAD_BUTTON_CIRCLE       = GLFW_GAMEPAD_BUTTON_B,
        GLFW_GAMEPAD_BUTTON_SQUARE       = GLFW_GAMEPAD_BUTTON_X,
        GLFW_GAMEPAD_BUTTON_TRIANGLE     = GLFW_GAMEPAD_BUTTON_Y;

    public static final int
        GLFW_GAMEPAD_AXIS_LEFT_X        = 0,
        GLFW_GAMEPAD_AXIS_LEFT_Y        = 1,
        GLFW_GAMEPAD_AXIS_RIGHT_X       = 2,
        GLFW_GAMEPAD_AXIS_RIGHT_Y       = 3,
        GLFW_GAMEPAD_AXIS_LEFT_TRIGGER  = 4,
        GLFW_GAMEPAD_AXIS_RIGHT_TRIGGER = 5,
        GLFW_GAMEPAD_AXIS_LAST          = GLFW_GAMEPAD_AXIS_RIGHT_TRIGGER;

    public static final int
        GLFW_NO_ERROR              = 0,
        GLFW_NOT_INITIALIZED       = 0x10001,
        GLFW_NO_CURRENT_CONTEXT    = 0x10002,
        GLFW_INVALID_ENUM          = 0x10003,
        GLFW_INVALID_VALUE         = 0x10004,
        GLFW_OUT_OF_MEMORY         = 0x10005,
        GLFW_API_UNAVAILABLE       = 0x10006,
        GLFW_VERSION_UNAVAILABLE   = 0x10007,
        GLFW_PLATFORM_ERROR        = 0x10008,
        GLFW_FORMAT_UNAVAILABLE    = 0x10009,
        GLFW_NO_WINDOW_CONTEXT     = 0x1000A,
        GLFW_CURSOR_UNAVAILABLE    = 0x1000B,
        GLFW_FEATURE_UNAVAILABLE   = 0x1000C,
        GLFW_FEATURE_UNIMPLEMENTED = 0x1000D,
        GLFW_PLATFORM_UNAVAILABLE  = 0x1000E;

    public static final int
        GLFW_FOCUSED                 = 0x20001,
        GLFW_ICONIFIED               = 0x20002,
        GLFW_RESIZABLE               = 0x20003,
        GLFW_VISIBLE                 = 0x20004,
        GLFW_DECORATED               = 0x20005,
        GLFW_AUTO_ICONIFY            = 0x20006,
        GLFW_FLOATING                = 0x20007,
        GLFW_MAXIMIZED               = 0x20008,
        GLFW_CENTER_CURSOR           = 0x20009,
        GLFW_TRANSPARENT_FRAMEBUFFER = 0x2000A,
        GLFW_HOVERED                 = 0x2000B,
        GLFW_FOCUS_ON_SHOW           = 0x2000C,
        GLFW_MOUSE_PASSTHROUGH       = 0x2000D,
        GLFW_POSITION_X              = 0x2000E,
        GLFW_POSITION_Y              = 0x2000F,
        GLFW_SOFT_FULLSCREEN         = 0x20010;

    public static final int
        GLFW_CURSOR                  = 0x33001,
        GLFW_STICKY_KEYS             = 0x33002,
        GLFW_STICKY_MOUSE_BUTTONS    = 0x33003,
        GLFW_LOCK_KEY_MODS           = 0x33004,
        GLFW_RAW_MOUSE_MOTION        = 0x33005,
        GLFW_UNLIMITED_MOUSE_BUTTONS = 0x33006,
        GLFW_IME                     = 0x33007;

    public static final int
        GLFW_CURSOR_NORMAL   = 0x34001,
        GLFW_CURSOR_HIDDEN   = 0x34002,
        GLFW_CURSOR_DISABLED = 0x34003,
        GLFW_CURSOR_CAPTURED = 0x34004;

    public static final int
        GLFW_ARROW_CURSOR         = 0x36001,
        GLFW_IBEAM_CURSOR         = 0x36002,
        GLFW_CROSSHAIR_CURSOR     = 0x36003,
        GLFW_POINTING_HAND_CURSOR = 0x36004,
        GLFW_RESIZE_EW_CURSOR     = 0x36005,
        GLFW_RESIZE_NS_CURSOR     = 0x36006,
        GLFW_RESIZE_NWSE_CURSOR   = 0x36007,
        GLFW_RESIZE_NESW_CURSOR   = 0x36008,
        GLFW_RESIZE_ALL_CURSOR    = 0x36009,
        GLFW_NOT_ALLOWED_CURSOR   = 0x3600A,
        GLFW_HRESIZE_CURSOR       = GLFW_RESIZE_EW_CURSOR,
        GLFW_VRESIZE_CURSOR       = GLFW_RESIZE_NS_CURSOR,
        GLFW_HAND_CURSOR          = GLFW_POINTING_HAND_CURSOR;

    public static final int
        GLFW_CONNECTED    = 0x40001,
        GLFW_DISCONNECTED = 0x40002;

    public static final int GLFW_JOYSTICK_HAT_BUTTONS = 0x50001;

    public static final int GLFW_ANGLE_PLATFORM_TYPE = 0x50002;

    public static final int GLFW_ANY_POSITION = 0x80000000;

    public static final int GLFW_PLATFORM = 0x50003;

    public static final int GLFW_MANAGE_PREEDIT_CANDIDATE = 0x50004;

    public static final int
        GLFW_COCOA_CHDIR_RESOURCES = 0x51001,
        GLFW_COCOA_MENUBAR         = 0x51002;

    public static final int
        GLFW_X11_XCB_VULKAN_SURFACE = 0x52001,
        GLFW_X11_ONTHESPOT          = 0x52002;

    public static final int GLFW_WAYLAND_LIBDECOR = 0x53001;

    public static final int
        GLFW_ANY_PLATFORM     = 0x60000,
        GLFW_PLATFORM_WIN32   = 0x60001,
        GLFW_PLATFORM_COCOA   = 0x60002,
        GLFW_PLATFORM_WAYLAND = 0x60003,
        GLFW_PLATFORM_X11     = 0x60004,
        GLFW_PLATFORM_NULL    = 0x60005;

    public static final int GLFW_DONT_CARE = -1;

    public static final int
        GLFW_RED_BITS         = 0x21001,
        GLFW_GREEN_BITS       = 0x21002,
        GLFW_BLUE_BITS        = 0x21003,
        GLFW_ALPHA_BITS       = 0x21004,
        GLFW_DEPTH_BITS       = 0x21005,
        GLFW_STENCIL_BITS     = 0x21006,
        GLFW_ACCUM_RED_BITS   = 0x21007,
        GLFW_ACCUM_GREEN_BITS = 0x21008,
        GLFW_ACCUM_BLUE_BITS  = 0x21009,
        GLFW_ACCUM_ALPHA_BITS = 0x2100A,
        GLFW_AUX_BUFFERS      = 0x2100B,
        GLFW_STEREO           = 0x2100C,
        GLFW_SAMPLES          = 0x2100D,
        GLFW_SRGB_CAPABLE     = 0x2100E,
        GLFW_REFRESH_RATE     = 0x2100F,
        GLFW_DOUBLEBUFFER     = 0x21010;

    public static final int
        GLFW_CLIENT_API               = 0x22001,
        GLFW_CONTEXT_VERSION_MAJOR    = 0x22002,
        GLFW_CONTEXT_VERSION_MINOR    = 0x22003,
        GLFW_CONTEXT_REVISION         = 0x22004,
        GLFW_CONTEXT_ROBUSTNESS       = 0x22005,
        GLFW_OPENGL_FORWARD_COMPAT    = 0x22006,
        GLFW_CONTEXT_DEBUG            = 0x22007,
        GLFW_OPENGL_DEBUG_CONTEXT     = GLFW_CONTEXT_DEBUG,
        GLFW_OPENGL_PROFILE           = 0x22008,
        GLFW_CONTEXT_RELEASE_BEHAVIOR = 0x22009,
        GLFW_CONTEXT_NO_ERROR         = 0x2200A,
        GLFW_CONTEXT_CREATION_API     = 0x2200B,
        GLFW_SCALE_TO_MONITOR         = 0x2200C,
        GLFW_SCALE_FRAMEBUFFER        = 0x2200D;

    public static final int
        GLFW_COCOA_RETINA_FRAMEBUFFER = 0x23001,
        GLFW_COCOA_FRAME_NAME         = 0x23002,
        GLFW_COCOA_GRAPHICS_SWITCHING = 0x23003;

    public static final int
        GLFW_X11_CLASS_NAME    = 0x24001,
        GLFW_X11_INSTANCE_NAME = 0x24002;

    public static final int GLFW_WIN32_KEYBOARD_MENU = 0x25001;

    public static final int GLFW_WIN32_SHOWDEFAULT = 0x25002;

    public static final int GLFW_WAYLAND_APP_ID = 0x26001;

    public static final int
        GLFW_NO_API        = 0,
        GLFW_OPENGL_API    = 0x30001,
        GLFW_OPENGL_ES_API = 0x30002;

    public static final int
        GLFW_NO_ROBUSTNESS         = 0,
        GLFW_NO_RESET_NOTIFICATION = 0x31001,
        GLFW_LOSE_CONTEXT_ON_RESET = 0x31002;

    public static final int
        GLFW_OPENGL_ANY_PROFILE    = 0,
        GLFW_OPENGL_CORE_PROFILE   = 0x32001,
        GLFW_OPENGL_COMPAT_PROFILE = 0x32002;

    public static final int
        GLFW_ANY_RELEASE_BEHAVIOR   = 0,
        GLFW_RELEASE_BEHAVIOR_FLUSH = 0x35001,
        GLFW_RELEASE_BEHAVIOR_NONE  = 0x35002;

    public static final int
        GLFW_NATIVE_CONTEXT_API = 0x36001,
        GLFW_EGL_CONTEXT_API    = 0x36002,
        GLFW_OSMESA_CONTEXT_API = 0x36003;

    public static final int
        GLFW_ANGLE_PLATFORM_TYPE_NONE     = 0x37001,
        GLFW_ANGLE_PLATFORM_TYPE_OPENGL   = 0x37002,
        GLFW_ANGLE_PLATFORM_TYPE_OPENGLES = 0x37003,
        GLFW_ANGLE_PLATFORM_TYPE_D3D9     = 0x37004,
        GLFW_ANGLE_PLATFORM_TYPE_D3D11    = 0x37005,
        GLFW_ANGLE_PLATFORM_TYPE_VULKAN   = 0x37007,
        GLFW_ANGLE_PLATFORM_TYPE_METAL    = 0x37008;

    public static final int
        GLFW_WAYLAND_PREFER_LIBDECOR  = 0x38001,
        GLFW_WAYLAND_DISABLE_LIBDECOR = 0x38002;

    protected GLFW() {
        throw new UnsupportedOperationException();
    }

    // --- [ glfwInit ] ---

    /** {@code int glfwInit(void)} */
    public static @NativeType("int") boolean glfwInit() {
        EventLoop.check();
        return $.Init();
    }

    // --- [ glfwTerminate ] ---

    /** {@code void glfwTerminate(void)} */
    public static void glfwTerminate() {
        $.Terminate();
    }

    // --- [ glfwInitHint ] ---

    /** {@code void glfwInitHint(int hint, int value)} */
    public static void glfwInitHint(int hint, int value) {
        $.InitHint(hint, value);
    }

    // --- [ glfwInitAllocator ] ---

    /** {@code void glfwInitAllocator(GLFWallocator const * allocator)} */
    public static void nglfwInitAllocator(long allocator) {
        if (CHECKS) {
            if (allocator != NULL) {
                GLFWAllocator.validate(allocator);
            }
        }
        $.InitAllocator(allocator);
    }

    /** {@code void glfwInitAllocator(GLFWallocator const * allocator)} */
    public static void glfwInitAllocator(@Nullable @NativeType("GLFWallocator const *") GLFWAllocator allocator) {
        nglfwInitAllocator(memAddressSafe(allocator));
    }

    // --- [ glfwGetVersion ] ---

    /** {@code void glfwGetVersion(int * major, int * minor, int * rev)} */
    public static void glfwGetVersion(@Nullable @NativeType("int *") IntBuffer major, @Nullable @NativeType("int *") IntBuffer minor, @Nullable @NativeType("int *") IntBuffer rev) {
        if (CHECKS) {
            checkSafe(major, 1);
            checkSafe(minor, 1);
            checkSafe(rev, 1);
        }
        $.GetVersion(memAddressSafe(major), memAddressSafe(minor), memAddressSafe(rev));
    }

    // --- [ glfwGetVersionString ] ---

    /** {@code char const * glfwGetVersionString(void)} */
    public static @NativeType("char const *") String glfwGetVersionString() {
        var __result = $.GetVersionString();
        return memASCII(__result);
    }

    // --- [ glfwGetError ] ---

    /** {@code int glfwGetError(char const ** description)} */
    public static int glfwGetError(@Nullable @NativeType("char const **") PointerBuffer description) {
        if (CHECKS) {
            checkSafe(description, 1);
        }
        return $.GetError(memAddressSafe(description));
    }

    // --- [ glfwSetErrorCallback ] ---

    /** {@code GLFWerrorfun glfwSetErrorCallback(GLFWerrorfun cbfun)} */
    public static @Nullable @NativeType("GLFWerrorfun") GLFWErrorCallback glfwSetErrorCallback(@Nullable @NativeType("GLFWerrorfun") GLFWErrorCallback cbfun) {
        return GLFWErrorCallback.createSafe($.SetErrorCallback(memAddressSafe(cbfun)));
    }

    // --- [ glfwGetPlatform ] ---

    /** {@code int glfwGetPlatform(void)} */
    public static int glfwGetPlatform() {
        return $.GetPlatform();
    }

    // --- [ glfwPlatformSupported ] ---

    /** {@code int glfwPlatformSupported(int platform)} */
    public static @NativeType("int") boolean glfwPlatformSupported(int platform) {
        return $.PlatformSupported(platform);
    }

    // --- [ glfwGetMonitors ] ---

    /** {@code GLFWmonitor ** glfwGetMonitors(int * count)} */
    public static @Nullable @NativeType("GLFWmonitor **") PointerBuffer glfwGetMonitors() {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        var count = stack.callocInt(1);
        try {
            var __result = $.GetMonitors(memAddress(count));
            return memPointerBufferSafe(__result, count.get(0));
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ glfwGetPrimaryMonitor ] ---

    /** {@code GLFWmonitor * glfwGetPrimaryMonitor(void)} */
    public static @NativeType("GLFWmonitor *") long glfwGetPrimaryMonitor() {
        return $.GetPrimaryMonitor();
    }

    // --- [ glfwGetMonitorPos ] ---

    /** {@code void glfwGetMonitorPos(GLFWmonitor * monitor, int * xpos, int * ypos)} */
    public static void glfwGetMonitorPos(@NativeType("GLFWmonitor *") long monitor, @Nullable @NativeType("int *") IntBuffer xpos, @Nullable @NativeType("int *") IntBuffer ypos) {
        if (CHECKS) {
            checkSafe(xpos, 1);
            checkSafe(ypos, 1);
        }
        $.GetMonitorPos(monitor, memAddressSafe(xpos), memAddressSafe(ypos));
    }

    // --- [ glfwGetMonitorWorkarea ] ---

    /** {@code void glfwGetMonitorWorkarea(GLFWmonitor * monitor, int * xpos, int * ypos, int * width, int * height)} */
    public static void glfwGetMonitorWorkarea(@NativeType("GLFWmonitor *") long monitor, @Nullable @NativeType("int *") IntBuffer xpos, @Nullable @NativeType("int *") IntBuffer ypos, @Nullable @NativeType("int *") IntBuffer width, @Nullable @NativeType("int *") IntBuffer height) {
        if (CHECKS) {
            checkSafe(xpos, 1);
            checkSafe(ypos, 1);
            checkSafe(width, 1);
            checkSafe(height, 1);
        }
        $.GetMonitorWorkarea(monitor, memAddressSafe(xpos), memAddressSafe(ypos), memAddressSafe(width), memAddressSafe(height));
    }

    // --- [ glfwGetMonitorPhysicalSize ] ---

    /** {@code void glfwGetMonitorPhysicalSize(GLFWmonitor * monitor, int * widthMM, int * heightMM)} */
    public static void glfwGetMonitorPhysicalSize(@NativeType("GLFWmonitor *") long monitor, @Nullable @NativeType("int *") IntBuffer widthMM, @Nullable @NativeType("int *") IntBuffer heightMM) {
        if (CHECKS) {
            checkSafe(widthMM, 1);
            checkSafe(heightMM, 1);
        }
        $.GetMonitorPhysicalSize(monitor, memAddressSafe(widthMM), memAddressSafe(heightMM));
    }

    // --- [ glfwGetMonitorContentScale ] ---

    /** {@code void glfwGetMonitorContentScale(GLFWmonitor * monitor, float * xscale, float * yscale)} */
    public static void glfwGetMonitorContentScale(@NativeType("GLFWmonitor *") long monitor, @Nullable @NativeType("float *") FloatBuffer xscale, @Nullable @NativeType("float *") FloatBuffer yscale) {
        if (CHECKS) {
            checkSafe(xscale, 1);
            checkSafe(yscale, 1);
        }
        $.GetMonitorContentScale(monitor, memAddressSafe(xscale), memAddressSafe(yscale));
    }

    // --- [ glfwGetMonitorName ] ---

    /** {@code char const * glfwGetMonitorName(GLFWmonitor * monitor)} */
    public static @Nullable @NativeType("char const *") String glfwGetMonitorName(@NativeType("GLFWmonitor *") long monitor) {
        var __result = $.GetMonitorName(monitor);
        return memUTF8Safe(__result);
    }

    // --- [ glfwSetMonitorUserPointer ] ---

    /** {@code void glfwSetMonitorUserPointer(GLFWmonitor * monitor, void * pointer)} */
    public static void glfwSetMonitorUserPointer(@NativeType("GLFWmonitor *") long monitor, @NativeType("void *") long pointer) {
        $.SetMonitorUserPointer(monitor, pointer);
    }

    // --- [ glfwGetMonitorUserPointer ] ---

    /** {@code void * glfwGetMonitorUserPointer(GLFWmonitor * monitor)} */
    public static @NativeType("void *") long glfwGetMonitorUserPointer(@NativeType("GLFWmonitor *") long monitor) {
        return $.GetMonitorUserPointer(monitor);
    }

    // --- [ glfwSetMonitorCallback ] ---

    /** {@code GLFWmonitorfun glfwSetMonitorCallback(GLFWmonitorfun cbfun)} */
    public static @Nullable @NativeType("GLFWmonitorfun") GLFWMonitorCallback glfwSetMonitorCallback(@Nullable @NativeType("GLFWmonitorfun") GLFWMonitorCallback cbfun) {
        return GLFWMonitorCallback.createSafe($.SetMonitorCallback(memAddressSafe(cbfun)));
    }

    // --- [ glfwGetVideoModes ] ---

    /** {@code GLFWvidmode const * glfwGetVideoModes(GLFWmonitor * monitor, int * count)} */
    public static @NativeType("GLFWvidmode const *") GLFWVidMode.@Nullable Buffer glfwGetVideoModes(@NativeType("GLFWmonitor *") long monitor) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        var count = stack.callocInt(1);
        try {
            var __result = $.GetVideoModes(monitor, memAddress(count));
            return GLFWVidMode.createSafe(__result, count.get(0));
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ glfwGetVideoMode ] ---

    /** {@code GLFWvidmode const * glfwGetVideoMode(GLFWmonitor * monitor)} */
    public static @Nullable @NativeType("GLFWvidmode const *") GLFWVidMode glfwGetVideoMode(@NativeType("GLFWmonitor *") long monitor) {
        var __result = $.GetVideoMode(monitor);
        return GLFWVidMode.createSafe(__result);
    }

    // --- [ glfwSetGamma ] ---

    /** {@code void glfwSetGamma(GLFWmonitor * monitor, float gamma)} */
    public static void glfwSetGamma(@NativeType("GLFWmonitor *") long monitor, float gamma) {
        $.SetGamma(monitor, gamma);
    }

    // --- [ glfwGetGammaRamp ] ---

    /** {@code GLFWgammaramp const * glfwGetGammaRamp(GLFWmonitor * monitor)} */
    public static @Nullable @NativeType("GLFWgammaramp const *") GLFWGammaRamp glfwGetGammaRamp(@NativeType("GLFWmonitor *") long monitor) {
        var __result = $.GetGammaRamp(monitor);
        return GLFWGammaRamp.createSafe(__result);
    }

    // --- [ glfwSetGammaRamp ] ---

    /** {@code void glfwSetGammaRamp(GLFWmonitor * monitor, GLFWgammaramp const * ramp)} */
    public static void nglfwSetGammaRamp(long monitor, long ramp) {
        if (CHECKS) {
            GLFWGammaRamp.validate(ramp);
        }
        $.SetGammaRamp(monitor, ramp);
    }

    /** {@code void glfwSetGammaRamp(GLFWmonitor * monitor, GLFWgammaramp const * ramp)} */
    public static void glfwSetGammaRamp(@NativeType("GLFWmonitor *") long monitor, @NativeType("GLFWgammaramp const *") GLFWGammaRamp ramp) {
        nglfwSetGammaRamp(monitor, ramp.address());
    }

    // --- [ glfwDefaultWindowHints ] ---

    /** {@code void glfwDefaultWindowHints(void)} */
    public static void glfwDefaultWindowHints() {
        $.DefaultWindowHints();
    }

    // --- [ glfwWindowHint ] ---

    /** {@code void glfwWindowHint(int hint, int value)} */
    public static void glfwWindowHint(int hint, int value) {
        $.WindowHint(hint, value);
    }

    // --- [ glfwWindowHintString ] ---

    /** {@code void glfwWindowHintString(int hint, char const * value)} */
    public static void glfwWindowHintString(int hint, @NativeType("char const *") ByteBuffer value) {
        if (CHECKS) {
            checkNT1(value);
        }
        $.WindowHintString(hint, memAddress(value));
    }

    /** {@code void glfwWindowHintString(int hint, char const * value)} */
    public static void glfwWindowHintString(int hint, @NativeType("char const *") CharSequence value) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(value, true);
            var valueEncoded = stack.getPointerAddress();
            $.WindowHintString(hint, valueEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ glfwCreateWindow ] ---

    /** {@code GLFWwindow * glfwCreateWindow(int width, int height, char const * title, GLFWmonitor * monitor, GLFWwindow * share)} */
    public static @NativeType("GLFWwindow *") long glfwCreateWindow(int width, int height, @NativeType("char const *") ByteBuffer title, @NativeType("GLFWmonitor *") long monitor, @NativeType("GLFWwindow *") long share) {
        if (CHECKS) {
            checkNT1(title);
        }
        return $.CreateWindow(width, height, memAddress(title), monitor, share);
    }

    /** {@code GLFWwindow * glfwCreateWindow(int width, int height, char const * title, GLFWmonitor * monitor, GLFWwindow * share)} */
    public static @NativeType("GLFWwindow *") long glfwCreateWindow(int width, int height, @NativeType("char const *") CharSequence title, @NativeType("GLFWmonitor *") long monitor, @NativeType("GLFWwindow *") long share) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(title, true);
            var titleEncoded = stack.getPointerAddress();
            return $.CreateWindow(width, height, titleEncoded, monitor, share);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ glfwDestroyWindow ] ---

    /** {@code void glfwDestroyWindow(GLFWwindow * window)} */
    public static void glfwDestroyWindow(@NativeType("GLFWwindow *") long window) {
        $.DestroyWindow(window);
    }

    // --- [ glfwWindowShouldClose ] ---

    /** {@code int glfwWindowShouldClose(GLFWwindow * window)} */
    public static @NativeType("int") boolean glfwWindowShouldClose(@NativeType("GLFWwindow *") long window) {
        return $.WindowShouldClose(window);
    }

    // --- [ glfwSetWindowShouldClose ] ---

    /** {@code void glfwSetWindowShouldClose(GLFWwindow * window, int value)} */
    public static void glfwSetWindowShouldClose(@NativeType("GLFWwindow *") long window, @NativeType("int") boolean value) {
        $.SetWindowShouldClose(window, value);
    }

    // --- [ glfwGetWindowTitle ] ---

    /** {@code char const * glfwGetWindowTitle(GLFWwindow * window)} */
    public static @Nullable @NativeType("char const *") String glfwGetWindowTitle(@NativeType("GLFWwindow *") long window) {
        var __result = $.GetWindowTitle(window);
        return memUTF8Safe(__result);
    }

    // --- [ glfwSetWindowTitle ] ---

    /** {@code void glfwSetWindowTitle(GLFWwindow * window, char const * title)} */
    public static void glfwSetWindowTitle(@NativeType("GLFWwindow *") long window, @NativeType("char const *") ByteBuffer title) {
        if (CHECKS) {
            checkNT1(title);
        }
        $.SetWindowTitle(window, memAddress(title));
    }

    /** {@code void glfwSetWindowTitle(GLFWwindow * window, char const * title)} */
    public static void glfwSetWindowTitle(@NativeType("GLFWwindow *") long window, @NativeType("char const *") CharSequence title) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(title, true);
            var titleEncoded = stack.getPointerAddress();
            $.SetWindowTitle(window, titleEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ glfwSetWindowIcon ] ---

    /** {@code void glfwSetWindowIcon(GLFWwindow * window, int count, GLFWimage const * images)} */
    public static void nglfwSetWindowIcon(long window, int count, long images) {
        if (CHECKS) {
            if (images != NULL) {
                Struct.validate(images, count, GLFWImage.SIZEOF, GLFWImage::validate);
            }
        }
        $.SetWindowIcon(window, count, images);
    }

    /** {@code void glfwSetWindowIcon(GLFWwindow * window, int count, GLFWimage const * images)} */
    public static void glfwSetWindowIcon(@NativeType("GLFWwindow *") long window, @NativeType("GLFWimage const *") GLFWImage.@Nullable Buffer images) {
        nglfwSetWindowIcon(window, remainingSafe(images), memAddressSafe(images));
    }

    // --- [ glfwGetWindowPos ] ---

    /** {@code void glfwGetWindowPos(GLFWwindow * window, int * xpos, int * ypos)} */
    public static void glfwGetWindowPos(@NativeType("GLFWwindow *") long window, @Nullable @NativeType("int *") IntBuffer xpos, @Nullable @NativeType("int *") IntBuffer ypos) {
        if (CHECKS) {
            checkSafe(xpos, 1);
            checkSafe(ypos, 1);
        }
        $.GetWindowPos(window, memAddressSafe(xpos), memAddressSafe(ypos));
    }

    // --- [ glfwSetWindowPos ] ---

    /** {@code void glfwSetWindowPos(GLFWwindow * window, int xpos, int ypos)} */
    public static void glfwSetWindowPos(@NativeType("GLFWwindow *") long window, int xpos, int ypos) {
        $.SetWindowPos(window, xpos, ypos);
    }

    // --- [ glfwGetWindowSize ] ---

    /** {@code void glfwGetWindowSize(GLFWwindow * window, int * width, int * height)} */
    public static void glfwGetWindowSize(@NativeType("GLFWwindow *") long window, @Nullable @NativeType("int *") IntBuffer width, @Nullable @NativeType("int *") IntBuffer height) {
        if (CHECKS) {
            checkSafe(width, 1);
            checkSafe(height, 1);
        }
        $.GetWindowSize(window, memAddressSafe(width), memAddressSafe(height));
    }

    // --- [ glfwSetWindowSizeLimits ] ---

    /** {@code void glfwSetWindowSizeLimits(GLFWwindow * window, int minwidth, int minheight, int maxwidth, int maxheight)} */
    public static void glfwSetWindowSizeLimits(@NativeType("GLFWwindow *") long window, int minwidth, int minheight, int maxwidth, int maxheight) {
        $.SetWindowSizeLimits(window, minwidth, minheight, maxwidth, maxheight);
    }

    // --- [ glfwSetWindowAspectRatio ] ---

    /** {@code void glfwSetWindowAspectRatio(GLFWwindow * window, int numer, int denom)} */
    public static void glfwSetWindowAspectRatio(@NativeType("GLFWwindow *") long window, int numer, int denom) {
        $.SetWindowAspectRatio(window, numer, denom);
    }

    // --- [ glfwSetWindowSize ] ---

    /** {@code void glfwSetWindowSize(GLFWwindow * window, int width, int height)} */
    public static void glfwSetWindowSize(@NativeType("GLFWwindow *") long window, int width, int height) {
        $.SetWindowSize(window, width, height);
    }

    // --- [ glfwGetFramebufferSize ] ---

    /** {@code void glfwGetFramebufferSize(GLFWwindow * window, int * width, int * height)} */
    public static void glfwGetFramebufferSize(@NativeType("GLFWwindow *") long window, @Nullable @NativeType("int *") IntBuffer width, @Nullable @NativeType("int *") IntBuffer height) {
        if (CHECKS) {
            checkSafe(width, 1);
            checkSafe(height, 1);
        }
        $.GetFramebufferSize(window, memAddressSafe(width), memAddressSafe(height));
    }

    // --- [ glfwGetWindowFrameSize ] ---

    /** {@code void glfwGetWindowFrameSize(GLFWwindow * window, int * left, int * top, int * right, int * bottom)} */
    public static void glfwGetWindowFrameSize(@NativeType("GLFWwindow *") long window, @Nullable @NativeType("int *") IntBuffer left, @Nullable @NativeType("int *") IntBuffer top, @Nullable @NativeType("int *") IntBuffer right, @Nullable @NativeType("int *") IntBuffer bottom) {
        if (CHECKS) {
            checkSafe(left, 1);
            checkSafe(top, 1);
            checkSafe(right, 1);
            checkSafe(bottom, 1);
        }
        $.GetWindowFrameSize(window, memAddressSafe(left), memAddressSafe(top), memAddressSafe(right), memAddressSafe(bottom));
    }

    // --- [ glfwGetWindowContentScale ] ---

    /** {@code void glfwGetWindowContentScale(GLFWwindow * window, float * xscale, float * yscale)} */
    public static void glfwGetWindowContentScale(@NativeType("GLFWwindow *") long window, @Nullable @NativeType("float *") FloatBuffer xscale, @Nullable @NativeType("float *") FloatBuffer yscale) {
        if (CHECKS) {
            checkSafe(xscale, 1);
            checkSafe(yscale, 1);
        }
        $.GetWindowContentScale(window, memAddressSafe(xscale), memAddressSafe(yscale));
    }

    // --- [ glfwGetWindowOpacity ] ---

    /** {@code float glfwGetWindowOpacity(GLFWwindow * window)} */
    public static float glfwGetWindowOpacity(@NativeType("GLFWwindow *") long window) {
        return $.GetWindowOpacity(window);
    }

    // --- [ glfwSetWindowOpacity ] ---

    /** {@code void glfwSetWindowOpacity(GLFWwindow * window, float opacity)} */
    public static void glfwSetWindowOpacity(@NativeType("GLFWwindow *") long window, float opacity) {
        $.SetWindowOpacity(window, opacity);
    }

    // --- [ glfwIconifyWindow ] ---

    /** {@code void glfwIconifyWindow(GLFWwindow * window)} */
    public static void glfwIconifyWindow(@NativeType("GLFWwindow *") long window) {
        $.IconifyWindow(window);
    }

    // --- [ glfwRestoreWindow ] ---

    /** {@code void glfwRestoreWindow(GLFWwindow * window)} */
    public static void glfwRestoreWindow(@NativeType("GLFWwindow *") long window) {
        $.RestoreWindow(window);
    }

    // --- [ glfwMaximizeWindow ] ---

    /** {@code void glfwMaximizeWindow(GLFWwindow * window)} */
    public static void glfwMaximizeWindow(@NativeType("GLFWwindow *") long window) {
        $.MaximizeWindow(window);
    }

    // --- [ glfwShowWindow ] ---

    /** {@code void glfwShowWindow(GLFWwindow * window)} */
    public static void glfwShowWindow(@NativeType("GLFWwindow *") long window) {
        $.ShowWindow(window);
    }

    // --- [ glfwHideWindow ] ---

    /** {@code void glfwHideWindow(GLFWwindow * window)} */
    public static void glfwHideWindow(@NativeType("GLFWwindow *") long window) {
        $.HideWindow(window);
    }

    // --- [ glfwFocusWindow ] ---

    /** {@code void glfwFocusWindow(GLFWwindow * window)} */
    public static void glfwFocusWindow(@NativeType("GLFWwindow *") long window) {
        $.FocusWindow(window);
    }

    // --- [ glfwRequestWindowAttention ] ---

    /** {@code void glfwRequestWindowAttention(GLFWwindow * window)} */
    public static void glfwRequestWindowAttention(@NativeType("GLFWwindow *") long window) {
        $.RequestWindowAttention(window);
    }

    // --- [ glfwGetWindowMonitor ] ---

    /** {@code GLFWmonitor * glfwGetWindowMonitor(GLFWwindow * window)} */
    public static @NativeType("GLFWmonitor *") long glfwGetWindowMonitor(@NativeType("GLFWwindow *") long window) {
        return $.GetWindowMonitor(window);
    }

    // --- [ glfwSetWindowMonitor ] ---

    /** {@code void glfwSetWindowMonitor(GLFWwindow * window, GLFWmonitor * monitor, int xpos, int ypos, int width, int height, int refreshRate)} */
    public static void glfwSetWindowMonitor(@NativeType("GLFWwindow *") long window, @NativeType("GLFWmonitor *") long monitor, int xpos, int ypos, int width, int height, int refreshRate) {
        $.SetWindowMonitor(window, monitor, xpos, ypos, width, height, refreshRate);
    }

    // --- [ glfwGetWindowAttrib ] ---

    /** {@code int glfwGetWindowAttrib(GLFWwindow * window, int attrib)} */
    public static int glfwGetWindowAttrib(@NativeType("GLFWwindow *") long window, int attrib) {
        return $.GetWindowAttrib(window, attrib);
    }

    // --- [ glfwSetWindowAttrib ] ---

    /** {@code void glfwSetWindowAttrib(GLFWwindow * window, int attrib, int value)} */
    public static void glfwSetWindowAttrib(@NativeType("GLFWwindow *") long window, int attrib, int value) {
        $.SetWindowAttrib(window, attrib, value);
    }

    // --- [ glfwSetWindowUserPointer ] ---

    /** {@code void glfwSetWindowUserPointer(GLFWwindow * window, void * pointer)} */
    public static void glfwSetWindowUserPointer(@NativeType("GLFWwindow *") long window, @NativeType("void *") long pointer) {
        $.SetWindowUserPointer(window, pointer);
    }

    // --- [ glfwGetWindowUserPointer ] ---

    /** {@code void * glfwGetWindowUserPointer(GLFWwindow * window)} */
    public static @NativeType("void *") long glfwGetWindowUserPointer(@NativeType("GLFWwindow *") long window) {
        return $.GetWindowUserPointer(window);
    }

    // --- [ glfwSetWindowPosCallback ] ---

    /** {@code GLFWwindowposfun glfwSetWindowPosCallback(GLFWwindow * window, GLFWwindowposfun cbfun)} */
    public static @Nullable @NativeType("GLFWwindowposfun") GLFWWindowPosCallback glfwSetWindowPosCallback(@NativeType("GLFWwindow *") long window, @Nullable @NativeType("GLFWwindowposfun") GLFWWindowPosCallback cbfun) {
        return GLFWWindowPosCallback.createSafe($.SetWindowPosCallback(window, memAddressSafe(cbfun)));
    }

    // --- [ glfwSetWindowSizeCallback ] ---

    /** {@code GLFWwindowsizefun glfwSetWindowSizeCallback(GLFWwindow * window, GLFWwindowsizefun cbfun)} */
    public static @Nullable @NativeType("GLFWwindowsizefun") GLFWWindowSizeCallback glfwSetWindowSizeCallback(@NativeType("GLFWwindow *") long window, @Nullable @NativeType("GLFWwindowsizefun") GLFWWindowSizeCallback cbfun) {
        return GLFWWindowSizeCallback.createSafe($.SetWindowSizeCallback(window, memAddressSafe(cbfun)));
    }

    // --- [ glfwSetWindowCloseCallback ] ---

    /** {@code GLFWwindowclosefun glfwSetWindowCloseCallback(GLFWwindow * window, GLFWwindowclosefun cbfun)} */
    public static @Nullable @NativeType("GLFWwindowclosefun") GLFWWindowCloseCallback glfwSetWindowCloseCallback(@NativeType("GLFWwindow *") long window, @Nullable @NativeType("GLFWwindowclosefun") GLFWWindowCloseCallback cbfun) {
        return GLFWWindowCloseCallback.createSafe($.SetWindowCloseCallback(window, memAddressSafe(cbfun)));
    }

    // --- [ glfwSetWindowRefreshCallback ] ---

    /** {@code GLFWwindowrefreshfun glfwSetWindowRefreshCallback(GLFWwindow * window, GLFWwindowrefreshfun cbfun)} */
    public static @Nullable @NativeType("GLFWwindowrefreshfun") GLFWWindowRefreshCallback glfwSetWindowRefreshCallback(@NativeType("GLFWwindow *") long window, @Nullable @NativeType("GLFWwindowrefreshfun") GLFWWindowRefreshCallback cbfun) {
        return GLFWWindowRefreshCallback.createSafe($.SetWindowRefreshCallback(window, memAddressSafe(cbfun)));
    }

    // --- [ glfwSetWindowFocusCallback ] ---

    /** {@code GLFWwindowfocusfun glfwSetWindowFocusCallback(GLFWwindow * window, GLFWwindowfocusfun cbfun)} */
    public static @Nullable @NativeType("GLFWwindowfocusfun") GLFWWindowFocusCallback glfwSetWindowFocusCallback(@NativeType("GLFWwindow *") long window, @Nullable @NativeType("GLFWwindowfocusfun") GLFWWindowFocusCallback cbfun) {
        return GLFWWindowFocusCallback.createSafe($.SetWindowFocusCallback(window, memAddressSafe(cbfun)));
    }

    // --- [ glfwSetWindowIconifyCallback ] ---

    /** {@code GLFWwindowiconifyfun glfwSetWindowIconifyCallback(GLFWwindow * window, GLFWwindowiconifyfun cbfun)} */
    public static @Nullable @NativeType("GLFWwindowiconifyfun") GLFWWindowIconifyCallback glfwSetWindowIconifyCallback(@NativeType("GLFWwindow *") long window, @Nullable @NativeType("GLFWwindowiconifyfun") GLFWWindowIconifyCallback cbfun) {
        return GLFWWindowIconifyCallback.createSafe($.SetWindowIconifyCallback(window, memAddressSafe(cbfun)));
    }

    // --- [ glfwSetWindowMaximizeCallback ] ---

    /** {@code GLFWwindowmaximizefun glfwSetWindowMaximizeCallback(GLFWwindow * window, GLFWwindowmaximizefun cbfun)} */
    public static @Nullable @NativeType("GLFWwindowmaximizefun") GLFWWindowMaximizeCallback glfwSetWindowMaximizeCallback(@NativeType("GLFWwindow *") long window, @Nullable @NativeType("GLFWwindowmaximizefun") GLFWWindowMaximizeCallback cbfun) {
        return GLFWWindowMaximizeCallback.createSafe($.SetWindowMaximizeCallback(window, memAddressSafe(cbfun)));
    }

    // --- [ glfwSetFramebufferSizeCallback ] ---

    /** {@code GLFWframebuffersizefun glfwSetFramebufferSizeCallback(GLFWwindow * window, GLFWframebuffersizefun cbfun)} */
    public static @Nullable @NativeType("GLFWframebuffersizefun") GLFWFramebufferSizeCallback glfwSetFramebufferSizeCallback(@NativeType("GLFWwindow *") long window, @Nullable @NativeType("GLFWframebuffersizefun") GLFWFramebufferSizeCallback cbfun) {
        return GLFWFramebufferSizeCallback.createSafe($.SetFramebufferSizeCallback(window, memAddressSafe(cbfun)));
    }

    // --- [ glfwSetWindowContentScaleCallback ] ---

    /** {@code GLFWwindowcontentscalefun glfwSetWindowContentScaleCallback(GLFWwindow * window, GLFWwindowcontentscalefun cbfun)} */
    public static @Nullable @NativeType("GLFWwindowcontentscalefun") GLFWWindowContentScaleCallback glfwSetWindowContentScaleCallback(@NativeType("GLFWwindow *") long window, @Nullable @NativeType("GLFWwindowcontentscalefun") GLFWWindowContentScaleCallback cbfun) {
        return GLFWWindowContentScaleCallback.createSafe($.SetWindowContentScaleCallback(window, memAddressSafe(cbfun)));
    }

    // --- [ glfwPollEvents ] ---

    /** {@code void glfwPollEvents(void)} */
    public static void glfwPollEvents() {
        $.PollEvents();
    }

    // --- [ glfwWaitEvents ] ---

    /** {@code void glfwWaitEvents(void)} */
    public static void glfwWaitEvents() {
        $.WaitEvents();
    }

    // --- [ glfwWaitEventsTimeout ] ---

    /** {@code void glfwWaitEventsTimeout(double timeout)} */
    public static void glfwWaitEventsTimeout(double timeout) {
        $.WaitEventsTimeout(timeout);
    }

    // --- [ glfwPostEmptyEvent ] ---

    /** {@code void glfwPostEmptyEvent(void)} */
    public static void glfwPostEmptyEvent() {
        $.PostEmptyEvent();
    }

    // --- [ glfwGetInputMode ] ---

    /** {@code int glfwGetInputMode(GLFWwindow * window, int mode)} */
    public static int glfwGetInputMode(@NativeType("GLFWwindow *") long window, int mode) {
        return $.GetInputMode(window, mode);
    }

    // --- [ glfwSetInputMode ] ---

    /** {@code void glfwSetInputMode(GLFWwindow * window, int mode, int value)} */
    public static void glfwSetInputMode(@NativeType("GLFWwindow *") long window, int mode, int value) {
        $.SetInputMode(window, mode, value);
    }

    // --- [ glfwRawMouseMotionSupported ] ---

    /** {@code int glfwRawMouseMotionSupported(void)} */
    public static @NativeType("int") boolean glfwRawMouseMotionSupported() {
        return $.RawMouseMotionSupported();
    }

    // --- [ glfwGetKeyName ] ---

    /** {@code char const * glfwGetKeyName(int key, int scancode)} */
    public static @Nullable @NativeType("char const *") String glfwGetKeyName(int key, int scancode) {
        var __result = $.GetKeyName(key, scancode);
        return memUTF8Safe(__result);
    }

    // --- [ glfwGetKeyScancode ] ---

    /** {@code int glfwGetKeyScancode(int key)} */
    public static int glfwGetKeyScancode(int key) {
        return $.GetKeyScancode(key);
    }

    // --- [ glfwGetKey ] ---

    /** {@code int glfwGetKey(GLFWwindow * window, int key)} */
    public static int glfwGetKey(@NativeType("GLFWwindow *") long window, int key) {
        return $.GetKey(window, key);
    }

    // --- [ glfwGetMouseButton ] ---

    /** {@code int glfwGetMouseButton(GLFWwindow * window, int button)} */
    public static int glfwGetMouseButton(@NativeType("GLFWwindow *") long window, int button) {
        return $.GetMouseButton(window, button);
    }

    // --- [ glfwGetCursorPos ] ---

    /** {@code void glfwGetCursorPos(GLFWwindow * window, double * xpos, double * ypos)} */
    public static void glfwGetCursorPos(@NativeType("GLFWwindow *") long window, @Nullable @NativeType("double *") DoubleBuffer xpos, @Nullable @NativeType("double *") DoubleBuffer ypos) {
        if (CHECKS) {
            checkSafe(xpos, 1);
            checkSafe(ypos, 1);
        }
        $.GetCursorPos(window, memAddressSafe(xpos), memAddressSafe(ypos));
    }

    // --- [ glfwSetCursorPos ] ---

    /** {@code void glfwSetCursorPos(GLFWwindow * window, double xpos, double ypos)} */
    public static void glfwSetCursorPos(@NativeType("GLFWwindow *") long window, double xpos, double ypos) {
        $.SetCursorPos(window, xpos, ypos);
    }

    // --- [ glfwCreateCursor ] ---

    /** {@code GLFWcursor * glfwCreateCursor(GLFWimage const * image, int xhot, int yhot)} */
    public static long nglfwCreateCursor(long image, int xhot, int yhot) {
        if (CHECKS) {
            GLFWImage.validate(image);
        }
        return $.CreateCursor(image, xhot, yhot);
    }

    /** {@code GLFWcursor * glfwCreateCursor(GLFWimage const * image, int xhot, int yhot)} */
    public static @NativeType("GLFWcursor *") long glfwCreateCursor(@NativeType("GLFWimage const *") GLFWImage image, int xhot, int yhot) {
        return nglfwCreateCursor(image.address(), xhot, yhot);
    }

    // --- [ glfwCreateStandardCursor ] ---

    /** {@code GLFWcursor * glfwCreateStandardCursor(int shape)} */
    public static @NativeType("GLFWcursor *") long glfwCreateStandardCursor(int shape) {
        return $.CreateStandardCursor(shape);
    }

    // --- [ glfwDestroyCursor ] ---

    /** {@code void glfwDestroyCursor(GLFWcursor * cursor)} */
    public static void glfwDestroyCursor(@NativeType("GLFWcursor *") long cursor) {
        $.DestroyCursor(cursor);
    }

    // --- [ glfwSetCursor ] ---

    /** {@code void glfwSetCursor(GLFWwindow * window, GLFWcursor * cursor)} */
    public static void glfwSetCursor(@NativeType("GLFWwindow *") long window, @NativeType("GLFWcursor *") long cursor) {
        $.SetCursor(window, cursor);
    }

    // --- [ glfwGetPreeditCursorRectangle ] ---

    /** {@code void glfwGetPreeditCursorRectangle(GLFWwindow * window, int * x, int * y, int * w, int * h)} */
    public static void glfwGetPreeditCursorRectangle(@NativeType("GLFWwindow *") long window, @Nullable @NativeType("int *") IntBuffer x, @Nullable @NativeType("int *") IntBuffer y, @Nullable @NativeType("int *") IntBuffer w, @Nullable @NativeType("int *") IntBuffer h) {
        if (CHECKS) {
            checkSafe(x, 1);
            checkSafe(y, 1);
            checkSafe(w, 1);
            checkSafe(h, 1);
        }
        $.GetPreeditCursorRectangle(window, memAddressSafe(x), memAddressSafe(y), memAddressSafe(w), memAddressSafe(h));
    }

    // --- [ glfwSetPreeditCursorRectangle ] ---

    /** {@code void glfwSetPreeditCursorRectangle(GLFWwindow * window, int x, int y, int w, int h)} */
    public static void glfwSetPreeditCursorRectangle(@NativeType("GLFWwindow *") long window, int x, int y, int w, int h) {
        $.SetPreeditCursorRectangle(window, x, y, w, h);
    }

    // --- [ glfwResetPreeditText ] ---

    /** {@code void glfwResetPreeditText(GLFWwindow * window)} */
    public static void glfwResetPreeditText(@NativeType("GLFWwindow *") long window) {
        $.ResetPreeditText(window);
    }

    // --- [ glfwSetTextInputFocus ] ---

    /** {@code void glfwSetTextInputFocus(GLFWwindow * window, int focused)} */
    public static void glfwSetTextInputFocus(@NativeType("GLFWwindow *") long window, @NativeType("int") boolean focused) {
        $.SetTextInputFocus(window, focused);
    }

    // --- [ glfwGetPreeditCandidate ] ---

    /** {@code unsigned int * glfwGetPreeditCandidate(GLFWwindow * window, int index, int * textCount)} */
    public static @Nullable @NativeType("unsigned int *") IntBuffer glfwGetPreeditCandidate(@NativeType("GLFWwindow *") long window, int index) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        var textCount = stack.callocInt(1);
        try {
            var __result = $.GetPreeditCandidate(window, index, memAddress(textCount));
            return memIntBufferSafe(__result, textCount.get(0));
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ glfwSetKeyCallback ] ---

    /** {@code GLFWkeyfun glfwSetKeyCallback(GLFWwindow * window, GLFWkeyfun cbfun)} */
    public static @Nullable @NativeType("GLFWkeyfun") GLFWKeyCallback glfwSetKeyCallback(@NativeType("GLFWwindow *") long window, @Nullable @NativeType("GLFWkeyfun") GLFWKeyCallback cbfun) {
        return GLFWKeyCallback.createSafe($.SetKeyCallback(window, memAddressSafe(cbfun)));
    }

    // --- [ glfwSetCharCallback ] ---

    /** {@code GLFWcharfun glfwSetCharCallback(GLFWwindow * window, GLFWcharfun cbfun)} */
    public static @Nullable @NativeType("GLFWcharfun") GLFWCharCallback glfwSetCharCallback(@NativeType("GLFWwindow *") long window, @Nullable @NativeType("GLFWcharfun") GLFWCharCallback cbfun) {
        return GLFWCharCallback.createSafe($.SetCharCallback(window, memAddressSafe(cbfun)));
    }

    // --- [ glfwSetCharModsCallback ] ---

    /** {@code GLFWcharmodsfun glfwSetCharModsCallback(GLFWwindow * window, GLFWcharmodsfun cbfun)} */
    public static @Nullable @NativeType("GLFWcharmodsfun") GLFWCharModsCallback glfwSetCharModsCallback(@NativeType("GLFWwindow *") long window, @Nullable @NativeType("GLFWcharmodsfun") GLFWCharModsCallback cbfun) {
        return GLFWCharModsCallback.createSafe($.SetCharModsCallback(window, memAddressSafe(cbfun)));
    }

    // --- [ glfwSetPreeditCallback ] ---

    /** {@code GLFWpreeditfun glfwSetPreeditCallback(GLFWwindow * window, GLFWpreeditfun cbfun)} */
    public static @Nullable @NativeType("GLFWpreeditfun") GLFWPreeditCallback glfwSetPreeditCallback(@NativeType("GLFWwindow *") long window, @Nullable @NativeType("GLFWpreeditfun") GLFWPreeditCallback cbfun) {
        return GLFWPreeditCallback.createSafe($.SetPreeditCallback(window, memAddressSafe(cbfun)));
    }

    // --- [ glfwSetIMEStatusCallback ] ---

    /** {@code GLFWimestatusfun glfwSetIMEStatusCallback(GLFWwindow * window, GLFWimestatusfun cbfun)} */
    public static @Nullable @NativeType("GLFWimestatusfun") GLFWIMEStatusCallback glfwSetIMEStatusCallback(@NativeType("GLFWwindow *") long window, @Nullable @NativeType("GLFWimestatusfun") GLFWIMEStatusCallback cbfun) {
        return GLFWIMEStatusCallback.createSafe($.SetIMEStatusCallback(window, memAddressSafe(cbfun)));
    }

    // --- [ glfwSetPreeditCandidateCallback ] ---

    /** {@code GLFWpreeditcandidatefun glfwSetPreeditCandidateCallback(GLFWwindow * window, GLFWpreeditcandidatefun cbfun)} */
    public static @Nullable @NativeType("GLFWpreeditcandidatefun") GLFWPreeditCandidateCallback glfwSetPreeditCandidateCallback(@NativeType("GLFWwindow *") long window, @Nullable @NativeType("GLFWpreeditcandidatefun") GLFWPreeditCandidateCallback cbfun) {
        return GLFWPreeditCandidateCallback.createSafe($.SetPreeditCandidateCallback(window, memAddressSafe(cbfun)));
    }

    // --- [ glfwSetMouseButtonCallback ] ---

    /** {@code GLFWmousebuttonfun glfwSetMouseButtonCallback(GLFWwindow * window, GLFWmousebuttonfun cbfun)} */
    public static @Nullable @NativeType("GLFWmousebuttonfun") GLFWMouseButtonCallback glfwSetMouseButtonCallback(@NativeType("GLFWwindow *") long window, @Nullable @NativeType("GLFWmousebuttonfun") GLFWMouseButtonCallback cbfun) {
        return GLFWMouseButtonCallback.createSafe($.SetMouseButtonCallback(window, memAddressSafe(cbfun)));
    }

    // --- [ glfwSetCursorPosCallback ] ---

    /** {@code GLFWcursorposfun glfwSetCursorPosCallback(GLFWwindow * window, GLFWcursorposfun cbfun)} */
    public static @Nullable @NativeType("GLFWcursorposfun") GLFWCursorPosCallback glfwSetCursorPosCallback(@NativeType("GLFWwindow *") long window, @Nullable @NativeType("GLFWcursorposfun") GLFWCursorPosCallback cbfun) {
        return GLFWCursorPosCallback.createSafe($.SetCursorPosCallback(window, memAddressSafe(cbfun)));
    }

    // --- [ glfwSetCursorEnterCallback ] ---

    /** {@code GLFWcursorenterfun glfwSetCursorEnterCallback(GLFWwindow * window, GLFWcursorenterfun cbfun)} */
    public static @Nullable @NativeType("GLFWcursorenterfun") GLFWCursorEnterCallback glfwSetCursorEnterCallback(@NativeType("GLFWwindow *") long window, @Nullable @NativeType("GLFWcursorenterfun") GLFWCursorEnterCallback cbfun) {
        return GLFWCursorEnterCallback.createSafe($.SetCursorEnterCallback(window, memAddressSafe(cbfun)));
    }

    // --- [ glfwSetScrollCallback ] ---

    /** {@code GLFWscrollfun glfwSetScrollCallback(GLFWwindow * window, GLFWscrollfun cbfun)} */
    public static @Nullable @NativeType("GLFWscrollfun") GLFWScrollCallback glfwSetScrollCallback(@NativeType("GLFWwindow *") long window, @Nullable @NativeType("GLFWscrollfun") GLFWScrollCallback cbfun) {
        return GLFWScrollCallback.createSafe($.SetScrollCallback(window, memAddressSafe(cbfun)));
    }

    // --- [ glfwSetDropCallback ] ---

    /** {@code GLFWdropfun glfwSetDropCallback(GLFWwindow * window, GLFWdropfun cbfun)} */
    public static @Nullable @NativeType("GLFWdropfun") GLFWDropCallback glfwSetDropCallback(@NativeType("GLFWwindow *") long window, @Nullable @NativeType("GLFWdropfun") GLFWDropCallback cbfun) {
        return GLFWDropCallback.createSafe($.SetDropCallback(window, memAddressSafe(cbfun)));
    }

    // --- [ glfwJoystickPresent ] ---

    /** {@code int glfwJoystickPresent(int jid)} */
    public static @NativeType("int") boolean glfwJoystickPresent(int jid) {
        return $.JoystickPresent(jid);
    }

    // --- [ glfwGetJoystickAxes ] ---

    /** {@code float const * glfwGetJoystickAxes(int jid, int * count)} */
    public static @Nullable @NativeType("float const *") FloatBuffer glfwGetJoystickAxes(int jid) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        var count = stack.callocInt(1);
        try {
            var __result = $.GetJoystickAxes(jid, memAddress(count));
            return memFloatBufferSafe(__result, count.get(0));
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ glfwGetJoystickButtons ] ---

    /** {@code unsigned char const * glfwGetJoystickButtons(int jid, int * count)} */
    public static @Nullable @NativeType("unsigned char const *") ByteBuffer glfwGetJoystickButtons(int jid) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        var count = stack.callocInt(1);
        try {
            var __result = $.GetJoystickButtons(jid, memAddress(count));
            return memByteBufferSafe(__result, count.get(0));
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ glfwGetJoystickHats ] ---

    /** {@code unsigned char const * glfwGetJoystickHats(int jid, int * count)} */
    public static @Nullable @NativeType("unsigned char const *") ByteBuffer glfwGetJoystickHats(int jid) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        var count = stack.callocInt(1);
        try {
            var __result = $.GetJoystickHats(jid, memAddress(count));
            return memByteBufferSafe(__result, count.get(0));
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ glfwGetJoystickName ] ---

    /** {@code char const * glfwGetJoystickName(int jid)} */
    public static @Nullable @NativeType("char const *") String glfwGetJoystickName(int jid) {
        var __result = $.GetJoystickName(jid);
        return memUTF8Safe(__result);
    }

    // --- [ glfwGetJoystickGUID ] ---

    /** {@code char const * glfwGetJoystickGUID(int jid)} */
    public static @Nullable @NativeType("char const *") String glfwGetJoystickGUID(int jid) {
        var __result = $.GetJoystickGUID(jid);
        return memUTF8Safe(__result);
    }

    // --- [ glfwSetJoystickUserPointer ] ---

    /** {@code void glfwSetJoystickUserPointer(int jid, void * pointer)} */
    public static void glfwSetJoystickUserPointer(int jid, @NativeType("void *") long pointer) {
        $.SetJoystickUserPointer(jid, pointer);
    }

    // --- [ glfwGetJoystickUserPointer ] ---

    /** {@code void * glfwGetJoystickUserPointer(int jid)} */
    public static @NativeType("void *") long glfwGetJoystickUserPointer(int jid) {
        return $.GetJoystickUserPointer(jid);
    }

    // --- [ glfwJoystickIsGamepad ] ---

    /** {@code int glfwJoystickIsGamepad(int jid)} */
    public static @NativeType("int") boolean glfwJoystickIsGamepad(int jid) {
        return $.JoystickIsGamepad(jid);
    }

    // --- [ glfwSetJoystickCallback ] ---

    /** {@code GLFWjoystickfun glfwSetJoystickCallback(GLFWjoystickfun cbfun)} */
    public static @Nullable @NativeType("GLFWjoystickfun") GLFWJoystickCallback glfwSetJoystickCallback(@Nullable @NativeType("GLFWjoystickfun") GLFWJoystickCallback cbfun) {
        return GLFWJoystickCallback.createSafe($.SetJoystickCallback(memAddressSafe(cbfun)));
    }

    // --- [ glfwUpdateGamepadMappings ] ---

    /** {@code int glfwUpdateGamepadMappings(char const * string)} */
    public static @NativeType("int") boolean glfwUpdateGamepadMappings(@NativeType("char const *") ByteBuffer string) {
        if (CHECKS) {
            checkNT1(string);
        }
        return $.UpdateGamepadMappings(memAddress(string));
    }

    // --- [ glfwGetGamepadName ] ---

    /** {@code char const * glfwGetGamepadName(int jid)} */
    public static @Nullable @NativeType("char const *") String glfwGetGamepadName(int jid) {
        var __result = $.GetGamepadName(jid);
        return memUTF8Safe(__result);
    }

    // --- [ glfwGetGamepadState ] ---

    /** {@code int glfwGetGamepadState(int jid, GLFWgamepadstate * state)} */
    public static @NativeType("int") boolean glfwGetGamepadState(int jid, @NativeType("GLFWgamepadstate *") GLFWGamepadState state) {
        return $.GetGamepadState(jid, state.address());
    }

    // --- [ glfwSetClipboardString ] ---

    /** {@code void glfwSetClipboardString(GLFWwindow * window, char const * string)} */
    public static void glfwSetClipboardString(@NativeType("GLFWwindow *") long window, @NativeType("char const *") ByteBuffer string) {
        if (CHECKS) {
            checkNT1(string);
        }
        $.SetClipboardString(window, memAddress(string));
    }

    /** {@code void glfwSetClipboardString(GLFWwindow * window, char const * string)} */
    public static void glfwSetClipboardString(@NativeType("GLFWwindow *") long window, @NativeType("char const *") CharSequence string) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(string, true);
            var stringEncoded = stack.getPointerAddress();
            $.SetClipboardString(window, stringEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ glfwGetClipboardString ] ---

    /** {@code char const * glfwGetClipboardString(GLFWwindow * window)} */
    public static @Nullable @NativeType("char const *") String glfwGetClipboardString(@NativeType("GLFWwindow *") long window) {
        var __result = $.GetClipboardString(window);
        return memUTF8Safe(__result);
    }

    // --- [ glfwGetTime ] ---

    /** {@code double glfwGetTime(void)} */
    public static double glfwGetTime() {
        return $.GetTime();
    }

    // --- [ glfwSetTime ] ---

    /** {@code void glfwSetTime(double time)} */
    public static void glfwSetTime(double time) {
        $.SetTime(time);
    }

    // --- [ glfwGetTimerValue ] ---

    /** {@code uint64_t glfwGetTimerValue(void)} */
    public static @NativeType("uint64_t") long glfwGetTimerValue() {
        return $.GetTimerValue();
    }

    // --- [ glfwGetTimerFrequency ] ---

    /** {@code uint64_t glfwGetTimerFrequency(void)} */
    public static @NativeType("uint64_t") long glfwGetTimerFrequency() {
        return $.GetTimerFrequency();
    }

    // --- [ glfwMakeContextCurrent ] ---

    /** {@code void glfwMakeContextCurrent(GLFWwindow * window)} */
    public static void glfwMakeContextCurrent(@NativeType("GLFWwindow *") long window) {
        $.MakeContextCurrent(window);
    }

    // --- [ glfwGetCurrentContext ] ---

    /** {@code GLFWwindow * glfwGetCurrentContext(void)} */
    public static @NativeType("GLFWwindow *") long glfwGetCurrentContext() {
        return $.GetCurrentContext();
    }

    // --- [ glfwSwapBuffers ] ---

    /** {@code void glfwSwapBuffers(GLFWwindow * window)} */
    public static void glfwSwapBuffers(@NativeType("GLFWwindow *") long window) {
        $.SwapBuffers(window);
    }

    // --- [ glfwSwapInterval ] ---

    /** {@code void glfwSwapInterval(int interval)} */
    public static void glfwSwapInterval(int interval) {
        $.SwapInterval(interval);
    }

    // --- [ glfwExtensionSupported ] ---

    /** {@code int glfwExtensionSupported(char const * extension)} */
    public static @NativeType("int") boolean glfwExtensionSupported(@NativeType("char const *") ByteBuffer extension) {
        if (CHECKS) {
            checkNT1(extension);
        }
        return $.ExtensionSupported(memAddress(extension));
    }

    /** {@code int glfwExtensionSupported(char const * extension)} */
    public static @NativeType("int") boolean glfwExtensionSupported(@NativeType("char const *") CharSequence extension) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nASCII(extension, true);
            var extensionEncoded = stack.getPointerAddress();
            return $.ExtensionSupported(extensionEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ glfwGetProcAddress ] ---

    /** {@code GLFWglproc glfwGetProcAddress(char const * procname)} */
    public static @NativeType("GLFWglproc") long glfwGetProcAddress(@NativeType("char const *") ByteBuffer procname) {
        if (CHECKS) {
            checkNT1(procname);
        }
        return $.GetProcAddress(memAddress(procname));
    }

    /** {@code GLFWglproc glfwGetProcAddress(char const * procname)} */
    public static @NativeType("GLFWglproc") long glfwGetProcAddress(@NativeType("char const *") CharSequence procname) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nASCII(procname, true);
            var procnameEncoded = stack.getPointerAddress();
            return $.GetProcAddress(procnameEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

}