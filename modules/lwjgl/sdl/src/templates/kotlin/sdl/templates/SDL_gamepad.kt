/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 */
package sdl.templates

import org.lwjgl.generator.*
import sdl.*

val SDL_gamepad = "SDLGamepad".nativeClassSDL("SDL_gamepad") {
    javaImport("static org.lwjgl.sdl.SDLStdinc.*")

    stringsUnquoted(
        "PROP_GAMEPAD_CAP_MONO_LED_BOOLEAN".."SDLJoystick.SDL_PROP_JOYSTICK_CAP_MONO_LED_BOOLEAN",
        "PROP_GAMEPAD_CAP_RGB_LED_BOOLEAN".."SDLJoystick.SDL_PROP_JOYSTICK_CAP_RGB_LED_BOOLEAN",
        "PROP_GAMEPAD_CAP_PLAYER_LED_BOOLEAN".."SDLJoystick.SDL_PROP_JOYSTICK_CAP_PLAYER_LED_BOOLEAN",
        "PROP_GAMEPAD_CAP_RUMBLE_BOOLEAN".."SDLJoystick.SDL_PROP_JOYSTICK_CAP_RUMBLE_BOOLEAN",
        "PROP_GAMEPAD_CAP_TRIGGER_RUMBLE_BOOLEAN".."SDLJoystick.SDL_PROP_JOYSTICK_CAP_TRIGGER_RUMBLE_BOOLEAN"
    )

    SDL_GamepadType.values(
        "GAMEPAD_TYPE_UNKNOWN".."0",
        "GAMEPAD_TYPE_STANDARD",
        "GAMEPAD_TYPE_XBOX360",
        "GAMEPAD_TYPE_XBOXONE",
        "GAMEPAD_TYPE_PS3",
        "GAMEPAD_TYPE_PS4",
        "GAMEPAD_TYPE_PS5",
        "GAMEPAD_TYPE_NINTENDO_SWITCH_PRO",
        "GAMEPAD_TYPE_NINTENDO_SWITCH_JOYCON_LEFT",
        "GAMEPAD_TYPE_NINTENDO_SWITCH_JOYCON_RIGHT",
        "GAMEPAD_TYPE_NINTENDO_SWITCH_JOYCON_PAIR",
        "GAMEPAD_TYPE_GAMECUBE",
        "GAMEPAD_TYPE_COUNT"
    )

    SDL_GamepadButton.values(
        "GAMEPAD_BUTTON_INVALID".."-1",
        "GAMEPAD_BUTTON_SOUTH",
        "GAMEPAD_BUTTON_EAST",
        "GAMEPAD_BUTTON_WEST",
        "GAMEPAD_BUTTON_NORTH",
        "GAMEPAD_BUTTON_BACK",
        "GAMEPAD_BUTTON_GUIDE",
        "GAMEPAD_BUTTON_START",
        "GAMEPAD_BUTTON_LEFT_STICK",
        "GAMEPAD_BUTTON_RIGHT_STICK",
        "GAMEPAD_BUTTON_LEFT_SHOULDER",
        "GAMEPAD_BUTTON_RIGHT_SHOULDER",
        "GAMEPAD_BUTTON_DPAD_UP",
        "GAMEPAD_BUTTON_DPAD_DOWN",
        "GAMEPAD_BUTTON_DPAD_LEFT",
        "GAMEPAD_BUTTON_DPAD_RIGHT",
        "GAMEPAD_BUTTON_MISC1",
        "GAMEPAD_BUTTON_RIGHT_PADDLE1",
        "GAMEPAD_BUTTON_LEFT_PADDLE1",
        "GAMEPAD_BUTTON_RIGHT_PADDLE2",
        "GAMEPAD_BUTTON_LEFT_PADDLE2",
        "GAMEPAD_BUTTON_TOUCHPAD",
        "GAMEPAD_BUTTON_MISC2",
        "GAMEPAD_BUTTON_MISC3",
        "GAMEPAD_BUTTON_MISC4",
        "GAMEPAD_BUTTON_MISC5",
        "GAMEPAD_BUTTON_MISC6",
        "GAMEPAD_BUTTON_COUNT"
    )

    SDL_GamepadButtonLabel.values(
        "GAMEPAD_BUTTON_LABEL_UNKNOWN".."0",
        "GAMEPAD_BUTTON_LABEL_A",
        "GAMEPAD_BUTTON_LABEL_B",
        "GAMEPAD_BUTTON_LABEL_X",
        "GAMEPAD_BUTTON_LABEL_Y",
        "GAMEPAD_BUTTON_LABEL_CROSS",
        "GAMEPAD_BUTTON_LABEL_CIRCLE",
        "GAMEPAD_BUTTON_LABEL_SQUARE",
        "GAMEPAD_BUTTON_LABEL_TRIANGLE"
    )

    SDL_GamepadAxis.values(
        "GAMEPAD_AXIS_INVALID".."-1",
        "GAMEPAD_AXIS_LEFTX",
        "GAMEPAD_AXIS_LEFTY",
        "GAMEPAD_AXIS_RIGHTX",
        "GAMEPAD_AXIS_RIGHTY",
        "GAMEPAD_AXIS_LEFT_TRIGGER",
        "GAMEPAD_AXIS_RIGHT_TRIGGER",
        "GAMEPAD_AXIS_COUNT"
    )

    SDL_GamepadBindingType.values(
        "GAMEPAD_BINDTYPE_NONE".."0",
        "GAMEPAD_BINDTYPE_BUTTON",
        "GAMEPAD_BINDTYPE_AXIS",
        "GAMEPAD_BINDTYPE_HAT"
    )

    int(
        "AddGamepadMapping",

        charUTF8.const.p("mapping")
    )

    int(
        "AddGamepadMappingsFromIO",

        SDL_IOStream.p("src"),
        bool("closeio")
    )

    int(
        "AddGamepadMappingsFromFile",

        charUTF8.const.p("file")
    )

    bool("ReloadGamepadMappings", void())

    charUTF8.p.p(
        "GetGamepadMappings",

        AutoSizeResult..int.p("count")
    )

    SDLFreeResult..charUTF8.p("GetGamepadMappingForGUID", SDL_GUID("guid"))
    SDLFreeResult..charUTF8.p("GetGamepadMapping", SDL_Gamepad.p("gamepad"))

    bool(
        "SetGamepadMapping",

        SDL_JoystickID("instance_id"),
        charUTF8.const.p("mapping")
    )

    bool("HasGamepad", void())

    SDL_JoystickID.p(
        "GetGamepads",

        AutoSizeResult..int.p("count")
    )

    bool("IsGamepad", SDL_JoystickID("instance_id"))

    charUTF8.const.p("GetGamepadNameForID", SDL_JoystickID("instance_id"))
    charUTF8.const.p("GetGamepadPathForID", SDL_JoystickID("instance_id"))

    int("GetGamepadPlayerIndexForID", SDL_JoystickID("instance_id"))

    SDL_GUID("GetGamepadGUIDForID", SDL_JoystickID("instance_id"))

    Uint16("GetGamepadVendorForID", SDL_JoystickID("instance_id"))
    Uint16("GetGamepadProductForID", SDL_JoystickID("instance_id"))
    Uint16("GetGamepadProductVersionForID", SDL_JoystickID("instance_id"))

    SDL_GamepadType("GetGamepadTypeForID", SDL_JoystickID("instance_id"))
    SDL_GamepadType("GetRealGamepadTypeForID", SDL_JoystickID("instance_id"))
    SDLFreeResult..charUTF8.p("GetGamepadMappingForID", SDL_JoystickID("instance_id"))

    SDL_Gamepad.p("OpenGamepad", SDL_JoystickID("instance_id"))

    SDL_Gamepad.p("GetGamepadFromID", SDL_JoystickID("instance_id"))
    SDL_Gamepad.p("GetGamepadFromPlayerIndex", int("player_index"))

    SDL_PropertiesID("GetGamepadProperties", SDL_Gamepad.p("gamepad"))

    SDL_JoystickID("GetGamepadID", SDL_Gamepad.p("gamepad"))

    charUTF8.const.p("GetGamepadName", SDL_Gamepad.p("gamepad"))
    charUTF8.const.p("GetGamepadPath", SDL_Gamepad.p("gamepad"))

    SDL_GamepadType("GetGamepadType", SDL_Gamepad.p("gamepad"))
    SDL_GamepadType("GetRealGamepadType", SDL_Gamepad.p("gamepad"))

    int("GetGamepadPlayerIndex", SDL_Gamepad.p("gamepad"))
    bool(
        "SetGamepadPlayerIndex",

        SDL_Gamepad.p("gamepad"),
        int("player_index")
    )

    Uint16("GetGamepadVendor", SDL_Gamepad.p("gamepad"))
    Uint16("GetGamepadProduct", SDL_Gamepad.p("gamepad"))
    Uint16("GetGamepadProductVersion", SDL_Gamepad.p("gamepad"))
    Uint16("GetGamepadFirmwareVersion", SDL_Gamepad.p("gamepad"))
    charUTF8.const.p("GetGamepadSerial", SDL_Gamepad.p("gamepad"))
    Uint64("GetGamepadSteamHandle", SDL_Gamepad.p("gamepad"))
    SDL_JoystickConnectionState("GetGamepadConnectionState", SDL_Gamepad.p("gamepad"))

    SDL_PowerState(
        "GetGamepadPowerInfo",

        SDL_Gamepad.p("gamepad"),
        Check(1)..nullable..int.p("percent")
    )

    bool("GamepadConnected", SDL_Gamepad.p("gamepad"))

    SDL_Joystick.p("GetGamepadJoystick", SDL_Gamepad.p("gamepad"))

    void("SetGamepadEventsEnabled", bool("enabled"))

    bool("GamepadEventsEnabled", void())

    SDL_GamepadBinding.p.p(
        "GetGamepadBindings",

        SDL_Gamepad.p("gamepad"),
        AutoSizeResult..int.p("count")
    )

    void("UpdateGamepads", void())

    SDL_GamepadType("GetGamepadTypeFromString", charUTF8.const.p("str"))
    charUTF8.const.p("GetGamepadStringForType", SDL_GamepadType("type"))

    SDL_GamepadAxis("GetGamepadAxisFromString", charUTF8.const.p("str"))
    charUTF8.const.p("GetGamepadStringForAxis", SDL_GamepadAxis("axis"))

    bool(
        "GamepadHasAxis",

        SDL_Gamepad.p("gamepad"),
        SDL_GamepadAxis("axis")
    )

    Sint16(
        "GetGamepadAxis",

        SDL_Gamepad.p("gamepad"),
        SDL_GamepadAxis("axis")
    )

    SDL_GamepadButton("GetGamepadButtonFromString", charUTF8.const.p("str"))
    charUTF8.const.p("GetGamepadStringForButton", SDL_GamepadButton("button"))

    bool(
        "GamepadHasButton",

        SDL_Gamepad.p("gamepad"),
        SDL_GamepadButton("button")
    )

    bool(
        "GetGamepadButton",

        SDL_Gamepad.p("gamepad"),
        SDL_GamepadButton("button")
    )

    SDL_GamepadButtonLabel(
        "GetGamepadButtonLabelForType",

        SDL_GamepadType("type"),
        SDL_GamepadButton("button")
    )

    SDL_GamepadButtonLabel(
        "GetGamepadButtonLabel",

        SDL_Gamepad.p("gamepad"),
        SDL_GamepadButton("button")
    )

    int("GetNumGamepadTouchpads", SDL_Gamepad.p("gamepad"))

    int(
        "GetNumGamepadTouchpadFingers",

        SDL_Gamepad.p("gamepad"),
        int("touchpad")
    )

    bool(
        "GetGamepadTouchpadFinger",

        SDL_Gamepad.p("gamepad"),
        int("touchpad"),
        int("finger"),
        Check(1)..nullable..bool.p("down"),
        Check(1)..nullable..float.p("x"),
        Check(1)..nullable..float.p("y"),
        Check(1)..nullable..float.p("pressure")
    )

    bool(
        "GamepadHasSensor",

        SDL_Gamepad.p("gamepad"),
        SDL_SensorType("type")
    )

    bool(
        "SetGamepadSensorEnabled",

        SDL_Gamepad.p("gamepad"),
        SDL_SensorType("type"),
        bool("enabled")
    )

    bool(
        "GamepadSensorEnabled",

        SDL_Gamepad.p("gamepad"),
        SDL_SensorType("type")
    )

    float(
        "GetGamepadSensorDataRate",

        SDL_Gamepad.p("gamepad"),
        SDL_SensorType("type")
    )

    bool(
        "GetGamepadSensorData",

        SDL_Gamepad.p("gamepad"),
        SDL_SensorType("type"),
        float.p("data"),
        AutoSize("data")..int("num_values")
    )

    bool(
        "RumbleGamepad",

        SDL_Gamepad.p("gamepad"),
        Uint16("low_frequency_rumble"),
        Uint16("high_frequency_rumble"),
        Uint32("duration_ms")
    )

    bool(
        "RumbleGamepadTriggers",

        SDL_Gamepad.p("gamepad"),
        Uint16("left_rumble"),
        Uint16("right_rumble"),
        Uint32("duration_ms")
    )

    bool(
        "SetGamepadLED",

        SDL_Gamepad.p("gamepad"),
        Uint8("red"),
        Uint8("green"),
        Uint8("blue")
    )

    bool(
        "SendGamepadEffect",

        SDL_Gamepad.p("gamepad"),
        void.const.p("data"),
        AutoSize("data")..int("size")
    )

    void("CloseGamepad", SDL_Gamepad.p("gamepad"))

    charUTF8.const.p(
        "GetGamepadAppleSFSymbolsNameForButton",

        SDL_Gamepad.p("gamepad"),
        SDL_GamepadButton("button")
    )

    charUTF8.const.p(
        "GetGamepadAppleSFSymbolsNameForAxis",

        SDL_Gamepad.p("gamepad"),
        SDL_GamepadAxis("axis")
    )
}