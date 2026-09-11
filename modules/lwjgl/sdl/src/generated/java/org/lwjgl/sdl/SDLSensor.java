/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.sdl;

import org.jspecify.annotations.*;

import java.nio.*;

import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.MemoryStack.*;
import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

public class SDLSensor {

    public static final Binding $ = ffmGenerate(Binding.class, SDL.LIBRARY_CONFIG);

    @FFMPrefix("SDL_")
    public interface Binding {
        @FFMPointer long GetSensors(@FFMPointer long count);
        @FFMPointer long GetSensorNameForID(@FFMUnsigned int instance_id);
        int GetSensorTypeForID(@FFMUnsigned int instance_id);
        int GetSensorNonPortableTypeForID(@FFMUnsigned int instance_id);
        @FFMPointer long OpenSensor(@FFMUnsigned int instance_id);
        @FFMPointer long GetSensorFromID(@FFMUnsigned int instance_id);
        int GetSensorProperties(@FFMPointer long sensor);
        @FFMPointer long GetSensorName(@FFMPointer long sensor);
        int GetSensorType(@FFMPointer long sensor);
        int GetSensorNonPortableType(@FFMPointer long sensor);
        int GetSensorID(@FFMPointer long sensor);
        boolean GetSensorData(@FFMPointer long sensor, @FFMPointer long data, int num_values);
        void CloseSensor(@FFMPointer long sensor);
        void UpdateSensors();
    }

    public static final float SDL_STANDARD_GRAVITY = 9.80665f;

    public static final int
        SDL_SENSOR_INVALID = -1,
        SDL_SENSOR_UNKNOWN = 0,
        SDL_SENSOR_ACCEL   = 1,
        SDL_SENSOR_GYRO    = 2,
        SDL_SENSOR_ACCEL_L = 3,
        SDL_SENSOR_GYRO_L  = 4,
        SDL_SENSOR_ACCEL_R = 5,
        SDL_SENSOR_GYRO_R  = 6,
        SDL_SENSOR_COUNT   = 7;

    protected SDLSensor() {
        throw new UnsupportedOperationException();
    }

    // --- [ SDL_GetSensors ] ---

    /** {@code SDL_SensorID * SDL_GetSensors(int * count)} */
    public static @Nullable @NativeType("SDL_SensorID *") IntBuffer SDL_GetSensors() {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        var count = stack.callocInt(1);
        try {
            var __result = $.GetSensors(memAddress(count));
            return memIntBufferSafe(__result, count.get(0));
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ SDL_GetSensorNameForID ] ---

    /** {@code char const * SDL_GetSensorNameForID(SDL_SensorID instance_id)} */
    public static @Nullable @NativeType("char const *") String SDL_GetSensorNameForID(@NativeType("SDL_SensorID") int instance_id) {
        var __result = $.GetSensorNameForID(instance_id);
        return memUTF8Safe(__result);
    }

    // --- [ SDL_GetSensorTypeForID ] ---

    /** {@code SDL_SensorType SDL_GetSensorTypeForID(SDL_SensorID instance_id)} */
    public static @NativeType("SDL_SensorType") int SDL_GetSensorTypeForID(@NativeType("SDL_SensorID") int instance_id) {
        return $.GetSensorTypeForID(instance_id);
    }

    // --- [ SDL_GetSensorNonPortableTypeForID ] ---

    /** {@code int SDL_GetSensorNonPortableTypeForID(SDL_SensorID instance_id)} */
    public static int SDL_GetSensorNonPortableTypeForID(@NativeType("SDL_SensorID") int instance_id) {
        return $.GetSensorNonPortableTypeForID(instance_id);
    }

    // --- [ SDL_OpenSensor ] ---

    /** {@code SDL_Sensor * SDL_OpenSensor(SDL_SensorID instance_id)} */
    public static @NativeType("SDL_Sensor *") long SDL_OpenSensor(@NativeType("SDL_SensorID") int instance_id) {
        return $.OpenSensor(instance_id);
    }

    // --- [ SDL_GetSensorFromID ] ---

    /** {@code SDL_Sensor * SDL_GetSensorFromID(SDL_SensorID instance_id)} */
    public static @NativeType("SDL_Sensor *") long SDL_GetSensorFromID(@NativeType("SDL_SensorID") int instance_id) {
        return $.GetSensorFromID(instance_id);
    }

    // --- [ SDL_GetSensorProperties ] ---

    /** {@code SDL_PropertiesID SDL_GetSensorProperties(SDL_Sensor * sensor)} */
    public static @NativeType("SDL_PropertiesID") int SDL_GetSensorProperties(@NativeType("SDL_Sensor *") long sensor) {
        return $.GetSensorProperties(sensor);
    }

    // --- [ SDL_GetSensorName ] ---

    /** {@code char const * SDL_GetSensorName(SDL_Sensor * sensor)} */
    public static @Nullable @NativeType("char const *") String SDL_GetSensorName(@NativeType("SDL_Sensor *") long sensor) {
        var __result = $.GetSensorName(sensor);
        return memUTF8Safe(__result);
    }

    // --- [ SDL_GetSensorType ] ---

    /** {@code SDL_SensorType SDL_GetSensorType(SDL_Sensor * sensor)} */
    public static @NativeType("SDL_SensorType") int SDL_GetSensorType(@NativeType("SDL_Sensor *") long sensor) {
        return $.GetSensorType(sensor);
    }

    // --- [ SDL_GetSensorNonPortableType ] ---

    /** {@code int SDL_GetSensorNonPortableType(SDL_Sensor * sensor)} */
    public static int SDL_GetSensorNonPortableType(@NativeType("SDL_Sensor *") long sensor) {
        return $.GetSensorNonPortableType(sensor);
    }

    // --- [ SDL_GetSensorID ] ---

    /** {@code SDL_SensorID SDL_GetSensorID(SDL_Sensor * sensor)} */
    public static @NativeType("SDL_SensorID") int SDL_GetSensorID(@NativeType("SDL_Sensor *") long sensor) {
        return $.GetSensorID(sensor);
    }

    // --- [ SDL_GetSensorData ] ---

    /** {@code bool SDL_GetSensorData(SDL_Sensor * sensor, float * data, int num_values)} */
    public static @NativeType("bool") boolean SDL_GetSensorData(@NativeType("SDL_Sensor *") long sensor, @NativeType("float *") FloatBuffer data) {
        return $.GetSensorData(sensor, memAddress(data), data.remaining());
    }

    // --- [ SDL_CloseSensor ] ---

    /** {@code void SDL_CloseSensor(SDL_Sensor * sensor)} */
    public static void SDL_CloseSensor(@NativeType("SDL_Sensor *") long sensor) {
        $.CloseSensor(sensor);
    }

    // --- [ SDL_UpdateSensors ] ---

    /** {@code void SDL_UpdateSensors(void)} */
    public static void SDL_UpdateSensors() {
        $.UpdateSensors();
    }

}