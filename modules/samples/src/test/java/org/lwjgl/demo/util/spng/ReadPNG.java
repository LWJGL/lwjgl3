/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 */
package org.lwjgl.demo.util.spng;

import org.lwjgl.util.spng.*;

import java.io.*;
import java.nio.*;
import java.security.*;
import java.util.*;

import static org.lwjgl.system.MemoryStack.*;
import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.util.spng.SPNG.*;

public final class ReadPNG {

    private ReadPNG() {
    }

    static void main() {
        // Forward declerations for easier cleanup.
        ByteBuffer buffer = null;
        ByteBuffer pixels = null;

        // Create a new context
        var context = spng_ctx_new(0);
        if (context == NULL) {
            throw new RuntimeException("Failed to create new spng context");
        }

        // Set some limits for untusted PNG files
        spng_set_image_limits(context, 4096, 4096);
        spng_set_chunk_limits(context, 1024 * 1024, 1024 * 1024);

        try (var stack = stackPush()) {
            // Read a PNG file into a ByteBuffer to pass to spng.
            try (
                var input = Objects.requireNonNull(ReadPNG.class.getResourceAsStream("/lwjgl16.png"));
                var output = new ByteArrayOutputStream()
            ) {
                var staging = new byte[1024 * 1024];
                int read;
                while ((read = input.read(staging)) > 0) {
                    output.write(staging, 0, read);
                }

                var data = output.toByteArray();
                buffer = memAlloc(data.length);
                buffer.put(0, data);
            } catch (IOException e) {
                throw new RuntimeException("Failed to read sample image", e);
            }

            // Give the buffer to spng to read.
            var result = spng_set_png_buffer(context, buffer);
            if (result != SPNG_OK) {
                throw new RuntimeException("spng_set_png_buffer failed with " + spng_strerror(result) + " (" + result + ')');
            }

            // Get the IHDR chunk to get information about the image.
            var header = spng_ihdr.calloc(stack);
            result = spng_get_ihdr(context, header);
            if (result != SPNG_OK) {
                throw new RuntimeException("spng_get_ihdr failed with " + spng_strerror(result) + " (" + result + ')');
            }

            // ... like the width and height.
            var width  = header.width();
            var height = header.height();
            System.out.println("Loading PNG image with dimensions: " + width + "x" + height);

            // Get the size of buffer we will need to store the pixel data
            var bufferSizePointer = stack.pointers(0);
            result = spng_decoded_image_size(context, SPNG_FMT_RGBA8, bufferSizePointer);
            if (result != SPNG_OK) {
                throw new RuntimeException("spng_decoded_image_size failed with " + spng_strerror(result) + " (" + result + ')');
            }
            var size = (int)bufferSizePointer.get(0);

            // Parse the PNG file and put the pixels into the pixel buffer
            pixels = memAlloc(size);
            result = spng_decode_image(context, pixels, SPNG_FMT_RGBA8, 0);
            if (result != SPNG_OK) {
                throw new RuntimeException("spng_decode_image failed with " + spng_strerror(result) + " (" + result + ')');
            }

            // You can access the pixels of the image from the pixels buffer now!

            // Just as a simple example, compute the hash of the pixel data and print it out.
            try {
                var digest = MessageDigest.getInstance("SHA-256");
                digest.update(pixels);

                System.out.println("lwjgl16.png pixel data hash:");
                var hash = digest.digest();
                for (var datum : hash) {
                    System.out.printf("%02X", datum);
                }
                System.out.println();
            } catch (NoSuchAlgorithmException e) {
                throw new RuntimeException("Failed to get SHA-256 digest?", e);
            }
        } finally {
            // Ensure that things get cleaned up.
            spng_ctx_free(context);
            memFree(buffer);
            memFree(pixels);
        }
    }
}
