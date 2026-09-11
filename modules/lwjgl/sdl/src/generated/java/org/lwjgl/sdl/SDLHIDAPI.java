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

import static org.lwjgl.system.Checks.*;
import static org.lwjgl.system.MemoryStack.*;
import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

public class SDLHIDAPI {

    public static final Binding $ = ffmGenerate(Binding.class, SDL.LIBRARY_CONFIG);

    @FFMPrefix("SDL_")
    public interface Binding {
        int hid_init();
        int hid_exit();
        int hid_device_change_count();
        @FFMPointer long hid_enumerate(@FFMUnsigned short vendor_id, @FFMUnsigned short product_id);
        void hid_free_enumeration(@FFMPointer long devs);
        @FFMPointer long hid_open(@FFMUnsigned short vendor_id, @FFMUnsigned short product_id, @FFMNullable @FFMPointer long serial_number);
        @FFMPointer long hid_open_path(@FFMPointer long path);
        int hid_get_properties(@FFMPointer long dev);
        int hid_write(@FFMPointer long dev, @FFMPointer long data, long length);
        int hid_read_timeout(@FFMPointer long dev, @FFMPointer long data, long length, int milliseconds);
        int hid_read(@FFMPointer long dev, @FFMPointer long data, long length);
        int hid_set_nonblocking(@FFMPointer long dev, @FFMBooleanInt boolean nonblock);
        int hid_send_feature_report(@FFMPointer long dev, @FFMPointer long data, long length);
        int hid_get_feature_report(@FFMPointer long dev, @FFMPointer long data, long length);
        int hid_get_input_report(@FFMPointer long dev, @FFMPointer long data, long length);
        int hid_close(@FFMPointer long dev);
        int hid_get_manufacturer_string(@FFMPointer long dev, @FFMPointer long string, long maxlen);
        int hid_get_product_string(@FFMPointer long dev, @FFMPointer long string, long maxlen);
        int hid_get_serial_number_string(@FFMPointer long dev, @FFMPointer long string, long maxlen);
        int hid_get_indexed_string(@FFMPointer long dev, int string_index, @FFMPointer long string, long maxlen);
        @FFMPointer long hid_get_device_info(@FFMPointer long dev);
        int hid_get_report_descriptor(@FFMPointer long dev, @FFMPointer long buf, long buf_size);
        void hid_ble_scan(boolean active);
    }

    public static final int
        SDL_HID_API_BUS_UNKNOWN   = 0x00,
        SDL_HID_API_BUS_USB       = 0x01,
        SDL_HID_API_BUS_BLUETOOTH = 0x02,
        SDL_HID_API_BUS_I2C       = 0x03,
        SDL_HID_API_BUS_SPI       = 0x04;

    public static final String SDL_PROP_HIDAPI_LIBUSB_DEVICE_HANDLE_POINTER = "SDL.hidapi.libusb.device.handle";

    protected SDLHIDAPI() {
        throw new UnsupportedOperationException();
    }

    // --- [ SDL_hid_init ] ---

    /** {@code int SDL_hid_init(void)} */
    public static int SDL_hid_init() {
        return $.hid_init();
    }

    // --- [ SDL_hid_exit ] ---

    /** {@code int SDL_hid_exit(void)} */
    public static int SDL_hid_exit() {
        return $.hid_exit();
    }

    // --- [ SDL_hid_device_change_count ] ---

    /** {@code Uint32 SDL_hid_device_change_count(void)} */
    public static @NativeType("Uint32") int SDL_hid_device_change_count() {
        return $.hid_device_change_count();
    }

    // --- [ SDL_hid_enumerate ] ---

    /** {@code SDL_hid_device_info * SDL_hid_enumerate(unsigned short vendor_id, unsigned short product_id)} */
    public static @Nullable @NativeType("SDL_hid_device_info *") SDL_hid_device_info SDL_hid_enumerate(@NativeType("unsigned short") short vendor_id, @NativeType("unsigned short") short product_id) {
        var __result = $.hid_enumerate(vendor_id, product_id);
        return SDL_hid_device_info.createSafe(__result);
    }

    // --- [ SDL_hid_free_enumeration ] ---

    /** {@code void SDL_hid_free_enumeration(SDL_hid_device_info * devs)} */
    public static void SDL_hid_free_enumeration(@NativeType("SDL_hid_device_info *") SDL_hid_device_info devs) {
        $.hid_free_enumeration(devs.address());
    }

    // --- [ SDL_hid_open ] ---

    /** {@code SDL_hid_device * SDL_hid_open(unsigned short vendor_id, unsigned short product_id, wchar_t const * serial_number)} */
    public static @NativeType("SDL_hid_device *") long SDL_hid_open(@NativeType("unsigned short") short vendor_id, @NativeType("unsigned short") short product_id, @Nullable @NativeType("wchar_t const *") ByteBuffer serial_number) {
        if (CHECKS) {
            checkNT2Safe(serial_number);
        }
        return $.hid_open(vendor_id, product_id, memAddressSafe(serial_number));
    }

    /** {@code SDL_hid_device * SDL_hid_open(unsigned short vendor_id, unsigned short product_id, wchar_t const * serial_number)} */
    public static @NativeType("SDL_hid_device *") long SDL_hid_open(@NativeType("unsigned short") short vendor_id, @NativeType("unsigned short") short product_id, @Nullable @NativeType("wchar_t const *") CharSequence serial_number) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF16Safe(serial_number, true);
            var serial_numberEncoded = serial_number == null ? NULL : stack.getPointerAddress();
            return $.hid_open(vendor_id, product_id, serial_numberEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ SDL_hid_open_path ] ---

    /** {@code SDL_hid_device * SDL_hid_open_path(char const * path)} */
    public static @NativeType("SDL_hid_device *") long SDL_hid_open_path(@NativeType("char const *") ByteBuffer path) {
        if (CHECKS) {
            checkNT1(path);
        }
        return $.hid_open_path(memAddress(path));
    }

    /** {@code SDL_hid_device * SDL_hid_open_path(char const * path)} */
    public static @NativeType("SDL_hid_device *") long SDL_hid_open_path(@NativeType("char const *") CharSequence path) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(path, true);
            var pathEncoded = stack.getPointerAddress();
            return $.hid_open_path(pathEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ SDL_hid_get_properties ] ---

    /** {@code SDL_PropertiesID SDL_hid_get_properties(SDL_hid_device * dev)} */
    public static @NativeType("SDL_PropertiesID") int SDL_hid_get_properties(@NativeType("SDL_hid_device *") long dev) {
        return $.hid_get_properties(dev);
    }

    // --- [ SDL_hid_write ] ---

    /** {@code int SDL_hid_write(SDL_hid_device * dev, unsigned char const * data, size_t length)} */
    public static int SDL_hid_write(@NativeType("SDL_hid_device *") long dev, @NativeType("unsigned char const *") ByteBuffer data) {
        return $.hid_write(dev, memAddress(data), (long)data.remaining());
    }

    // --- [ SDL_hid_read_timeout ] ---

    /** {@code int SDL_hid_read_timeout(SDL_hid_device * dev, unsigned char const * data, size_t length, int milliseconds)} */
    public static int SDL_hid_read_timeout(@NativeType("SDL_hid_device *") long dev, @NativeType("unsigned char const *") ByteBuffer data, int milliseconds) {
        return $.hid_read_timeout(dev, memAddress(data), (long)data.remaining(), milliseconds);
    }

    // --- [ SDL_hid_read ] ---

    /** {@code int SDL_hid_read(SDL_hid_device * dev, unsigned char * data, size_t length)} */
    public static int SDL_hid_read(@NativeType("SDL_hid_device *") long dev, @NativeType("unsigned char *") ByteBuffer data) {
        return $.hid_read(dev, memAddress(data), (long)data.remaining());
    }

    // --- [ SDL_hid_set_nonblocking ] ---

    /** {@code int SDL_hid_set_nonblocking(SDL_hid_device * dev, int nonblock)} */
    public static int SDL_hid_set_nonblocking(@NativeType("SDL_hid_device *") long dev, @NativeType("int") boolean nonblock) {
        return $.hid_set_nonblocking(dev, nonblock);
    }

    // --- [ SDL_hid_send_feature_report ] ---

    /** {@code int SDL_hid_send_feature_report(SDL_hid_device * dev, unsigned char const * data, size_t length)} */
    public static int SDL_hid_send_feature_report(@NativeType("SDL_hid_device *") long dev, @NativeType("unsigned char const *") ByteBuffer data) {
        return $.hid_send_feature_report(dev, memAddress(data), (long)data.remaining());
    }

    // --- [ SDL_hid_get_feature_report ] ---

    /** {@code int SDL_hid_get_feature_report(SDL_hid_device * dev, unsigned char * data, size_t length)} */
    public static int SDL_hid_get_feature_report(@NativeType("SDL_hid_device *") long dev, @NativeType("unsigned char *") ByteBuffer data) {
        return $.hid_get_feature_report(dev, memAddress(data), (long)data.remaining());
    }

    // --- [ SDL_hid_get_input_report ] ---

    /** {@code int SDL_hid_get_input_report(SDL_hid_device * dev, unsigned char * data, size_t length)} */
    public static int SDL_hid_get_input_report(@NativeType("SDL_hid_device *") long dev, @NativeType("unsigned char *") ByteBuffer data) {
        return $.hid_get_input_report(dev, memAddress(data), (long)data.remaining());
    }

    // --- [ SDL_hid_close ] ---

    /** {@code int SDL_hid_close(SDL_hid_device * dev)} */
    public static int SDL_hid_close(@NativeType("SDL_hid_device *") long dev) {
        return $.hid_close(dev);
    }

    // --- [ SDL_hid_get_manufacturer_string ] ---

    /** {@code int SDL_hid_get_manufacturer_string(SDL_hid_device * dev, wchar_t * string, size_t maxlen)} */
    public static int SDL_hid_get_manufacturer_string(@NativeType("SDL_hid_device *") long dev, @NativeType("wchar_t *") ByteBuffer string) {
        return $.hid_get_manufacturer_string(dev, memAddress(string), Integer.toUnsignedLong(string.remaining()) >> 1);
    }

    // --- [ SDL_hid_get_product_string ] ---

    /** {@code int SDL_hid_get_product_string(SDL_hid_device * dev, wchar_t * string, size_t maxlen)} */
    public static int SDL_hid_get_product_string(@NativeType("SDL_hid_device *") long dev, @NativeType("wchar_t *") ByteBuffer string) {
        return $.hid_get_product_string(dev, memAddress(string), Integer.toUnsignedLong(string.remaining()) >> 1);
    }

    // --- [ SDL_hid_get_serial_number_string ] ---

    /** {@code int SDL_hid_get_serial_number_string(SDL_hid_device * dev, wchar_t * string, size_t maxlen)} */
    public static int SDL_hid_get_serial_number_string(@NativeType("SDL_hid_device *") long dev, @NativeType("wchar_t *") ByteBuffer string) {
        return $.hid_get_serial_number_string(dev, memAddress(string), Integer.toUnsignedLong(string.remaining()) >> 1);
    }

    // --- [ SDL_hid_get_indexed_string ] ---

    /** {@code int SDL_hid_get_indexed_string(SDL_hid_device * dev, int string_index, wchar_t * string, size_t maxlen)} */
    public static int SDL_hid_get_indexed_string(@NativeType("SDL_hid_device *") long dev, int string_index, @NativeType("wchar_t *") ByteBuffer string) {
        return $.hid_get_indexed_string(dev, string_index, memAddress(string), Integer.toUnsignedLong(string.remaining()) >> 1);
    }

    // --- [ SDL_hid_get_device_info ] ---

    /** {@code SDL_hid_device_info * SDL_hid_get_device_info(SDL_hid_device * dev)} */
    public static @Nullable @NativeType("SDL_hid_device_info *") SDL_hid_device_info SDL_hid_get_device_info(@NativeType("SDL_hid_device *") long dev) {
        var __result = $.hid_get_device_info(dev);
        return SDL_hid_device_info.createSafe(__result);
    }

    // --- [ SDL_hid_get_report_descriptor ] ---

    /** {@code int SDL_hid_get_report_descriptor(SDL_hid_device * dev, unsigned char * buf, size_t buf_size)} */
    public static int SDL_hid_get_report_descriptor(@NativeType("SDL_hid_device *") long dev, @NativeType("unsigned char *") ByteBuffer buf) {
        return $.hid_get_report_descriptor(dev, memAddress(buf), (long)buf.remaining());
    }

    // --- [ SDL_hid_ble_scan ] ---

    /** {@code void SDL_hid_ble_scan(bool active)} */
    public static void SDL_hid_ble_scan(@NativeType("bool") boolean active) {
        $.hid_ble_scan(active);
    }

}