/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
#include "common_tools.h"
#include "core_native.h"
#include <stdlib.h>
#include <stdint.h>
#ifdef LWJGL_WINDOWS
    static void* __aligned_alloc(size_t alignment, size_t size) {
        return _aligned_malloc(size, alignment);
    }
    #define __aligned_free _aligned_free
#else
    #if defined(__USE_ISOC11)
        #define __aligned_alloc aligned_alloc
    #else
        static void* __aligned_alloc(size_t alignment, size_t size) {
            void *p;
            return posix_memalign(&p, alignment, size) ? NULL : p;
        }
    #endif
    #define __aligned_free free
#endif

EXTERN_C_ENTER

uintptr_t const lwjgl_MemoryAccess_aligned_alloc = (uintptr_t)&__aligned_alloc;
uintptr_t const lwjgl_MemoryAccess_aligned_free = (uintptr_t)&__aligned_free;
int (* const lwjgl_MemoryAccess_getPageSize)(void) = &lwjgl_get_page_size;
int (* const lwjgl_MemoryAccess_getCacheLineSize)(void) = &lwjgl_get_cache_line_size;
uintptr_t (* const lwjgl_MemoryAccess_getFunctionMissingAbort)(void) = &lwjgl_get_function_missing_abort;

EXTERN_C_EXIT
