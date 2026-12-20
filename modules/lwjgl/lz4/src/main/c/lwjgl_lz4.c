/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 */

#define LWJGL_MALLOC_IMPLEMENTATION
#include "lwjgl_malloc.h"

void* LZ4_malloc(size_t size) {
    return org_lwjgl_malloc(size);
}

void* LZ4_calloc(size_t count, size_t size) {
    return org_lwjgl_calloc(count, size);
}

void LZ4_free(void* ptr) {
    org_lwjgl_free(ptr);
}