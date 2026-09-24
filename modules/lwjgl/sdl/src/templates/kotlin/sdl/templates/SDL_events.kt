/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 */
package sdl.templates

import org.lwjgl.generator.*
import sdl.*

val SDL_events = "SDLEvents".nativeClassSDL("SDL_events") {
    SDL_EventType.values(
        "EVENT_FIRST".."0",
        "EVENT_QUIT".."0x100",
        "EVENT_TERMINATING",
        "EVENT_LOW_MEMORY",
        "EVENT_WILL_ENTER_BACKGROUND",
        "EVENT_DID_ENTER_BACKGROUND",
        "EVENT_WILL_ENTER_FOREGROUND",
        "EVENT_DID_ENTER_FOREGROUND",
        "EVENT_LOCALE_CHANGED",
        "EVENT_SYSTEM_THEME_CHANGED",
        "EVENT_DISPLAY_ORIENTATION".."0x151",
        "EVENT_DISPLAY_ADDED",
        "EVENT_DISPLAY_REMOVED",
        "EVENT_DISPLAY_MOVED",
        "EVENT_DISPLAY_DESKTOP_MODE_CHANGED",
        "EVENT_DISPLAY_CURRENT_MODE_CHANGED",
        "EVENT_DISPLAY_CONTENT_SCALE_CHANGED",
        "EVENT_DISPLAY_USABLE_BOUNDS_CHANGED",
        "EVENT_DISPLAY_FIRST".."SDL_EVENT_DISPLAY_ORIENTATION",
        "EVENT_DISPLAY_LAST".."SDL_EVENT_DISPLAY_USABLE_BOUNDS_CHANGED",
        "EVENT_WINDOW_SHOWN".."0x202",
        "EVENT_WINDOW_HIDDEN",
        "EVENT_WINDOW_EXPOSED",
        "EVENT_WINDOW_MOVED",
        "EVENT_WINDOW_RESIZED",
        "EVENT_WINDOW_PIXEL_SIZE_CHANGED",
        "EVENT_WINDOW_METAL_VIEW_RESIZED",
        "EVENT_WINDOW_MINIMIZED",
        "EVENT_WINDOW_MAXIMIZED",
        "EVENT_WINDOW_RESTORED",
        "EVENT_WINDOW_MOUSE_ENTER",
        "EVENT_WINDOW_MOUSE_LEAVE",
        "EVENT_WINDOW_FOCUS_GAINED",
        "EVENT_WINDOW_FOCUS_LOST",
        "EVENT_WINDOW_CLOSE_REQUESTED",
        "EVENT_WINDOW_HIT_TEST",
        "EVENT_WINDOW_ICCPROF_CHANGED",
        "EVENT_WINDOW_DISPLAY_CHANGED",
        "EVENT_WINDOW_DISPLAY_SCALE_CHANGED",
        "EVENT_WINDOW_SAFE_AREA_CHANGED",
        "EVENT_WINDOW_OCCLUDED",
        "EVENT_WINDOW_ENTER_FULLSCREEN",
        "EVENT_WINDOW_LEAVE_FULLSCREEN",
        "EVENT_WINDOW_DESTROYED",
        "EVENT_WINDOW_HDR_STATE_CHANGED",
        "EVENT_WINDOW_FIRST".."SDL_EVENT_WINDOW_SHOWN",
        "EVENT_WINDOW_LAST".."SDL_EVENT_WINDOW_HDR_STATE_CHANGED",
        "EVENT_KEY_DOWN".."0x300",
        "EVENT_KEY_UP",
        "EVENT_TEXT_EDITING",
        "EVENT_TEXT_INPUT",
        "EVENT_KEYMAP_CHANGED",
        "EVENT_KEYBOARD_ADDED",
        "EVENT_KEYBOARD_REMOVED",
        "EVENT_TEXT_EDITING_CANDIDATES",
        "EVENT_SCREEN_KEYBOARD_SHOWN",
        "EVENT_SCREEN_KEYBOARD_HIDDEN",
        "EVENT_MOUSE_MOTION".."0x400",
        "EVENT_MOUSE_BUTTON_DOWN",
        "EVENT_MOUSE_BUTTON_UP",
        "EVENT_MOUSE_WHEEL",
        "EVENT_MOUSE_ADDED",
        "EVENT_MOUSE_REMOVED",
        "EVENT_JOYSTICK_AXIS_MOTION".."0x600",
        "EVENT_JOYSTICK_BALL_MOTION",
        "EVENT_JOYSTICK_HAT_MOTION",
        "EVENT_JOYSTICK_BUTTON_DOWN",
        "EVENT_JOYSTICK_BUTTON_UP",
        "EVENT_JOYSTICK_ADDED",
        "EVENT_JOYSTICK_REMOVED",
        "EVENT_JOYSTICK_BATTERY_UPDATED",
        "EVENT_JOYSTICK_UPDATE_COMPLETE",
        "EVENT_GAMEPAD_AXIS_MOTION".."0x650",
        "EVENT_GAMEPAD_BUTTON_DOWN",
        "EVENT_GAMEPAD_BUTTON_UP",
        "EVENT_GAMEPAD_ADDED",
        "EVENT_GAMEPAD_REMOVED",
        "EVENT_GAMEPAD_REMAPPED",
        "EVENT_GAMEPAD_TOUCHPAD_DOWN",
        "EVENT_GAMEPAD_TOUCHPAD_MOTION",
        "EVENT_GAMEPAD_TOUCHPAD_UP",
        "EVENT_GAMEPAD_SENSOR_UPDATE",
        "EVENT_GAMEPAD_UPDATE_COMPLETE",
        "EVENT_GAMEPAD_STEAM_HANDLE_UPDATED",
        "EVENT_FINGER_DOWN".."0x700",
        "EVENT_FINGER_UP",
        "EVENT_FINGER_MOTION",
        "EVENT_FINGER_CANCELED",
        "EVENT_PINCH_BEGIN".."0x710",
        "EVENT_PINCH_UPDATE",
        "EVENT_PINCH_END",
        "EVENT_CLIPBOARD_UPDATE".."0x900",
        "EVENT_DROP_FILE".."0x1000",
        "EVENT_DROP_TEXT",
        "EVENT_DROP_BEGIN",
        "EVENT_DROP_COMPLETE",
        "EVENT_DROP_POSITION",
        "EVENT_AUDIO_DEVICE_ADDED".."0x1100",
        "EVENT_AUDIO_DEVICE_REMOVED",
        "EVENT_AUDIO_DEVICE_FORMAT_CHANGED",
        "EVENT_SENSOR_UPDATE".."0x1200",
        "EVENT_PEN_PROXIMITY_IN".."0x1300",
        "EVENT_PEN_PROXIMITY_OUT",
        "EVENT_PEN_DOWN",
        "EVENT_PEN_UP",
        "EVENT_PEN_BUTTON_DOWN",
        "EVENT_PEN_BUTTON_UP",
        "EVENT_PEN_MOTION",
        "EVENT_PEN_AXIS",
        "EVENT_CAMERA_DEVICE_ADDED".."0x1400",
        "EVENT_CAMERA_DEVICE_REMOVED",
        "EVENT_CAMERA_DEVICE_APPROVED",
        "EVENT_CAMERA_DEVICE_DENIED",
        "EVENT_RENDER_TARGETS_RESET".."0x2000",
        "EVENT_RENDER_DEVICE_RESET",
        "EVENT_RENDER_DEVICE_LOST",
        "EVENT_PRIVATE0".."0x4000",
        "EVENT_PRIVATE1",
        "EVENT_PRIVATE2",
        "EVENT_PRIVATE3",
        "EVENT_POLL_SENTINEL".."0x7F00",
        "EVENT_USER".."0x8000",
        "EVENT_LAST".."0xFFFF",

        "EVENT_ENUM_PADDING"..0x7FFFFFFF
    )

    SDL_EventAction.values(
        "ADDEVENT".."0",
        "PEEKEVENT",
        "GETEVENT"
    )

    void(
        "PumpEvents",

        void()
    )

    int(
        "PeepEvents",

        nullable..SDL_Event.p("events"),
        AutoSize("events")..int("numevents"),
        SDL_EventAction("action"),
        Uint32("minType"),
        Uint32("maxType")
    )

    bool(
        "HasEvent",

        Uint32("type")
    )

    bool(
        "HasEvents",

        Uint32("minType"),
        Uint32("maxType")
    )

    void(
        "FlushEvent",

        Uint32("type")
    )

    void(
        "FlushEvents",

        Uint32("minType"),
        Uint32("maxType")
    )

    bool(
        "PollEvent",

        nullable..SDL_Event.p("event")
    )

    bool(
        "WaitEvent",

        nullable..SDL_Event.p("event")
    )

    bool(
        "WaitEventTimeout",

        nullable..SDL_Event.p("event"),
        Sint32("timeoutMS")
    )

    bool(
        "PushEvent",

        SDL_Event.p("event")
    )

    void(
        "SetEventFilter",

        nullable..SDL_EventFilter("filter"),
        nullable..opaque_p("userdata")
    )

    bool(
        "GetEventFilter",

        Check(1)..nullable..SDL_EventFilter.p("filter"),
        Check(1)..nullable..opaque_p.p("userdata")
    )

    bool(
        "AddEventWatch",

        SDL_EventFilter("filter"),
        nullable..opaque_p("userdata")
    )

    void(
        "RemoveEventWatch",

        SDL_EventFilter("filter"),
        nullable..opaque_p("userdata")
    )

    void(
        "FilterEvents",

        SDL_EventFilter("filter"),
        nullable..opaque_p("userdata")
    )

    void(
        "SetEventEnabled",

        Uint32("type"),
        bool("enabled")
    )

    bool(
        "EventEnabled",

        Uint32("type")
    )

    Uint32(
        "RegisterEvents",

        int("numevents")
    )

    SDL_Window.p(
        "GetWindowFromEvent",

        SDL_Event.const.p("event")
    )

    int(
        "GetEventDescription",

        nullable..SDL_Event.const.p("event"),
        Return(RESULT, "SDL_GetEventDescription(event, null) + 1")..nullable..charASCII.p("buf"),
        AutoSize("buf")..int("buflen")
    )
}