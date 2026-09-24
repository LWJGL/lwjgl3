/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 */
package sdl.templates

import org.lwjgl.generator.*
import sdl.*

val SDL_sensor = "SDLSensor".nativeClassSDL("SDL_sensor") {
    floats("STANDARD_GRAVITY"..9.80665f)

    SDL_SensorType.values(
        "SENSOR_INVALID".."-1",
        "SENSOR_UNKNOWN",
        "SENSOR_ACCEL",
        "SENSOR_GYRO",
        "SENSOR_ACCEL_L",
        "SENSOR_GYRO_L",
        "SENSOR_ACCEL_R",
        "SENSOR_GYRO_R",
        "SENSOR_COUNT"
    )

    SDL_SensorID.p(
        "GetSensors",

        AutoSizeResult..int.p("count")
    )

    charUTF8.const.p(
        "GetSensorNameForID",

        SDL_SensorID("instance_id")
    )

    SDL_SensorType(
        "GetSensorTypeForID",

        SDL_SensorID("instance_id")
    )

    int(
        "GetSensorNonPortableTypeForID",

        SDL_SensorID("instance_id")
    )

    SDL_Sensor.p(
        "OpenSensor",

        SDL_SensorID("instance_id")
    )

    SDL_Sensor.p(
        "GetSensorFromID",

        SDL_SensorID("instance_id")
    )

    SDL_PropertiesID(
        "GetSensorProperties",

        SDL_Sensor.p("sensor")
    )

    charUTF8.const.p(
        "GetSensorName",

        SDL_Sensor.p("sensor")
    )

    SDL_SensorType(
        "GetSensorType",

        SDL_Sensor.p("sensor")
    )

    int(
        "GetSensorNonPortableType",

        SDL_Sensor.p("sensor")
    )

    SDL_SensorID(
        "GetSensorID",

        SDL_Sensor.p("sensor")
    )

    bool(
        "GetSensorData",

        SDL_Sensor.p("sensor"),
        float.p("data"),
        AutoSize("data")..int("num_values")
    )

    void(
        "CloseSensor",

        SDL_Sensor.p("sensor")
    )

    void(
        "UpdateSensors",

        void()
    )
}